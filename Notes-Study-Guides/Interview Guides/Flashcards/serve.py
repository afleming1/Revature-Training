#!/usr/bin/env python3
"""Serves the flashcards app to the local network, with live reload.

Run it from anywhere: python3 serve.py [port]   (default port 8080)

Open the printed address on any device on the same network. Pages reload
by themselves when a file in this folder changes, cards included.
"""

import http.server
import os
import socket
import sys
import threading
import time

ROOT = os.path.dirname(os.path.abspath(__file__))
PORT = int(sys.argv[1]) if len(sys.argv) > 1 else 8080
RELOAD_PATH = "/__reload"
SKIP_DIRS = {".git", "node_modules"}

# Added to every HTML page: listens for change events and reloads.
RELOAD_SNIPPET = f"""
<script>
  new EventSource("{RELOAD_PATH}").addEventListener("change", () =>
    location.reload(),
  );
</script>
""".encode()

changed = threading.Condition()
version = 0


def snapshot():
    """Modification times of every file under ROOT."""
    times = {}
    for folder, dirs, files in os.walk(ROOT):
        dirs[:] = [d for d in dirs if d not in SKIP_DIRS]
        for name in files:
            path = os.path.join(folder, name)
            try:
                times[path] = os.stat(path).st_mtime_ns
            except OSError:
                pass
    return times


def watch():
    """Bumps `version` whenever a file is added, changed or removed."""
    global version
    last = snapshot()
    while True:
        time.sleep(0.5)
        now = snapshot()
        if now != last:
            last = now
            with changed:
                version += 1
                changed.notify_all()


class Handler(http.server.SimpleHTTPRequestHandler):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, directory=ROOT, **kwargs)

    def end_headers(self):
        # Always fetch fresh files, so a reload shows the latest version.
        self.send_header("Cache-Control", "no-store")
        super().end_headers()

    def do_GET(self):
        if self.path == RELOAD_PATH:
            return self.stream_changes()

        path = self.translate_path(self.path)
        if os.path.isdir(path):
            index = os.path.join(path, "index.html")
            if self.path.split("?")[0].endswith("/") and os.path.isfile(index):
                path = index
        if path.endswith(".html") and os.path.isfile(path):
            return self.send_html(path)

        super().do_GET()

    def send_html(self, path):
        with open(path, "rb") as f:
            body = f.read()
        end = body.rfind(b"</body>")
        if end < 0:
            end = len(body)
        body = body[:end] + RELOAD_SNIPPET + body[end:]

        self.send_response(200)
        self.send_header("Content-Type", "text/html; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def stream_changes(self):
        """Server-sent events: one "change" event per file change."""
        self.send_response(200)
        self.send_header("Content-Type", "text/event-stream")
        self.end_headers()
        with changed:
            seen = version
        try:
            while True:
                with changed:
                    changed.wait_for(lambda: version != seen, timeout=15)
                    current = version
                if current != seen:
                    seen = current
                    self.wfile.write(b"event: change\ndata: \n\n")
                else:
                    self.wfile.write(b": keep-alive\n\n")
                self.wfile.flush()
        except (BrokenPipeError, ConnectionResetError):
            pass

    def log_message(self, format, *args):
        if RELOAD_PATH not in self.path:
            super().log_message(format, *args)


def lan_address():
    """The address other devices on the network can reach this one at."""
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as s:
        try:
            # Picks the outgoing interface; no packet is sent.
            s.connect(("192.168.255.255", 1))
            return s.getsockname()[0]
        except OSError:
            return "127.0.0.1"


def main():
    server = http.server.ThreadingHTTPServer(("0.0.0.0", PORT), Handler)
    server.daemon_threads = True
    threading.Thread(target=watch, daemon=True).start()

    print(f"Serving {ROOT}")
    print(f"  This computer:  http://localhost:{PORT}/")
    print(f"  Other devices:  http://{lan_address()}:{PORT}/")
    print("Pages reload when files change. Press Ctrl+C to stop.")
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\nStopped.")


if __name__ == "__main__":
    main()

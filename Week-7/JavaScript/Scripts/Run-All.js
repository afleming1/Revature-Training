const { readdirSync, statSync } = require("node:fs");
const { join, relative } = require("node:path");
const { spawnSync } = require("node:child_process");

const root = join(__dirname, "..");
const filter = process.argv[2] || "Phase-";

console.log("=== Running All JavaScript Files ===");

function collect(dir) {
    let files = [];

    for (const name of readdirSync(dir)) {
        const full = join(dir, name);

        if (statSync(full).isDirectory()) {
            files = files.concat(collect(full));
        } else if (name.endsWith(".js") || name.endsWith(".mjs")) {
            files.push(full);
        }
    }

    return files;
}

const files = readdirSync(root)
    .filter((d) => d.startsWith(filter) && statSync(join(root, d)).isDirectory())
    .flatMap((d) => collect(join(root, d)))
    .filter((f) => !f.endsWith("Exercises.js"))
    .sort();

let failed = 0;

for (const file of files) {
    const result = spawnSync(process.execPath, [file], {
        encoding: "utf-8",
        timeout: 15000
    });

    const ok = result.status === 0;

    if (!ok) {
        failed++;
    }

    console.log(`\n${ok ? "✅" : "❌"} ${relative(root, file)} Ran Successfully!\n`);

    if (result.stdout) {
        console.log(result.stdout.trim());
    }

    if (!ok && result.stderr) {
        console.error(result.stderr.trim());
    }
}

console.log(`\n${files.length - failed}/${files.length} Files Ran Successfully!`);

process.exit(failed ? 1 : 0);
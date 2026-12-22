// Exam Card Box: flashcards rated 0 to 5 for confidence, with repeat passes.
//
// Cards come from .json or .csv files, either auto-loaded from the cards/
// folder (when the page is served over http) or dropped onto the page. The
// last loaded set, the ratings and the current session live in localStorage.

(() => {
  "use strict";

  // ---------------------------------------------------------------------------
  // Constants
  // ---------------------------------------------------------------------------

  const STORAGE_KEYS = {
    ratings: "exam-card-box-v1",
    session: "exam-card-box-session-v1",
    cards: "exam-card-box-cards-v1",
  };

  const CARDS_DIR = "cards/";
  const MANIFEST = "cards-index.json";
  const CARD_FILE = /\.(json|csv)$/i;
  const DEFAULT_DECK_COLOR = "#555555";
  const ALL_DECKS = { id: "all", name: "All decks", color: "#1d1712" };

  // Tab ids for the week tabs; deck ids can't contain ":". A deck sets its
  // course week with "week" in the JSON, or deck_week in CSV.
  const WEEK_TAB = "week:";
  const WEEK_COLOR = "#4a5568";

  // Study tags. A deck sets them for all its cards with "tags" in the JSON
  // (deck_tags in CSV), and a card's own "tags" (tags in CSV) replace its
  // deck's. In CSV, separate several tags with spaces.
  const TAGS = [
    { id: "required", name: "Required", color: "#b3261e" },
    { id: "preferred", name: "Preferred", color: "#e8833a" },
    { id: "stretch", name: "Stretch", color: "#2471a3" },
  ];
  const TAG_TAB = "tag:";

  // Indexed by rating, 0 to 5.
  const RATING_LABELS = [
    "Blank",
    "Wrong",
    "Shaky",
    "Unsure",
    "Solid",
    "Instant",
  ];
  const RATING_COLORS = [
    "#b3261e",
    "#e0475b",
    "#e8833a",
    "#b08a00",
    "#4f9a5f",
    "#2e7d4f",
  ];

  // Cards rated this or lower are weak spots and come back in a repeat pass.
  const WEAK_MAX = 2;
  // Cards rated this or higher count as known in the deck tabs.
  const KNOWN_MIN = 4;

  // ---------------------------------------------------------------------------
  // State
  // ---------------------------------------------------------------------------

  const decks = [];
  const cards = [];
  const cardsById = {};

  // Rating per card id. A card with no entry hasn't been seen yet.
  let ratings = readStorage(STORAGE_KEYS.ratings) || {};

  // A session is a first pass over the whole deck, then repeat passes over
  // every card rated 0 to 2, until none are left.
  let deck = ALL_DECKS.id; // selected deck id
  let mode = "flash"; // "flash" | "quiz" | "weak"
  let randomOrder = false; // shuffle cards instead of following the guides
  let phase = "pass"; // "pass" | "repeat"
  let queue = []; // cards still to come in this pass
  let repeats = []; // ids of cards to repeat after this pass
  let total = 0; // cards in this pass
  let done = 0; // cards rated so far in this pass
  let current = null; // card on screen
  let shown = false; // flashcard: answer is showing
  let answered = false; // multiple choice: an option was picked

  let browsing = false;
  let deckBeforeBrowsing = null;

  // ---------------------------------------------------------------------------
  // Helpers
  // ---------------------------------------------------------------------------

  const $ = (id) => document.getElementById(id);

  function readStorage(key) {
    try {
      return JSON.parse(localStorage.getItem(key));
    } catch {
      return null;
    }
  }

  function writeStorage(key, value) {
    try {
      localStorage.setItem(key, JSON.stringify(value));
    } catch {
      // Storage is full or blocked: keep going without saving.
    }
  }

  const HTML_ESCAPES = {
    "&": "&amp;",
    "<": "&lt;",
    ">": "&gt;",
    '"': "&quot;",
    "'": "&#39;",
  };
  const escapeHTML = (text) =>
    text.replace(/[&<>"']/g, (ch) => HTML_ESCAPES[ch]);

  // Escapes text and turns `backtick` spans into <code>.
  const formatText = (text) =>
    escapeHTML(text).replace(/`([^`]+)`/g, "<code>$1</code>");

  const plural = (count, word) => `${count} ${word}${count === 1 ? "" : "s"}`;

  // Guide order: decks in tab order, cards in the order of their guide's
  // sections.
  const byGuideOrder = (a, b) =>
    findDeck(a.deckId).rank - findDeck(b.deckId).rank || a.order - b.order;

  function shuffle(items) {
    for (let i = items.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [items[i], items[j]] = [items[j], items[i]];
    }
    return items;
  }

  // Short stable id for cards that don't have one.
  function hashId(text) {
    let hash = 0;
    for (const ch of text) hash = (hash * 31 + ch.charCodeAt(0)) | 0;
    return (hash >>> 0).toString(36);
  }

  const findDeck = (id) => decks.find((d) => d.id === id);
  // Whether `card` is in the tab `id`: all decks, one deck, one week or one
  // tag.
  const inSelection = (card, id = deck) =>
    id === ALL_DECKS.id ||
    card.deckId === id ||
    (card.week && id === WEEK_TAB + card.week) ||
    card.tags.some((tag) => id === TAG_TAB + tag);
  const deckCards = () => cards.filter((card) => inSelection(card));

  // The known tags in `value` (a list, or a space-separated string from
  // CSV), or null if it names none.
  const validTags = (value) => {
    const list = Array.isArray(value)
      ? value
      : String(value || "").split(/\s+/);
    const tags = TAGS.map((t) => t.id).filter((id) => list.includes(id));
    return tags.length ? tags : null;
  };

  // A whole number from 1 up, or 0 for no week.
  const validWeek = (value) => {
    const week = Number(value);
    return Number.isInteger(week) && week > 0 ? week : 0;
  };
  const isRated = (card) => card.id in ratings;
  const ratingOf = (card) => (isRated(card) ? ratings[card.id] : -1);

  // ---------------------------------------------------------------------------
  // Loading cards
  // ---------------------------------------------------------------------------

  // Replaces the loaded cards with the decks in `data` ({ decks: [...] }).
  function setCards(data) {
    decks.length = 0;
    cards.length = 0;
    for (const id in cardsById) delete cardsById[id];

    for (const rawDeck of data?.decks || []) {
      const deckId = String(rawDeck?.id || "").replace(/[^\w-]/g, "");
      if (!deckId) continue;

      if (!findDeck(deckId)) {
        const validColor = /^#[0-9a-f]{3,8}$/i.test(rawDeck.color || "");
        decks.push({
          id: deckId,
          name: String(rawDeck.name || deckId),
          color: validColor ? rawDeck.color : DEFAULT_DECK_COLOR,
          week: validWeek(rawDeck.week),
        });
      }
      const { week } = findDeck(deckId);
      const deckTags = validTags(rawDeck.tags) || [];

      for (const raw of rawDeck.cards || []) {
        if (!raw?.q) continue;

        let id = String(raw.id || `${deckId}-${hashId(String(raw.q))}`);
        if (cardsById[id]) id += `-${hashId(id + cards.length)}`;

        const card = {
          id,
          deckId,
          question: String(raw.q),
          answer: String(raw.a || ""),
          note: String(raw.note || ""),
          disclaimer: String(raw.disclaimer || ""),
          // The study guide section the card covers, like "3.2 Truthy and
          // Falsy Values". Cards are stored in guide order.
          section: String(raw.section || ""),
          order: cards.length,
          week,
          tags: validTags(raw.tags) || deckTags,
        };
        if (raw.code) {
          card.code = String(raw.code).replace(/\r\n/g, "\n").split("\n");
        }
        cards.push(card);
        cardsById[id] = card;
      }
    }

    // Decks in week order, then those without a week; the sort keeps file
    // order within each week.
    decks.sort((a, b) => (a.week || Infinity) - (b.week || Infinity));
    decks.forEach((d, i) => (d.rank = i));

    $("count").textContent = cards.length;
  }

  function parseCSV(text) {
    const rows = [];
    let row = [];
    let field = "";
    let inQuotes = false;

    for (let i = 0; i < text.length; i++) {
      const ch = text[i];

      if (inQuotes) {
        if (ch !== '"') {
          field += ch;
        } else if (text[i + 1] === '"') {
          field += '"';
          i++;
        } else {
          inQuotes = false;
        }
      } else if (ch === '"') {
        inQuotes = true;
      } else if (ch === ",") {
        row.push(field);
        field = "";
      } else if (ch === "\n" || ch === "\r") {
        if (ch === "\r" && text[i + 1] === "\n") i++;
        row.push(field);
        rows.push(row);
        row = [];
        field = "";
      } else {
        field += ch;
      }
    }

    if (field || row.length) {
      row.push(field);
      rows.push(row);
    }
    return rows.filter((r) => r.some((cell) => cell !== ""));
  }

  // CSV columns: deck_id, deck_name, deck_color, deck_week, deck_tags,
  // card_id, question, answer, note, code, tags, disclaimer, section. One
  // row per card.
  function csvToData(text) {
    const [header = [], ...rows] = parseCSV(text);
    const columns = header.map((name) => name.trim());
    const decksById = new Map();

    for (const row of rows) {
      const get = (name) => {
        const i = columns.indexOf(name);
        return i < 0 ? "" : row[i] || "";
      };

      const deckId = get("deck_id");
      if (!deckId) continue;

      if (!decksById.has(deckId)) {
        decksById.set(deckId, {
          id: deckId,
          name: get("deck_name") || deckId,
          color: get("deck_color"),
          week: get("deck_week"),
          tags: get("deck_tags"),
          cards: [],
        });
      }
      decksById.get(deckId).cards.push({
        id: get("card_id"),
        q: get("question"),
        a: get("answer"),
        note: get("note"),
        disclaimer: get("disclaimer"),
        section: get("section"),
        code: get("code"),
        tags: get("tags"),
      });
    }

    return { decks: [...decksById.values()] };
  }

  // Combines several { decks } objects. Decks with the same id are joined.
  function mergeData(list) {
    const decksById = new Map();

    for (const data of list) {
      for (const d of data?.decks || []) {
        if (!d?.id) continue;
        if (!decksById.has(d.id)) {
          decksById.set(d.id, {
            id: d.id,
            name: d.name,
            color: d.color,
            week: d.week,
            tags: d.tags,
            cards: [],
          });
        }
        decksById.get(d.id).cards.push(...(d.cards || []));
      }
    }

    return { decks: [...decksById.values()] };
  }

  // Loads card files (File objects). `source` is named in the status message.
  // With `keepSession`, the saved session carries on instead of starting over.
  async function loadFiles(files, { source = "", keepSession = false } = {}) {
    const parsed = [];
    const failed = [];

    for (const file of files) {
      const text = await file.text();
      try {
        parsed.push(
          /\.csv$/i.test(file.name) ? csvToData(text) : JSON.parse(text),
        );
      } catch {
        failed.push(file.name);
      }
    }

    const data = mergeData(parsed);
    setCards(data);
    writeStorage(STORAGE_KEYS.cards, data);

    const problems = failed.length
      ? `Couldn't read ${failed.join(", ")}. `
      : "";
    const from = source ? ` from ${source}` : "";
    $("load-message").textContent =
      `${problems}Loaded ${plural(cards.length, "card")} ` +
      `in ${plural(decks.length, "deck")}${from}.`;

    if (!keepSession) deck = ALL_DECKS.id;
    if (browsing) renderBrowse();
    else if (!keepSession || !restoreSession()) startPass();
  }

  // Finds the card files in the cards/ folder. If cards-index.json (next to
  // this page) names any files, only those load. If it's empty or missing,
  // every card file in the server's directory listing loads. Both need the
  // page to be served over http.
  async function findCardFiles(base) {
    const listed = await readManifest(base);
    return listed.length ? listed : readDirectoryListing(base);
  }

  // Names in cards-index.json are relative to the cards/ folder.
  async function readManifest(base) {
    try {
      const res = await fetch(new URL(MANIFEST, location.href), {
        cache: "no-store",
      });
      if (!res.ok) return [];
      const names = await res.json();
      if (!Array.isArray(names)) return [];
      return names
        .filter((name) => typeof name === "string" && CARD_FILE.test(name))
        .map((name) => new URL(name, base));
    } catch {
      return [];
    }
  }

  async function readDirectoryListing(base) {
    try {
      const res = await fetch(base, { cache: "no-store" });
      const isHTML = /html/i.test(res.headers.get("content-type") || "");
      if (!res.ok || !isHTML) return [];

      const listing = new DOMParser().parseFromString(
        await res.text(),
        "text/html",
      );
      return [...listing.querySelectorAll("a[href]")]
        .map((link) => new URL(link.getAttribute("href"), base))
        .filter((url) => {
          const rest = url.pathname.slice(base.pathname.length);
          return (
            url.origin === base.origin &&
            url.pathname.startsWith(base.pathname) &&
            !rest.includes("/") &&
            CARD_FILE.test(url.pathname)
          );
        });
    } catch {
      return [];
    }
  }

  async function autoLoad() {
    const base = new URL(CARDS_DIR, location.href);
    const seen = new Set();
    const files = [];

    for (const url of await findCardFiles(base)) {
      if (seen.has(url.pathname)) continue;
      seen.add(url.pathname);
      try {
        const res = await fetch(url, { cache: "no-store" });
        const name = decodeURIComponent(url.pathname.split("/").pop());
        if (res.ok) files.push(new File([await res.text()], name));
      } catch {
        // Skip a file that fails to download.
      }
    }

    files.sort((a, b) => a.name.localeCompare(b.name));
    if (files.length) {
      loadFiles(files, { source: CARDS_DIR, keepSession: true });
    } else {
      const shown = cards.length ? " Showing the cards from last time." : "";
      $("load-message").textContent =
        `No card files found in ${CARDS_DIR}.${shown}`;
    }
  }

  // ---------------------------------------------------------------------------
  // Abbreviations
  // ---------------------------------------------------------------------------
  // The first time an abbreviation appears on the back of a card it is spelled
  // out, e.g. "Search Engine Optimization (SEO)". Abbreviations on the front
  // are explained in a small key on the back instead.

  const ABBREVIATIONS = {
    HTML5: "HyperText Markup Language, version 5",
    HTML: "HyperText Markup Language",
    CSS: "Cascading Style Sheets",
    JS: "JavaScript",
    DOM: "Document Object Model",
    SEO: "Search Engine Optimization",
    URL: "Uniform Resource Locator",
    HTTPS: "HyperText Transfer Protocol Secure",
    HTTP: "HyperText Transfer Protocol",
    "UTF-8": "Unicode Transformation Format, 8-bit",
    UX: "User Experience",
    E2E: "End-to-End",
    BDD: "Behavior Driven Development",
    API: "Application Programming Interface",
    OOP: "Object-Oriented Programming",
    XML: "Extensible Markup Language",
    XPath: "XML Path Language",
    CLI: "Command-Line Interface",
    IDE: "Integrated Development Environment",
    OS: "Operating System",
    ID: "Identifier",
    JSON: "JavaScript Object Notation",
    UI: "User Interface",
    h1: "heading level 1",
    h6: "heading level 6",
    img: "image",
    div: "division",
    ul: "unordered list",
    ol: "ordered list",
    li: "list item",
    hr: "horizontal rule",
    br: "line break",
    href: "hypertext reference",
    src: "source",
    enctype: "encoding type",
  };

  // "POM" means something different in each deck.
  const POM_BY_DECK = {
    se: "Page Object Model",
    cu: "Project Object Model",
  };

  // Abbreviations inside `code` get their meaning after them, e.g. `px` (pixels).
  const CODE_TOKENS = {
    px: "pixels",
    vw: "viewport width",
    vh: "viewport height",
    rem: "root em",
    em: "relative to the parent font size",
    "%": "percent",
    "<div>": "division",
    "<ul>": "unordered list",
    "<ol>": "ordered list",
    "<li>": "list item",
    "<hr>": "horizontal rule",
    "<br>": "line break",
    "<img>": "image",
    "<a>": "anchor",
    "<p>": "paragraph",
    "<em>": "emphasis",
    "<h1>": "heading level 1",
    "<h6>": "heading level 6",
    "<td>": "table data",
    href: "hypertext reference",
    src: "source",
    alt: "alternative text",
    enctype: "encoding type",
    id: "identifier",
    "var()": "variable",
    "UTF-8": "Unicode Transformation Format, 8-bit",
  };

  // Abbreviations that keep their key entry even though they aren't all caps.
  const MIXED_CASE_ACRONYM = /^(XPath|HTML5|UTF-8)$/;

  // Spelled-out words that need "a" rather than "an", and the reverse.
  const AN_TO_A =
    /\b([Aa])n (?=(?:HyperText|Cascading|Document|Uniform|Behavior|Page|Project|heading|line|list|horizontal|division|JavaScript|Command|Search|User|Unicode)\b)/g;
  const A_TO_AN =
    /\b([Aa]) (?=(?:Extensible|Integrated|Operating|Object-Oriented|Identifier|End-to-End|Application|image|unordered|ordered|encoding)\b)/g;

  function abbreviationsFor(card) {
    const map = { ...ABBREVIATIONS };
    if (POM_BY_DECK[card.deckId]) map.POM = POM_BY_DECK[card.deckId];
    return map;
  }

  // Matches a whole-word abbreviation, with an optional plural "s".
  const abbrPattern = (abbr) =>
    new RegExp(
      "(^|[^\\w-])(" +
        abbr.replace(/[.*+?^${}()|[\]\\-]/g, "\\$&") +
        ")(s?)(?![\\w-])",
    );

  // Text of the card's back, to skip abbreviations it already spells out.
  const backText = (card) =>
    `${card.answer} ${card.note} ${card.disclaimer}`.toLowerCase();

  // Spells out abbreviations in `text` that aren't already in `used`, adding
  // each one it expands to `used`.
  function expandAbbreviations(text, used, card) {
    const back = backText(card);
    const map = abbreviationsFor(card);

    return text
      .split("`")
      .map((segment, i, parts) => {
        const isCode = i % 2 === 1 && i < parts.length - 1;
        return isCode
          ? expandCodeToken(segment, used, back)
          : expandProse(segment, used, back, map);
      })
      .join("");
  }

  function expandCodeToken(token, used, back) {
    const code = `\`${token}\``;
    const meaning = Object.hasOwn(CODE_TOKENS, token) && CODE_TOKENS[token];
    const usedKey = `\`${token}`;
    if (!meaning || used.has(usedKey) || back.includes(meaning.toLowerCase())) {
      return code;
    }
    used.add(usedKey);
    return `${code} (${meaning})`;
  }

  function expandProse(text, used, back, map) {
    let expanded = false;

    for (const [abbr, meaning] of Object.entries(map)) {
      if (used.has(abbr) || back.includes(meaning.toLowerCase())) continue;

      const pattern = abbrPattern(abbr);
      if (!pattern.test(text)) continue;

      used.add(abbr);
      expanded = true;
      text = text.replace(
        pattern,
        (_, before, found, s) => `${before}${meaning}${s} (${found}${s})`,
      );
    }

    // "an HTML page" becomes "a HyperText Markup Language (HTML) page".
    return expanded
      ? text.replace(AN_TO_A, "$1 ").replace(A_TO_AN, "$1n ")
      : text;
  }

  // Abbreviations on the front of the card that the back doesn't spell out,
  // as "SEO = Search Engine Optimization" lines.
  function abbreviationKey(card, used) {
    const back = backText(card);
    const front = card.question
      .split("`")
      .filter((_, i) => i % 2 === 0)
      .join(" ");
    const key = [];

    for (const [abbr, meaning] of Object.entries(abbreviationsFor(card))) {
      const isAcronym =
        abbr.length >= 2 &&
        (abbr === abbr.toUpperCase() || MIXED_CASE_ACRONYM.test(abbr));
      if (used.has(abbr) || !isAcronym) continue;
      if (!abbrPattern(abbr).test(front)) continue;
      if (back.includes(meaning.toLowerCase())) continue;

      // "HTML5" on its own doesn't also need "HTML" in the key.
      const htmlOnlyAsHTML5 =
        abbr === "HTML" &&
        /HTML5/.test(front) &&
        !abbrPattern("HTML").test(front.replace(/HTML5/g, ""));
      if (htmlOnlyAsHTML5) continue;

      key.push(`${abbr} = ${meaning}`);
      used.add(abbr);
    }

    return key;
  }

  // ---------------------------------------------------------------------------
  // Study session
  // ---------------------------------------------------------------------------

  function saveSession() {
    writeStorage(STORAGE_KEYS.ratings, ratings);
    writeStorage(STORAGE_KEYS.session, {
      deck,
      mode,
      randomOrder,
      phase,
      total,
      done,
      repeat: repeats,
      queue: [...(current ? [current] : []), ...queue].map((card) => card.id),
    });
  }

  function restoreSession() {
    try {
      const saved = readStorage(STORAGE_KEYS.session);
      if (!saved) return false;

      deck = saved.deck;
      mode = saved.mode;
      randomOrder = Boolean(saved.randomOrder);
      phase = saved.phase;
      total = saved.total;
      done = saved.done;
      repeats = saved.repeat.filter((id) => cardsById[id]);
      queue = saved.queue
        .filter((id) => cardsById[id])
        .map((id) => ({ ...cardsById[id] }));

      markSelectedMode();
      showNextCard();
      return true;
    } catch {
      return false;
    }
  }

  // Starts a first pass over the selected deck: in guide order, or with
  // Random on, shuffled with unseen and low-rated cards first. The queue
  // holds copies, so state kept for one showing (like the multiple-choice
  // options) doesn't stick to the card.
  function startPass() {
    let pool = deckCards();
    if (mode === "weak") {
      pool = pool.filter((card) => isRated(card) && ratingOf(card) <= WEAK_MAX);
    }
    if (randomOrder) shuffle(pool).sort((a, b) => ratingOf(a) - ratingOf(b));
    else pool.sort(byGuideOrder);
    startQueue(
      "pass",
      pool.map((card) => ({ ...card })),
    );
  }

  function startRepeatPass() {
    const pool = repeats.map((id) => ({ ...cardsById[id] }));
    startQueue("repeat", randomOrder ? shuffle(pool) : pool.sort(byGuideOrder));
  }

  function startQueue(newPhase, newQueue) {
    phase = newPhase;
    queue = newQueue;
    repeats = [];
    total = queue.length;
    done = 0;
    showNextCard();
  }

  function showNextCard() {
    current = queue.shift() || null;
    shown = false;
    answered = false;
    saveSession();
    render();
  }

  function rateCard(rating) {
    ratings[current.id] = rating;
    done++;

    const i = repeats.indexOf(current.id);
    if (rating <= WEAK_MAX && i < 0) repeats.push(current.id);
    else if (rating > WEAK_MAX && i >= 0) repeats.splice(i, 1);

    saveSession();
  }

  // Multiple choice: a right answer moves the rating up one (to at least 3),
  // a wrong one drops it to 0.
  function pickOption(index) {
    if (answered || !current?.options || index >= current.options.length) {
      return;
    }
    current.picked = current.options[index];
    answered = true;

    const correct = current.picked === current.answer;
    rateCard(correct ? Math.min(5, Math.max(ratingOf(current), 2) + 1) : 0);
    render();
  }

  const ACTIONS = {
    flip() {
      shown = true;
      render();
    },
    next: showNextCard,
    repeats: startRepeatPass,
    again: startPass,
  };

  // ---------------------------------------------------------------------------
  // Rendering: shared pieces
  // ---------------------------------------------------------------------------

  const primaryButton = (action, label) =>
    `<button class="btn btn-primary" data-action="${action}">${label}</button>`;

  // "3.2 Truthy and Falsy Values" shows as "§3.2 Truthy and Falsy Values".
  const sectionHTML = (card) =>
    card.section
      ? `<span class="section-label" title="${escapeHTML(card.section)}">
           ${/^\d/.test(card.section) ? "§" : ""}${escapeHTML(card.section)}
         </span>`
      : "";

  function cardHeaderHTML(card, status) {
    const d = findDeck(card.deckId);
    return `
      <div class="card-meta">
        <span class="deck-pill" style="--deck-color: ${d.color}">
          ${escapeHTML(d.name)}${d.week ? ` · Week ${d.week}` : ""}
        </span>
        ${sectionHTML(card)}
        <span>${status}</span>
      </div>`;
  }

  const questionHTML = (card) =>
    `<div class="question">${formatText(card.question)}</div>`;

  const abbrKeyHTML = (key) =>
    key.length
      ? `<div class="abbr-key">${escapeHTML(key.join("; "))}</div>`
      : "";

  const codeHTML = (card) =>
    card.code
      ? `<pre class="code-block">${escapeHTML(card.code.join("\n"))}</pre>`
      : "";

  const noteHTML = (card, used) =>
    card.note
      ? `<div class="note">
           Heads up: ${formatText(expandAbbreviations(card.note, used, card))}
         </div>`
      : "";

  // A footnote for cards where the study guide differs from how the tools
  // really behave. The card teaches the guide's version; this has the real
  // one.
  const disclaimerHTML = (card, used) =>
    card.disclaimer
      ? `<div class="disclaimer">
           <b>Study guide differs:</b>
           ${formatText(expandAbbreviations(card.disclaimer, used, card))}
         </div>`
      : "";

  // The back of a card: abbreviation key, answer, code, note and disclaimer.
  function backHTML(card) {
    const used = new Set();
    const answer = formatText(expandAbbreviations(card.answer, used, card));
    const key = abbreviationKey(card, used);

    // .answer keeps line breaks (white-space: pre-line), so no padding inside.
    return `
      ${abbrKeyHTML(key)}
      <div class="answer">${answer}</div>
      ${codeHTML(card)}
      ${noteHTML(card, used)}
      ${disclaimerHTML(card, used)}`;
  }

  // ---------------------------------------------------------------------------
  // Rendering: study view
  // ---------------------------------------------------------------------------

  function renderTabs() {
    const weeks = [...new Set(decks.map((d) => d.week))]
      .filter(Boolean)
      .sort((a, b) => a - b);
    const weekTabs = weeks.map((week) => ({
      id: WEEK_TAB + week,
      name: `Week ${week}`,
      color: WEEK_COLOR,
    }));

    // Weeks get their own row above the deck tabs.
    $("week-tabs").hidden = !weekTabs.length;
    $("week-tabs").innerHTML =
      `<span class="filter-tabs-label">Weeks</span>` +
      weekTabs.map(tabHTML).join("");

    // Tags get a row of their own too, showing only tags some card has.
    const tagTabs = TAGS.map((t) => ({ ...t, id: TAG_TAB + t.id })).filter(
      (tab) => cards.some((card) => inSelection(card, tab.id)),
    );
    $("tag-tabs").hidden = !tagTabs.length;
    $("tag-tabs").innerHTML =
      `<span class="filter-tabs-label">Tags</span>` +
      tagTabs.map(tabHTML).join("");
    $("tabs").innerHTML = [ALL_DECKS, ...decks].map(tabHTML).join("");

    const selected = [ALL_DECKS, ...weekTabs, ...tagTabs, ...decks].find(
      (d) => d.id === deck,
    );
    $("deck-current").textContent =
      `${selected?.name || ALL_DECKS.name} · ` +
      plural(deckCards().length, "card");
  }

  function tabHTML(d) {
    const inDeck = cards.filter((card) => inSelection(card, d.id));
    const known = inDeck.filter((card) => ratingOf(card) >= KNOWN_MIN);
    return `
      <button
        class="tab"
        style="--deck-color: ${d.color}"
        data-deck="${d.id}"
        aria-pressed="${deck === d.id}"
      >
        ${escapeHTML(d.name)}
        ${d.week ? `<small>Week ${d.week}</small>` : ""}
        <small>${known.length}/${inDeck.length}</small>
      </button>`;
  }

  function renderProgress() {
    const pool = deckCards();

    $("slots").innerHTML = [-1, 0, 1, 2, 3, 4, 5]
      .map((rating) => {
        const count = pool.filter((card) => ratingOf(card) === rating).length;
        const label =
          rating < 0 ? "Not seen" : `${rating} ${RATING_LABELS[rating]}`;
        const width = pool.length ? (count / pool.length) * 100 : 0;
        return `
          <div class="slot">
            <span>${label}</span>
            <span class="bar"><i style="width: ${width}%"></i></span>
            <span class="slot-count">${count}</span>
          </div>`;
      })
      .join("");

    const passName = phase === "pass" ? "First pass" : "Repeat pass";
    $("progress").textContent = current
      ? `${passName}: card ${done + 1} of ${total}. ` +
        `${repeats.length} saved to repeat.`
      : "";
  }

  function renderEmpty(cardEl, controls) {
    cardEl.innerHTML = `
      <div class="card-meta"><span>No cards yet</span></div>
      <div class="finished">
        <b>No cards found.</b>
        <p>
          Put .json or .csv files in the <code>cards</code> folder next to
          this page and serve it with <code>python3 serve.py</code>, or drop
          card files onto this page. They stay in this browser until new ones
          load.
        </p>
      </div>`;
    controls.innerHTML = "";
  }

  function renderFinished(cardEl, controls) {
    let title, detail, button;

    if (repeats.length) {
      const passName = phase === "pass" ? "Pass" : "Repeat pass";
      title = `${passName} done. ${repeats.length} to repeat.`;
      detail =
        "These are the cards you rated 0 to 2. " +
        "Each repeat pass keeps going until none are left.";
      button = primaryButton(
        "repeats",
        `Go over the ${repeats.length} repeats`,
      );
    } else if (mode === "weak" && !total) {
      title = "No weak spots here.";
      detail = "Nothing in this deck is rated 0 to 2.";
      button = primaryButton("again", "Check again");
    } else {
      title = "Deck finished.";
      detail =
        "Every card is rated 3 or higher. Start a new pass to keep it fresh.";
      button = primaryButton("again", "Start a new pass");
    }

    cardEl.innerHTML = `
      <div class="card-meta"><span>Done</span></div>
      <div class="finished">
        <b>${escapeHTML(title)}</b>
        <p>${escapeHTML(detail)}</p>
      </div>`;
    controls.innerHTML = button;
  }

  function quizHTML(card) {
    if (!card.options) {
      const distractors = shuffle(
        cards.filter(
          (other) =>
            other.deckId === card.deckId && other.answer !== card.answer,
        ),
      )
        .slice(0, 3)
        .map((other) => other.answer);
      card.options = shuffle([card.answer, ...distractors]);
    }

    const options = card.options
      .map((option, i) => {
        let state = "";
        if (answered && option === card.answer) state = " right";
        else if (answered && option === card.picked) state = " wrong";

        const text = formatText(
          expandAbbreviations(option, new Set(), card),
        ).replace(/\n/g, "<br>");

        return `
          <button class="option${state}" data-option="${i}" ${answered ? "disabled" : ""}>
            <b>${i + 1}.</b> ${text}
          </button>`;
      })
      .join("");

    let html = `<div class="options">${options}</div>`;
    if (answered) {
      html +=
        abbrKeyHTML(abbreviationKey(card, new Set())) +
        codeHTML(card) +
        noteHTML(card, new Set()) +
        disclaimerHTML(card, new Set());
    }
    return html;
  }

  function ratingButtonsHTML() {
    const buttons = RATING_LABELS.map(
      (label, rating) => `
        <button
          class="rating"
          style="--rating-color: ${RATING_COLORS[rating]}"
          data-rating="${rating}"
          aria-label="${rating}, ${label}"
        >
          ${rating}<span>${label}</span>
        </button>`,
    ).join("");
    return `<div class="ratings">${buttons}</div>`;
  }

  function render() {
    renderTabs();
    renderProgress();

    const cardEl = $("card");
    const controls = $("controls");

    if (!cards.length) return renderEmpty(cardEl, controls);
    if (!current) return renderFinished(cardEl, controls);

    const status = isRated(current)
      ? `Last rating: ${ratingOf(current)}`
      : "New card";
    let body = cardHeaderHTML(current, status) + questionHTML(current);

    if (mode === "quiz") {
      body += quizHTML(current);
      controls.innerHTML = answered ? primaryButton("next", "Next card") : "";
    } else {
      if (shown) body += backHTML(current);
      controls.innerHTML = shown
        ? ratingButtonsHTML()
        : primaryButton("flip", "Show answer");
    }

    cardEl.innerHTML = body;
  }

  // ---------------------------------------------------------------------------
  // Rendering: browse view
  // ---------------------------------------------------------------------------

  function browseCardHTML(card) {
    const d = findDeck(card.deckId);
    const status = isRated(card) ? `Rated ${ratingOf(card)}` : "Not seen";
    return `
      <div class="browse-card" style="--deck-color: ${d.color}">
        ${cardHeaderHTML(card, status)}
        ${questionHTML(card)}
        ${backHTML(card)}
      </div>`;
  }

  const searchableText = (card) =>
    [
      card.question,
      card.answer,
      card.note,
      card.disclaimer,
      card.section,
      ...(card.code || []),
    ]
      .join(" ")
      .toLowerCase();

  function renderBrowse() {
    renderTabs();

    const query = $("search").value.trim().toLowerCase();
    const matches = deckCards().filter(
      (card) => !query || searchableText(card).includes(query),
    );

    let html = "";
    for (const d of decks) {
      const group = matches.filter((card) => card.deckId === d.id);
      if (!group.length) continue;
      if (!findDeck(deck)) {
        html += `<h4 class="deck-heading">${escapeHTML(d.name)}</h4>`;
      }
      html += group.map(browseCardHTML).join("");
    }

    $("browse-list").innerHTML = html || "<p>No cards match that search.</p>";
    $("browse-count").textContent =
      `${plural(matches.length, "card")} ${query ? "match" : "in this deck"}`;
  }

  function showBrowseView(on) {
    browsing = on;
    $("main").classList.toggle("browsing", on);
    $("browse-btn").setAttribute("aria-pressed", on);
    $("browse-btn").textContent = on ? "Back to studying" : "Browse all cards";
  }

  function toggleBrowse() {
    showBrowseView(!browsing);
    if (browsing) {
      deckBeforeBrowsing = deck;
      renderBrowse();
    } else if (deck !== deckBeforeBrowsing) {
      startPass();
    } else {
      render();
    }
  }

  function markSelectedMode() {
    for (const button of document.querySelectorAll("[data-mode]")) {
      button.setAttribute("aria-pressed", button.dataset.mode === mode);
    }
    $("random-btn").setAttribute("aria-pressed", randomOrder);
  }

  // ---------------------------------------------------------------------------
  // Events
  // ---------------------------------------------------------------------------

  $("browse-btn").addEventListener("click", toggleBrowse);
  document.addEventListener("dragover", (e) => e.preventDefault());
  document.addEventListener("drop", (e) => {
    e.preventDefault();
    const files = [...e.dataTransfer.files].filter((f) =>
      CARD_FILE.test(f.name),
    );
    if (files.length) loadFiles(files);
  });

  $("search").addEventListener("input", renderBrowse);

  const onTabClick = (e) => {
    const tab = e.target.closest("[data-deck]");
    if (!tab) return;
    deck = tab.dataset.deck;
    $("deck-picker").open = false;
    if (browsing) renderBrowse();
    else startPass();
  };
  $("tabs").addEventListener("click", onTabClick);
  $("week-tabs").addEventListener("click", onTabClick);
  $("tag-tabs").addEventListener("click", onTabClick);

  $("modes").addEventListener("click", (e) => {
    const button = e.target.closest("[data-mode]");
    if (!button) return;
    if (browsing) showBrowseView(false);
    mode = button.dataset.mode;
    markSelectedMode();
    startPass();
  });

  $("random-btn").addEventListener("click", () => {
    if (browsing) showBrowseView(false);
    randomOrder = !randomOrder;
    markSelectedMode();
    startPass();
  });

  $("controls").addEventListener("click", (e) => {
    const rating = e.target.closest("[data-rating]");
    if (rating) {
      rateCard(Number(rating.dataset.rating));
      showNextCard();
      return;
    }
    const button = e.target.closest("[data-action]");
    if (button) ACTIONS[button.dataset.action]();
  });

  $("card").addEventListener("click", (e) => {
    const option = e.target.closest("[data-option]");
    if (option) pickOption(Number(option.dataset.option));
  });

  $("reset-btn").addEventListener("click", () => {
    for (const card of deckCards()) delete ratings[card.id];
    startPass();
  });

  // Space flips, 0-5 rates; in multiple choice 1-4 picks, Space/Enter moves on.
  document.addEventListener("keydown", (e) => {
    if (browsing || e.target.closest("input, textarea")) return;
    const isSpace = e.key === " ";
    const isEnter = e.key === "Enter";

    if (!current) {
      if (isSpace || isEnter) {
        e.preventDefault();
        (repeats.length ? startRepeatPass : startPass)();
      }
      return;
    }

    if (mode === "quiz") {
      if (/^[1-4]$/.test(e.key)) {
        pickOption(Number(e.key) - 1);
      } else if (answered && (isSpace || isEnter)) {
        e.preventDefault();
        showNextCard();
      }
      return;
    }

    if (isSpace) {
      e.preventDefault();
      if (!shown) ACTIONS.flip();
    } else if (shown && /^[0-5]$/.test(e.key)) {
      rateCard(Number(e.key));
      showNextCard();
    }
  });

  // ---------------------------------------------------------------------------
  // Start
  // ---------------------------------------------------------------------------

  // Show the cards from last time right away, then refresh from cards/.
  try {
    const saved = readStorage(STORAGE_KEYS.cards);
    if (saved) setCards(saved);
  } catch {
    // Ignore a corrupt saved set.
  }

  if (!cards.length) render();
  else if (!restoreSession()) startPass();

  autoLoad();
})();

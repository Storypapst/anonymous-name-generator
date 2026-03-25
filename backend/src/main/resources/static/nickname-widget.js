/**
 * NicknameWidget — a self-contained, framework-agnostic nickname picker.
 *
 * Usage:
 *   NicknameWidget.init('#my-container', { lang: 'de', apiBase: '/api' });
 */
const NicknameWidget = (() => {

  // --- SVG cache to avoid re-fetching ---
  const svgCache = {};

  // --- Pastel color palette ---
  const PASTEL_COLORS = [
    '#FFB3BA', '#FFDFBA', '#FFFFBA', '#BAFFC9', '#BAE1FF',
    '#E8BAFF', '#FFC9DE', '#C9FFE5', '#D4C9FF', '#FFE4C9',
    '#B5EAD7', '#C7CEEA', '#FFDAC1', '#FF9AA2', '#F0E6EF',
    '#D5AAFF', '#85E3FF', '#BFFCC6', '#DBCDF0', '#F2C6DE',
    '#A0CED9', '#FFC6FF', '#CAFFBF', '#9BF6FF', '#FFD6A5',
    '#2D4A3E', '#4A2D3E', '#2D3E4A', '#5C3A21', '#3E2D4A',
    '#1B3A4B', '#4B1B3A', '#3A4B1B', '#6B3FA0', '#A03F6B',
  ];

  function randomPastel() {
    return PASTEL_COLORS[Math.floor(Math.random() * PASTEL_COLORS.length)];
  }

  // --- Luminance calculation ---
  function hexToRgb(hex) {
    const result = /^#?([a-f\d]{2})([a-f\d]{2})([a-f\d]{2})$/i.exec(hex);
    return result ? {
      r: parseInt(result[1], 16),
      g: parseInt(result[2], 16),
      b: parseInt(result[3], 16),
    } : { r: 128, g: 128, b: 128 };
  }

  function luminance(hex) {
    const { r, g, b } = hexToRgb(hex);
    return (0.299 * r + 0.587 * g + 0.114 * b) / 255;
  }

  // --- Fetch and cache SVG (from our own static assets only) ---
  async function fetchSvg(baseUrl, icon) {
    const url = baseUrl + '/' + icon;
    if (svgCache[url]) return svgCache[url];
    try {
      const res = await fetch(url);
      const text = await res.text();
      svgCache[url] = text;
      return text;
    } catch (e) {
      return null;
    }
  }

  // --- Safely inject SVG into container ---
  // Note: SVGs come from our own static assets served by our backend,
  // not from user input, so DOM injection is safe here.
  function injectSvg(container, svgText, fillColor) {
    // Use DOMParser for safer SVG handling
    const parser = new DOMParser();
    const doc = parser.parseFromString(svgText, 'image/svg+xml');
    const svg = doc.querySelector('svg');
    if (!svg) return;

    // Clear container safely
    while (container.firstChild) {
      container.removeChild(container.firstChild);
    }

    // Set SVG attributes
    svg.setAttribute('width', '100%');
    svg.setAttribute('height', '100%');
    svg.classList.add('nw-avatar-svg');

    // Recolor all visible elements: replace black fill/stroke with the target color.
    // Skip elements inside <defs>/<clipPath> and preserve 'none'/'white' values.
    var allEls = svg.querySelectorAll('path, circle, rect, ellipse, line, polyline, polygon, g');
    allEls.forEach(function(el) {
      // Skip elements inside <defs> or <clipPath> — these are masks, not visible shapes
      if (el.closest('defs') || el.closest('clipPath')) return;

      // Recolor fill: only replace dark/black values, leave 'none' and 'white' alone
      var f = el.getAttribute('fill');
      if (f && f !== 'none' && f !== 'white' && f !== '#ffffff' && f !== '#fff') {
        el.setAttribute('fill', fillColor);
      }

      // Recolor stroke: same logic
      var s = el.getAttribute('stroke');
      if (s && s !== 'none' && s !== 'white' && s !== '#ffffff' && s !== '#fff') {
        el.setAttribute('stroke', fillColor);
      }
    });

    container.appendChild(svg);
  }

  // --- Gooey SVG filter (injected once into the page) ---
  function ensureGooFilter() {
    if (document.getElementById('nw-goo')) return;
    var ns = 'http://www.w3.org/2000/svg';
    var svg = document.createElementNS(ns, 'svg');
    svg.setAttribute('style', 'display:none');
    var defs = document.createElementNS(ns, 'defs');
    var filter = document.createElementNS(ns, 'filter');
    filter.setAttribute('id', 'nw-goo');
    var blur = document.createElementNS(ns, 'feGaussianBlur');
    blur.setAttribute('in', 'SourceGraphic');
    blur.setAttribute('stdDeviation', '3');
    blur.setAttribute('result', 'blur');
    var matrix = document.createElementNS(ns, 'feColorMatrix');
    matrix.setAttribute('in', 'blur');
    matrix.setAttribute('mode', 'matrix');
    matrix.setAttribute('values', '1 0 0 0 0  0 1 0 0 0  0 0 1 0 0  0 0 0 22 -5');
    matrix.setAttribute('result', 'goo');
    var comp = document.createElementNS(ns, 'feComposite');
    comp.setAttribute('in', 'SourceGraphic');
    comp.setAttribute('in2', 'goo');
    comp.setAttribute('operator', 'atop');
    filter.appendChild(blur);
    filter.appendChild(matrix);
    filter.appendChild(comp);
    defs.appendChild(filter);
    // Small version with less blur for mini dice
    var filter2 = document.createElementNS(ns, 'filter');
    filter2.setAttribute('id', 'nw-goo-sm');
    var blur2 = document.createElementNS(ns, 'feGaussianBlur');
    blur2.setAttribute('in', 'SourceGraphic');
    blur2.setAttribute('stdDeviation', '1');
    blur2.setAttribute('result', 'blur');
    var matrix2 = document.createElementNS(ns, 'feColorMatrix');
    matrix2.setAttribute('in', 'blur');
    matrix2.setAttribute('mode', 'matrix');
    matrix2.setAttribute('values', '1 0 0 0 0  0 1 0 0 0  0 0 1 0 0  0 0 0 22 -5');
    matrix2.setAttribute('result', 'goo');
    var comp2 = document.createElementNS(ns, 'feComposite');
    comp2.setAttribute('in', 'SourceGraphic');
    comp2.setAttribute('in2', 'goo');
    comp2.setAttribute('operator', 'atop');
    filter2.appendChild(blur2);
    filter2.appendChild(matrix2);
    filter2.appendChild(comp2);
    defs.appendChild(filter2);
    svg.appendChild(defs);
    document.body.appendChild(svg);
  }

  // --- Build a gooey dice element ---
  function createDiceElement(tagName, className) {
    var el = document.createElement(tagName || 'button');
    el.className = className || 'nw-dice-btn';
    el.title = 'Generate new nickname';
    // Inner container for the dot grid
    var inner = document.createElement('div');
    inner.className = 'nw-dice-inner';
    // Two layers: active (colored) + inactive (gray)
    var active = document.createElement('ul');
    active.className = 'nw-dice-dots';
    var inactive = document.createElement('ul');
    inactive.className = 'nw-dice-dots';
    for (var i = 0; i < 9; i++) {
      var dotA = document.createElement('li');
      dotA.className = 'nw-dot nw-dot-active';
      active.appendChild(dotA);
      var dotI = document.createElement('li');
      dotI.className = 'nw-dot nw-dot-inactive';
      inactive.appendChild(dotI);
    }
    inner.appendChild(active);
    inner.appendChild(inactive);
    el.appendChild(inner);
    // Set initial random number
    el.setAttribute('data-nr', Math.floor(Math.random() * 6) + 1);
    return el;
  }

  // --- Roll a dice to a new random number ---
  function rollDice(el) {
    var current = parseInt(el.getAttribute('data-nr') || '0');
    var next;
    do { next = Math.floor(Math.random() * 6) + 1; } while (next === current);
    el.setAttribute('data-nr', next);
  }

  // --- Widget class ---
  class Widget {
    constructor(container, options) {
      options = options || {};
      this.container = typeof container === 'string'
        ? document.querySelector(container)
        : container;
      this.lang = options.lang || 'de';
      this.apiBase = options.apiBase || '/api';
      this.svgBase = options.svgBase || '/animals-svg';
      this.onGenerate = options.onGenerate || null;
      this.history = new Set();
      this.currentNickname = null;
      this.languages = [];

      ensureGooFilter();
      this.render();
      this.loadLanguages().then(() => this.generate());
    }

    render() {
      while (this.container.firstChild) {
        this.container.removeChild(this.container.firstChild);
      }
      this.container.classList.add('nw-widget');

      // Language selector
      this.langSelect = document.createElement('select');
      this.langSelect.className = 'nw-lang-select';
      this.langSelect.addEventListener('change', () => {
        this.lang = this.langSelect.value;
        this.history.clear();
        this.generate();
      });

      // Avatar area
      this.avatarEl = document.createElement('div');
      this.avatarEl.className = 'nw-avatar';

      // Nickname text
      this.nameEl = document.createElement('div');
      this.nameEl.className = 'nw-name';
      this.nameEl.textContent = '...';

      // Gooey dice button
      this.diceBtn = createDiceElement('button', 'nw-dice-btn');
      this.diceBtn.addEventListener('click', () => this.generate());

      // Layout
      var top = document.createElement('div');
      top.className = 'nw-top';
      top.appendChild(this.langSelect);

      var center = document.createElement('div');
      center.className = 'nw-center';
      center.appendChild(this.avatarEl);
      center.appendChild(this.nameEl);

      var bottom = document.createElement('div');
      bottom.className = 'nw-bottom';
      bottom.appendChild(this.diceBtn);

      this.container.appendChild(top);
      this.container.appendChild(center);
      this.container.appendChild(bottom);
    }

    async loadLanguages() {
      try {
        const res = await fetch(this.apiBase + '/languages');
        this.languages = await res.json();
        // Clear select safely
        while (this.langSelect.firstChild) {
          this.langSelect.removeChild(this.langSelect.firstChild);
        }
        for (const lang of this.languages) {
          const opt = document.createElement('option');
          opt.value = lang.code;
          opt.textContent = lang.label;
          if (lang.code === this.lang) opt.selected = true;
          this.langSelect.appendChild(opt);
        }
      } catch (e) {
        console.error('Failed to load languages:', e);
      }
    }

    async generate() {
      rollDice(this.diceBtn);

      const historyParam = Array.from(this.history).join('|');
      const url = this.apiBase + '/generate?lang=' + encodeURIComponent(this.lang) + '&history=' + encodeURIComponent(historyParam);

      try {
        const res = await fetch(url);
        const nick = await res.json();
        this.currentNickname = nick;
        this.history.add(nick.displayName);
        this.nameEl.textContent = nick.displayName;

        await this.updateAvatar(nick.icon);

        if (this.onGenerate) {
          this.onGenerate(nick);
        }
      } catch (e) {
        console.error('Failed to generate nickname:', e);
        this.nameEl.textContent = 'Error generating nickname';
      }
    }

    async updateAvatar(icon) {
      const bgColor = randomPastel();
      const isDark = luminance(bgColor) < 0.5;
      const iconColor = isDark ? '#ffffff' : '#1a1a1a';

      this.avatarEl.style.backgroundColor = bgColor;

      const svgText = await fetchSvg(this.svgBase, icon);
      if (svgText) {
        injectSvg(this.avatarEl, svgText, iconColor);
      } else {
        // Fallback: show animal initial
        while (this.avatarEl.firstChild) {
          this.avatarEl.removeChild(this.avatarEl.firstChild);
        }
        const span = document.createElement('span');
        span.style.color = iconColor;
        span.style.fontSize = '2rem';
        span.textContent = (this.currentNickname && this.currentNickname.animal)
          ? this.currentNickname.animal.charAt(0)
          : '?';
        this.avatarEl.appendChild(span);
      }
    }

    getNickname() {
      return this.currentNickname;
    }
  }

  return {
    init: function(container, options) {
      return new Widget(container, options);
    },
    createDice: createDiceElement,
    rollDice: rollDice
  };
})();

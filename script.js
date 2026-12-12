(() => {
  "use strict";

  const REPOSITORY = "ThisWasAryan/MotoBudsDesktopUtility";
  const REPO_URL = `https://github.com/${REPOSITORY}`;
  const RELEASES_URL = `${REPO_URL}/releases/latest`;
  const API_ROOT = `https://api.github.com/repos/${REPOSITORY}`;

  const $ = (selector, root = document) => root.querySelector(selector);
  const $$ = (selector, root = document) => [...root.querySelectorAll(selector)];
  const reduceMotion = window.matchMedia("(prefers-reduced-motion: reduce)");

  const header = $("[data-header]");
  const navToggle = $("[data-nav-toggle]");
  const nav = $("[data-nav]");

  const setHeaderState = () => header?.classList.toggle("scrolled", window.scrollY > 12);
  setHeaderState();
  window.addEventListener("scroll", setHeaderState, { passive: true });

  const closeNav = () => {
    if (!nav || !navToggle) return;
    nav.classList.remove("open");
    navToggle.setAttribute("aria-expanded", "false");
    const srText = $(".sr-only", navToggle);
    if (srText) srText.textContent = "Open navigation";
  };

  navToggle?.addEventListener("click", () => {
    const shouldOpen = navToggle.getAttribute("aria-expanded") !== "true";
    navToggle.setAttribute("aria-expanded", String(shouldOpen));
    nav?.classList.toggle("open", shouldOpen);
    const srText = $(".sr-only", navToggle);
    if (srText) srText.textContent = shouldOpen ? "Close navigation" : "Open navigation";
  });

  if (nav) $$('a[href^="#"]', nav).forEach((link) => link.addEventListener("click", closeNav));
  document.addEventListener("click", (event) => {
    if (nav?.classList.contains("open") && !nav.contains(event.target) && !navToggle?.contains(event.target)) {
      closeNav();
    }
  });
  document.addEventListener("keydown", (event) => {
    if (event.key === "Escape" && nav?.classList.contains("open")) {
      closeNav();
      navToggle?.focus();
    }
  });

  // Download page platform messaging (always keep Linux packages visible; never hide Linux on Windows visitors)
  const platformString = `${navigator.userAgentData?.platform || ""} ${navigator.platform || ""} ${navigator.userAgent || ""}`.toLowerCase();
  const detectedPlatform = platformString.includes("win") ? "windows" : platformString.includes("linux") ? "linux" : "other";
  const detectedBanner = $("[data-detected-platform]");
  const detectedText = $("[data-detected-platform] span");

  if (detectedText) {
    if (detectedPlatform === "linux") {
      detectedText.textContent = "Linux detected — v3.0.0 native installers highlighted below.";
    } else if (detectedPlatform === "windows") {
      detectedText.textContent = "Windows detected — Windows builds are currently paused (see notice below).";
      detectedBanner?.classList.add("is-warn");
    } else {
      detectedText.textContent = "Active v3.0.0 Linux packages & Windows status";
    }
  }

  const screenshotData = {
    overview: {
      file: "overview", width: 2040, height: 1440, label: "Overview Hub", index: "01 / 09",
      title: "Everything important, zero sidebar clutter",
      copy: "Control ANC, EQ presets, Audio modes, Preferences, and Ring Left/Right/Both from one unified workstation while keeping Case last-seen memory visible.",
      alt: "Moto Buds v3.0.0 Overview Hub with Noise Control, 10-band EQ spectrum, and Ring controls"
    },
    picker: {
      file: "device-picker", width: 2040, height: 1440, label: "Bluetooth Device Picker", index: "02 / 09",
      title: "Zero hardcoded MACs",
      copy: "Choose your paired earbuds on first launch, connect Bluetooth inline, refresh scans, or enter a MAC address manually — and switch anytime in Preferences.",
      alt: "First-launch Bluetooth Device Picker with inline Connect Bluetooth and manual MAC entry"
    },
    connect: {
      file: "connect-screen", width: 2040, height: 1440, label: "Connect Screen", index: "03 / 09",
      title: "Clean hardware stage & live log trace",
      copy: "Connect manually or automatically on launch, re-register your device MAC anytime, and toggle Developer Mode to view real-time RFCOMM traces right on screen.",
      alt: "Clean Connect Screen displaying registered device and bottom-right Developer Mode log trace"
    },
    sound: {
      file: "sound", width: 2040, height: 1440, label: "Sound & LDAC", index: "04 / 09",
      title: "Audio codecs & bottom telemetry bar",
      copy: "Toggle Hi-Res LDAC, Game Mode, and Volume Boost while monitoring Left/Right/Case battery and cycling Noise Control right from the sub-view footer.",
      alt: "Sound settings view with Hi-Res Audio, Game Mode, Volume Boost, and bottom telemetry bar"
    },
    equalizer: {
      file: "equalizer", width: 2040, height: 1440, label: "10-Band Equalizer", index: "05 / 09",
      title: "Studio faders synced from hardware",
      copy: "Reads your earbuds' stored EQ profile over opcode 0x0305 on connect, pairs presets with Bass/Treble macros, and pushes live IEEE-754 float32 tuning.",
      alt: "Studio 10-band Equalizer with custom faders, presets, and Bass/Treble macros"
    },
    gestures: {
      file: "gestures", width: 2040, height: 1440, label: "Touch Gestures", index: "06 / 09",
      title: "Independent taps, desktop media ready",
      copy: "Configure Double Tap, Triple Tap, and Press & Hold separately per earbud — bridged seamlessly to Linux desktop media players with mpris-proxy.",
      alt: "Gesture configuration menu with distinct Left and Right tap actions"
    },
    fit: {
      file: "fit-test", width: 2040, height: 1440, label: "Ear Tip Fit Test", index: "07 / 09",
      title: "Know when the acoustic seal is right",
      copy: "Run an acoustic seal diagnostic test when both buds are seated and inspect independent Left and Right seal verdicts right back on the hub.",
      alt: "Ear Tip Fit Test diagnostics showing independent Left and Right pass results"
    },
    find: {
      file: "find-device", width: 2040, height: 1440, label: "Find My Device", index: "08 / 09",
      title: "Ring Left, Right, or Both safely",
      copy: "Trigger high-frequency finder chimes independently or together, backed by hearing safety confirmation whenever earbuds are detected in ear.",
      alt: "Find My Device view with Ring Left, Ring Right, and Ring Both buttons"
    },
    settings: {
      file: "settings", width: 2040, height: 1440, label: "Preferences & Dev Mode", index: "09 / 09",
      title: "Tunable behavior and live PDU logs",
      copy: "Control In-Ear Detection, System Tray minimization, Auto-Connect on launch, MAC re-registration, and Developer Mode bottom-right hex log tracing.",
      alt: "Preferences menu with Developer Mode live log trace overlay active"
    }
  };

  const tabs = $$('[role="tab"][data-shot]');
  const shotWindow = $(".showcase-window");
  const shotPanel = $("#showcase-panel");
  const decodedShots = new Set(["overview"]);
  const pendingPreloads = new Map();
  let shotRequestId = 0;
  let swapTimer = null;

  const preloadShot = (key) => {
    const data = screenshotData[key];
    if (!data) return Promise.resolve();
    if (decodedShots.has(data.file)) return Promise.resolve();
    if (pendingPreloads.has(data.file)) return pendingPreloads.get(data.file);

    const promise = new Promise((resolve) => {
      const probe = new Image();
      probe.decoding = "async";
      if ("fetchPriority" in probe) probe.fetchPriority = "low";
      const finish = (ok) => {
        if (ok) decodedShots.add(data.file);
        pendingPreloads.delete(data.file);
        resolve();
      };
      probe.onload = () => {
        if (typeof probe.decode === "function") {
          probe.decode().then(() => finish(true), () => finish(true));
        } else {
          finish(true);
        }
      };
      probe.onerror = () => finish(false);
      probe.src = `assets/screenshots/${data.file}.webp`;
    });

    pendingPreloads.set(data.file, promise);
    return promise;
  };

  const applyShotData = (data) => {
    const source = $("[data-shot-source]");
    const image = $("[data-shot-image]");
    if (source) source.srcset = `assets/screenshots/${data.file}.webp`;
    if (image) {
      image.src = `assets/screenshots/${data.file}.png`;
      image.width = data.width;
      image.height = data.height;
      image.alt = data.alt;
    }
  };

  const updateScreenshot = async (tab, moveFocus = false) => {
    const data = screenshotData[tab.dataset.shot];
    if (!data) return;

    tabs.forEach((item) => {
      const selected = item === tab;
      item.setAttribute("aria-selected", String(selected));
      item.tabIndex = selected ? 0 : -1;
    });

    shotPanel?.setAttribute("aria-labelledby", tab.id);
    tab.scrollIntoView({ block: "nearest", inline: "nearest" });

    const label = $("[data-shot-label]");
    const index = $("[data-shot-index]");
    const title = $("[data-shot-title]");
    const copy = $("[data-shot-copy]");
    if (label) label.textContent = data.label;
    if (index) index.textContent = data.index;
    if (title) title.textContent = data.title;
    if (copy) copy.textContent = data.copy;

    if (moveFocus) tab.focus();

    const reqId = ++shotRequestId;
    if (swapTimer) window.clearTimeout(swapTimer);

    if (decodedShots.has(data.file)) {
      shotWindow?.classList.remove("is-loading");
      if (reduceMotion.matches) {
        applyShotData(data);
        shotWindow?.classList.remove("changing");
      } else {
        shotWindow?.classList.add("changing");
        swapTimer = window.setTimeout(() => {
          if (reqId !== shotRequestId) return;
          applyShotData(data);
          shotWindow?.classList.remove("changing");
        }, 120);
      }
      return;
    }

    // Hide the stale screenshot immediately so old UI never lingers beneath the new tab's caption
    shotWindow?.classList.remove("changing");
    shotWindow?.classList.add("is-loading");

    await preloadShot(tab.dataset.shot);
    if (reqId !== shotRequestId) return;

    applyShotData(data);
    const image = $("[data-shot-image]");
    if (image && typeof image.decode === "function") {
      try { await image.decode(); } catch { /* ignore decode fallback */ }
    }
    if (reqId !== shotRequestId) return;
    shotWindow?.classList.remove("is-loading");
  };

  const scheduleWarmup = () => {
    const queue = Object.keys(screenshotData).filter((k) => k !== "overview");
    const runNext = () => {
      const next = queue.shift();
      if (!next) return;
      preloadShot(next).then(() => {
        if (queue.length) window.setTimeout(runNext, 90);
      });
    };
    if ("requestIdleCallback" in window) {
      window.requestIdleCallback(runNext, { timeout: 1500 });
    } else {
      window.setTimeout(runNext, 600);
    }
  };
  if (document.readyState === "complete") scheduleWarmup();
  else window.addEventListener("load", scheduleWarmup, { once: true });

  tabs.forEach((tab, index) => {
    tab.addEventListener("pointerenter", () => preloadShot(tab.dataset.shot));
    tab.addEventListener("focus", () => preloadShot(tab.dataset.shot));
    tab.addEventListener("click", () => updateScreenshot(tab));
    tab.addEventListener("keydown", (event) => {
      if (!["ArrowRight", "ArrowLeft", "ArrowDown", "ArrowUp", "Home", "End"].includes(event.key)) return;
      event.preventDefault();
      let next = index;
      if (event.key === "ArrowRight" || event.key === "ArrowDown") next = (index + 1) % tabs.length;
      if (event.key === "ArrowLeft" || event.key === "ArrowUp") next = (index - 1 + tabs.length) % tabs.length;
      if (event.key === "Home") next = 0;
      if (event.key === "End") next = tabs.length - 1;
      updateScreenshot(tabs[next], true);
    });
  });

  const featureCards = $$(".feature-card[data-feature-link]");
  const scrollBehavior = () => (reduceMotion.matches ? "auto" : "smooth");

  featureCards.forEach((card) => {
    card.addEventListener("click", () => {
      if (card.dataset.featureSection) {
        const section = $("#" + card.dataset.featureSection);
        section?.scrollIntoView({ behavior: scrollBehavior() });
        return;
      }
      const showcase = $("#showcase");
      showcase?.scrollIntoView({ behavior: scrollBehavior() });
      const targetShot = card.dataset.featureShot || "overview";
      const tab = tabs.find((t) => t.dataset.shot === targetShot);
      if (tab) updateScreenshot(tab, true);
    });
    card.addEventListener("keydown", (event) => {
      if (event.key === "Enter" || event.key === " ") {
        event.preventDefault();
        card.click();
      }
    });
  });

  if ("IntersectionObserver" in window && !reduceMotion.matches) {
    const revealObserver = new IntersectionObserver((entries, observer) => {
      entries.forEach((entry) => {
        if (!entry.isIntersecting) return;
        entry.target.classList.add("visible");
        observer.unobserve(entry.target);
      });
    }, { threshold: 0.1, rootMargin: "0px 0px -24px" });
    $$(".reveal").forEach((item) => revealObserver.observe(item));
  } else {
    $$(".reveal").forEach((item) => item.classList.add("visible"));
  }

  const parallax = $("[data-parallax]");
  if (parallax && !reduceMotion.matches && window.matchMedia("(pointer: fine)").matches) {
    window.addEventListener("pointermove", (event) => {
      const x = (event.clientX / window.innerWidth - 0.5) * 7;
      const y = (event.clientY / window.innerHeight - 0.5) * 5;
      parallax.style.transform = `translate3d(${x}px, ${y}px, 0)`;
    }, { passive: true });
  }

  const compactNumber = (value) => {
    if (value < 1000) return String(value);
    return `${(value / 1000).toFixed(value >= 10000 ? 0 : 1)}k`;
  };
  const formatBytes = (bytes) => {
    if (!Number.isFinite(bytes) || bytes <= 0) return "";
    if (bytes < 1024 * 1024) return `${Math.round(bytes / 1024)} KB`;
    return `${(bytes / (1024 * 1024)).toFixed(1)} MB`;
  };
  const updateVersion = (version) => {
    if (!version) return;
    $$("[data-version]").forEach((item) => { item.textContent = version; });
  };
  const applyAsset = (kind, asset, fallbackMeta) => {
    const link = $(`[data-asset="${kind}"]`);
    if (!link) return;
    link.href = asset?.browser_download_url || RELEASES_URL;
    link.target = "_blank";
    link.rel = "noreferrer";
    const meta = $("[data-asset-meta]", link);
    if (meta && asset) meta.textContent = `${formatBytes(asset.size)} · ${asset.name}`;
    else if (meta) meta.textContent = fallbackMeta;
  };

  const loadGitHubData = async () => {
    try {
      const [releaseResponse, repoResponse] = await Promise.all([
        fetch(`${API_ROOT}/releases/latest`, { headers: { Accept: "application/vnd.github+json" } }),
        fetch(API_ROOT, { headers: { Accept: "application/vnd.github+json" } })
      ]);

      if (repoResponse.ok) {
        const repository = await repoResponse.json();
        const count = repository.stargazers_count;
        const starElement = $("[data-star-count]");
        if (starElement && Number.isFinite(count)) {
          starElement.textContent = compactNumber(count);
          starElement.setAttribute("aria-label", `${count} GitHub ${count === 1 ? "star" : "stars"}`);
        }
      }

      if (!releaseResponse.ok) throw new Error("Release information unavailable");
      const release = await releaseResponse.json();
      updateVersion(release.tag_name);
      const assets = Array.isArray(release.assets) ? release.assets : [];
      const find = (predicate) => assets.find((asset) => predicate(asset.name || ""));
      applyAsset("linux-deb", find((name) => /\.deb$/i.test(name)), "DEB · motobudsdesktoputility_3.0.0_amd64.deb");
      applyAsset("linux-appimage", find((name) => /\.appimage$/i.test(name)), "AppImage · Moto Buds Utility-3.0.0.AppImage");
    } catch (error) {
      console.info("Using static GitHub release fallbacks.", error);
      [
        ["linux-deb", "DEB · Open the latest release"],
        ["linux-appimage", "AppImage · Open the latest release"]
      ].forEach(([kind, meta]) => applyAsset(kind, null, meta));
    }
  };

  $$("[data-asset]").forEach((link) => {
    link.target = "_blank";
    link.rel = "noreferrer";
  });
  const yearEl = $("[data-year]");
  if (yearEl) yearEl.textContent = new Date().getFullYear();
  loadGitHubData();
})();

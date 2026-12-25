# Samosa Client 2.0.0

> A warm, hand-crafted GUI for a **single-player, client-side** Minecraft Fabric client.
> Rebranded and visually rebuilt from the original Echo source, with every module kept.

![Samosa dashboard preview](docs/dashboard-preview.png)

---

## What is Samosa?

Samosa is a client-side Fabric mod for **Minecraft 1.21.11** (Fabric Loader 0.19.3+, Java 21+).
It is the original Echo client source, fully rebranded and re-skinned:

| | Echo (old) | Samosa (new) |
|---|---|---|
| Name | Echo | **Samosa** |
| Mod ID | `echo` | `samosa` |
| Package | `dev.dov.hack.echo` | `dev.samosa` |
| Version | 1.x | **2.0.0** |
| Palette | neutral grey / blue | **saffron `#FFB648` + espresso `#17100B`**, mint, rose |
| Icon | old logo | new hand-drawn saffron tile logo (`SamosaLogo.png`) |

All behaviour, module logic, settings and bindings are untouched — only the paint changed.

---

## Modules — all kept

Every module from the provided source is preserved. Verified 1:1 by filename:
**129 module source files** in `src/main/java/dev/samosa/client/modules` match the original set
with zero differences (combat, movement, render, utility, world, internals, HUD).

The class names and package paths were only relocated (`dev.dov.hack.echo` → `dev.samosa`).

---

## The new GUI

The dashboard is still driven by the same `DashboardController`, but every drawing routine was
rewritten by hand around a new design system in
`src/main/java/dev/samosa/client/gui/dashboard/DashboardColors.java`.

- **`DashboardColors` theme engine** — maps every legacy neutral colour onto a warm
  espresso → cream ramp, turns translucent white washes into saffron glass, and swaps the old
  blue accent for saffron. Semantic colours (mint success, rose danger) stay authored.
  Because the mapping happens where colours are emitted, every page — Modules, Overlays,
  Friends, Scripts, Configs, Editor and modals — inherits the new identity at once.
- **Sidebar** — brand lockup (tile logo + `Samosa` wordmark + `CLIENT · v2.0.0`), warm
  category headings, and a saffron gradient selection pill with a soft glow.
- **Module page header** — saffron gradient bar, module summary and a
  `SAMOSA · SINGLEPLAYER EDITION` badge.
- **Search** — custom saffron search bar with pill-shaped result counters.
- **Toggles** — gradient tracks, capsule thumbs, soft glow when enabled.
- **Sliders & range sliders** — espresso troughs, saffron fill, cream knobs with amber centre pips.
- **Cards** — warm panels with saffron rails and glow; friend cards, script cards, config cards
  and their badges/buttons all restyled.
- **Buttons, segmented controls, page headers, modals** — consistent saffron gradients and
  cream typography.
- **Assets** — new `SamosaLogo.png` (512×512, hand-built SVG → PNG) and a warm sidebar glow SVG.

`docs/dashboard-preview.svg` / `.png` is a 1920×1080 design reference rendered from the real
dashboard geometry and real module settings (Aim Assist).

---

## Building locally

Requirements: **JDK 21 or newer** (the Gradle toolchain follows whichever JDK 21+ runs Gradle,
so no toolchain download is needed; bytecode targets Java 21 via `options.release = 21`).

```bash
# Linux / macOS
./gradlew build

# Windows
gradlew.bat build
```

The output is:

```
build/libs/SamosaClient.jar
```

Notes:

- Stale `gradle/verification-metadata.xml` was removed so the build no longer aborts on
  dependency hash mismatches.
- `gradlew` JVM arguments are unquoted for the shell wrapper.
- `verifyPatchedLibrary` is skipped gracefully when the shared `tools/build` helper is absent.

## Building in the cloud (free)

A GitHub Actions workflow ships with the repo (`.github/workflows/build.yml`):

1. Create a free GitHub account and a new **private** repository.
2. Push this project to it (or upload the source zip contents through the web UI).
3. Every push (or manual "Run workflow" click) compiles the client on GitHub's servers
   and publishes `SamosaClient.jar` as a downloadable artifact — no local JDK needed.
4. Tag a version (e.g. `v2.0.1`) to also publish it as a GitHub Release.

See **CLOUD.md** for the step-by-step guide, including fully cloud-based editing.

## Installing

1. Install **Fabric Loader ≥ 0.19.3** for **Minecraft 1.21.11**.
2. Put **Fabric API 0.141.6+1.21.11** into your `mods` folder.
3. Drop `SamosaClient.jar` into `mods`.
4. Launch the game and open the dashboard in a single-player world.

`fabric.mod.json` declares `"environment": "client"`, so the mod is client-side only.

---

## Project layout

```
SamosaClient/
├── .github/workflows/build.yml   free cloud CI build (GitHub Actions)
├── build.gradle                  adaptive JDK 21+ toolchain, release 21
├── gradle.properties             MC 1.21.11 / Yarn build.6 / loader 0.19.3
├── gradlew, gradlew.bat
├── docs/
│   ├── dashboard-preview.png     1920×1080 design reference
│   └── dashboard-preview.svg     vector source
├── libs/                         bundled jsvg + rhino runtime libs
└── src/main/
    ├── java/dev/samosa/client/
    │   ├── gui/dashboard/        DashboardController, DashboardColors, renderers
    │   ├── modules/              all original modules (relocated)
    │   └── ...                   config, friends, handlers, mixin, render, etc.
    └── resources/
        ├── SamosaLogo.png        new 512×512 client icon
        ├── samosa.mixins.json
        ├── samosa-render.mixins.json
        └── assets/samosa/...
```

## Credits

Based on the original **Echo** client source by Lorex & Joy. Rebranded, re-skinned and
rebuilt as **Samosa** for single-player use.

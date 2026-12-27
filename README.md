<p align="center">
  <a href="https://github.com/jeremykenedy/lumen-breaker#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.6402ceec32b5.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.94416f2c7706.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.1453a5933f0e.svg"><img src="art/banner-light.3a033f922685.svg#gh-light-mode-only" alt="Lumen Breaker" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/lumen-breaker#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.4f71cf90b95a.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.7fbe50ea5e44.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.225d0a740602.svg"><img src="art/banner-dark.5745df8d4b97.svg#gh-dark-mode-only" alt="Lumen Breaker" width="800"></picture></a>
</p>

<p align="center">An offline brick-breaker screensaver with a 24-stage campaign, physical power ups and up to eight balls.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center"><a href="https://github.com/jeremykenedy/lumen-breaker/releases/latest"><img src="https://img.shields.io/github/v/release/jeremykenedy/lumen-breaker" alt="Latest release"></a> <a href="https://github.com/jeremykenedy/lumen-breaker/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/lumen-breaker/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a> <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache License 2.0"></a></p>
<p align="center"><a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a> <a href="https://github.com/jeremykenedy/lumen-breaker"><img src="https://img.shields.io/badge/GitHub-Star-64748b" alt="Star this repository"></a> <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-ec4899" alt="Sponsor on GitHub"></a></p>


![Lumen Breaker 1.1.0 playing on Android TV with lit material bricks and a shaded ball](art/screenshots/lumen-preview-code4-api34.png)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Install](#install)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Device verification](#device-verification)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you get | Guide |
| --- | --- | --- |
| Campaign | Play through 24 stages, then start again. Choose timed rounds, physical clears, Endless or Practice. | [Gameplay](docs/configuration.md#campaign-and-game-options) |
| Material surfaces | Enamel, Metal or Glass bricks, a metal paddle, shaded balls and four cabinet backgrounds. | [Gallery](docs/screenshots.md) |
| Multiball and power ups | Start with up to eight balls. Catch falling ball splits, a wider paddle and slow motion. | [Game options](docs/configuration.md#campaign-and-game-options) |
| Sixteen settings | Choose the materials, palette, game pacing, paddle size, strength, trails and effects. | [Configuration](docs/configuration.md) |
| Remote controls | Readable D-pad settings, fullscreen Preview and persistent options | [Controls](docs/configuration.md) |
| Offline runtime | No ads, tracking, analytics, permissions or network access | [Privacy](docs/privacy.md) |

## Requirements

Android 6.0/API 23 or later with DreamService support, a TV remote and permission to install APKs. This minimum is a build declaration; see the actual device matrix. The standalone installer needs Python 3.10+ and Android Platform Tools on a computer. Fire OS may need a compatible picker because stock Settings can hide third-party dreams.

## Install

[Download the signed APK](https://github.com/jeremykenedy/lumen-breaker/releases/latest/download/lumen-breaker.apk), or use the guided installer:

```sh
git clone https://github.com/jeremykenedy/lumen-breaker.git
cd lumen-breaker
python3 install.py --serial YOUR_TV_IP:5555
```

Open Lumen Breaker from your apps for settings and Preview. Installing does not select it or change TV timers. Select it separately using a supported picker. [Installation, update and removal](docs/installation.md).

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided installation, launcher choices, screensaver selection and supported timer/protection controls. Set it up first:

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Toolkit catalog registration follows the verified signed app release. If the entry is absent, update Toolkit when its integration release is available. After registration, install/select/update/remove use these verified Toolkit command forms:

```sh
firetv-screensavers --install=lumen-breaker
screensaver --set=lumen-breaker
firetv-screensavers --install=lumen-breaker
firetv-screensavers --uninstall=lumen-breaker --yes --force
```

Repeated installation updates. Select another saver before removal. Fire TV UI discovers installed dreams and can open native settings; it does not provide a generic editor for these sixteen choices. [Integration contract](docs/integrations.md).

## Device verification

| Target | Tested | Limits |
| --- | --- | --- |
| Google TV emulator, Android 14/API 34, 1920 x 1080 | Code 4 native Preview and settings captures | Physical pacing and vendor idle behavior need separate checks. |
| Physical Amazon AFTDEC012E, Android 11/API 30 | Earlier 1.0 runtime only | Historical evidence does not validate 1.1 performance. |
| Other Fire TV, Android TV and Google TV | Untested | Check the device model, OS and display dimensions. |

The scene uses the actual native View size. Native 4K, API 28 hardware and every-device compatibility are unverified. [Measurements and limitations](docs/verification.md).

## Documentation

Start with the [documentation index](docs/index.md), [configuration](docs/configuration.md), [native gallery](docs/screenshots.md) or [build instructions](docs/building.md).

Show some love by [starring this repository on GitHub](https://github.com/jeremykenedy/lumen-breaker).

## License

This project is open-sourced software licensed under the [Apache License 2.0](LICENSE). Required notices are in [NOTICE](NOTICE) and bundled in the APK.

# Lumen Breaker 1.1.0

A 24-stage autonomous campaign with physical power ups, up to eight balls and configurable game pacing. Cached raster materials replace the original flat brick fills.

## Upgrade guide

Update from 1.0.0 code 3 to 1.1.0 code 4 with the signed APK using the same package and signing certificate.

```sh
shasum -a 256 -c lumen-breaker.apk.sha256
adb -s YOUR_TV_IP:5555 install -r lumen-breaker.apk
```

Existing choices remain saved. New choices use their defaults. Open Lumen Breaker to adjust campaign progression, power ups, paddle size, strength, materials, cabinet, trails and the level time limit. The selected Dream and TV timers are unchanged by installation. No database, cache, account or dependency changes are required.

Android normally blocks a downgrade. Keep the previous APK and your preferred option values for a corrective update. Removing the app deletes its local choices.

## Breaking changes

None. The package, signing identity, Android API 23 minimum and offline provider contract remain in place. Gallery now advances through 24 stages. New game controls use the defaults in the [configuration guide](https://github.com/jeremykenedy/lumen-breaker/blob/v1.1.0/docs/configuration.md). Existing visual choices remain valid.

## Major changes

A complete 24-stage campaign progresses through twelve board patterns and twelve variations. Endless and Practice offer alternate sequences. Boards advance after a physical clear or an optional time limit. Timed transitions are recorded separately from clears.

Ball count choices expand to eight. Physical falling power ups add multiball, a wider paddle and slow motion. Pickups must contact the paddle. Extra balls can miss and leave while the configured starting count continues to relaunch.

Lit raster materials provide enamel, metal and glass bricks, a metal paddle and shaded spherical balls. Four cabinet backgrounds and separate trail settings join the original palette, lighting and effects choices.

## Minor changes and fixes

Sixteen remote-controlled options include level pacing, paddle size, brick strength and power ups. Existing settings survive an in-place update. The renderer caches its raster materials, bounds active effects and stops animation callbacks when paused or detached.

## Verification and limits

Twenty gameplay and settings tests passed with 100% line and branch coverage across the Android-free physics and options. A raster material test verifies surface variation, material differences, transparency and bounded bitmap dimensions. The signed code 4 APK passed identity, offline packaging and permission checks.

Native Preview and settings were captured at 1920 x 1080 on Google TV API 34. Visual inspection found a repeating background grain pattern, which was corrected and checked in a second capture. The native gallery and bundled Dream thumbnail use those corrected captures. Two separate Preview frames show changing brick damage, a moving ball and a falling pickup.

Physical TV pacing, sustained thermal behavior, further settings and lifecycle combinations, and a physical 1.0.0 to 1.1.0 upgrade have not been measured for this release. The native sample does not establish those results. The final package contains the same executable DEX as the reviewed candidate, with its Dream thumbnail refreshed from the native capture.

[Changes from 1.0.0](https://github.com/jeremykenedy/lumen-breaker/compare/v1.0.0...v1.1.0)

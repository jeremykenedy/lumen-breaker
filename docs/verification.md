# 1.1.0 verification status

The candidate is version 1.1.0 code 4. Host verification passed twenty gameplay and options tests, 327 of 327 lines and 286 of 286 branches. Material raster checks passed. The signed APK passed packaging, identity and offline checks. Existing signing certificate SHA-256 remains `d3404786108a0b54fab7bedb1119d3851bd688cdea9c4712155a9582852182e4`.

The Google TV API 34 native Preview and settings were captured at 1920 x 1080 and visually inspected. Two Preview frames show the moving ball, changed bricks and a falling pickup. Review identified a repeating pattern in the initial cabinet grain. The corrected candidate removed it in the next native capture. The [current gallery](screenshots.md) records the exact review artifact.

Physical pacing, sustained thermal behavior, further settings and lifecycle combinations, ordinary vendor idle Dream behavior and a physical 1.0.0 to 1.1.0 upgrade have not been measured for this release. The final package executable DEX matches the native-reviewed candidate byte for byte. The observations below describe the earlier release and do not establish 1.1 performance.

# Device verification

## Status

Runtime code 2 passed native and physical checks, including independent moving
review. Final signed code 3 passed the in-place upgrade, native Preview, settings,
metadata-thumbnail and strict restoration gate on API 34. This is evidence for
this release, not owner acceptance or every-device compatibility.

| Device | Platform | Output | Evidence |
| --- | --- | --- | --- |
| Physical Amazon AFTDEC012E | Android 11/API 30 | 1920x 1080 | Native Preview/default and maximum load, D-pad/persistence, same-PID pause/resume and normal five-minute idle Dream |
| Google TV emulator | Android 14/API 34 | 1920x 1080 | D-pad/schema/invalid values, persistence, pause/resume/recreation, default89.70s and max 14.73s recordings |
| Other Fire TV/Android TV/Google TV | Untested | Unverified | Volunteers needed; report model, API/OS, resolution, behavior and results through the repository issue tracker |

On physical hardware, three clean SurfaceFlinger new-presentation windows each measured approximately 60 FPS for default Preview, maximum-load Preview and actual Dream. Each window was about1.5s and excluded recording load. These are bounded observations, not a sustained thermal or universal 60 FPS claim. A gfx counter divided by a narrower host query bracket read61.2-61.3; that proxy is qualified and is not used as the frame rate.

Actual PID memory snapshots: default77,675KiB PSS, max78,909KiB, Dream52,081KiB. They are snapshots, not peak-memory bounds. The renderer used actual 1920x 1080 Views. Native 4K, other hardware, reboot persistence and long thermal behavior remain untested.

The original 300000ms idle delay was unchanged. Last observed unbound at290.47s, first normal non-test Dream bound at301.00s; no input stamp changed during idle. Dream's separate moving observation lasted54.63s, with a49.55s native recording. Preview recordings lasted24.52s(default) and 14.54s(max). Recording frame rate is not clean application pacing.

All59 preexisting APK hashes, UIDs, runtime grants, scoped appops, provider values,51UI preferences, external bytes/existence and tracked OS/network configuration were restored. Original Aerial selection was restored. Final Main was awake with no Dream, two bound accessibility services and guard present. Lumen 2 was retained stopped after final provider reads. Normal live memory counters and IP lifetime passage were qualified rather than written back.

No API 28/ARM32, all-device compatibility, final production package or owner visual acceptance is inferred from this gate. Capture provenance is in [the gallery](screenshots.md).

## Independent moving review and browser documentation

A separate reviewer played the physical default, maximum-load and normal Dream
recordings at normal speed through their endings and sampled actual frames. The
longer emulator default recording was also reviewed. No new sample fault was
identified. This supports final packaging validation, not owner acceptance or
an every-frame certificate.

Local rendered README checks covered light/dark themes, desktop 1280px and
mobile 320px, each with normal and reduced motion. All eight banner sources
loaded; normal versions changed after 1.4 seconds and still versions remained identical.
Real-time 8.3-second sampled loops covered the 7-second cycle at desktop and mobile size without
illustration escape or text clipping. The native screenshot gallery loaded all
three original 1920x1080 captures. These browser checks validate documentation,
not native gameplay performance. Final code 3 packaging and native captures passed the separate API 34 gate.

## Final signed package gate

The exact 74,551-byte APK SHA-256 is
`fc0513f85fc8563cd8463546108bbf5ea9c459ab72465c669b126fcc6c14269c`.
Its installed signing certificate is
`d3404786108a0b54fab7bedb1119d3851bd688cdea9c4712155a9582852182e4`.
The code 2-to3 update retained all nine settings and the schema. A settled native
Preview ran at actual 1920x1080, counters advanced, and Back returned to settings.
The installed code 3 metadata thumbnail rendered in the UI 69 picker without Select.
Neither a device capture override nor a bundled host thumbnail was present, so
the image came from the app's own Dream metadata.

All 34 preexisting APK identities, UIDs, runtime grants/flags, scoped appops,
providers, UI 14 preferences, external bytes/directories, OS and network state
were restored apart from the authorized Lumen 2-to3 APK replacement. UI 69 kept
WRITE_SECURE_SETTINGS denied, its temporary fixture stayed absent, and the older
card fixtures were preserved. Final state was Google Home awake, Dream null,
zero bound accessibility services, guard stopped and Lumen 3 retained stopped
with no PID. The package-only export appop and canonical files were restored
immediately in finally; no UID appop, permission or timer write occurred.
No repeated physical performance or five-minute Dream claim is inferred from
this packaging-only gate.

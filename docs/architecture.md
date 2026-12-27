# Architecture

`BreakerGame` advances autonomous physics at 120 fixed steps per second. The View interpolates positions for display. Circle and rectangle contacts remove real bricks. Armored bricks require additional hits. The predictive paddle has finite travel speed and reaction time. Misses and relaunches occur without resetting the board.

A 24-stage campaign contains twelve formations and twelve variations. Campaign, Endless and Practice control the sequence. A separate optional time limit advances a slow board. Diagnostics distinguish timed transitions from actual clears. The completed campaign restarts continuously.

Each active ball collides independently with the same live board. Six pooled pickups fall from destroyed bricks and require contact with the paddle. Pickups add up to eight simultaneous balls, widen the paddle or slow movement. Extra balls leave after a miss. Stage transitions restore the configured starting ball count. Fragments, pickups, balls and trail histories all have fixed bounds.

`BreakerOptions` validates sixteen choices and per-choice or whole-scene randomization without Android dependencies. Existing preference keys and values remain valid.

`MaterialAtlas` rasterizes surface lighting, beveled normals, texture and highlights once during scene construction. Enamel, Metal and Glass each have distinct light responses. The renderer reuses these bitmaps for bricks, a metal paddle and shaded spherical balls. Four cabinet textures are also cached. `BreakerSceneView` draws at the View dimensions and adds interpolated trails, physical pickups and impact particles. It draws no gameplay text.

Preview and Dream use the same scene. Pausing stops Choreographer callbacks. Resuming resets frame timing to avoid a large catch-up jump. Detaching stops callbacks. A new process builds a new game from persisted choices. SettingsActivity and SettingsProvider adapt Android preferences. No runtime SDK or third-party dependency is bundled.

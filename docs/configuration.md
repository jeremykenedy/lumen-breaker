# Configuration

Open Lumen Breaker from the TV app list. Up and Down move focus. Left, Right or Select change a choice. **Preview animation** opens fullscreen play. Back returns to settings. Changes apply when the next Preview or Dream starts.

| Setting | Default | Choices |
| --- | --- | --- |
| Ball speed | Steady | Relaxed, Steady, Brisk |
| Palette | Porcelain | Porcelain, Lagoon, Ember, Iris |
| Formations | Gallery | Gallery, Arches, Chevron, Terraces |
| Brick density | Balanced | Airy, Balanced, Dense |
| Starting balls | Solo | Solo, Duet, Trio, Quartet, Six, Eight |
| Impact effects | Refined | Clean, Refined, Lively |
| Lighting | Balanced | Dim, Balanced, Bright |
| Slow board drift | Slow | None, Slow |
| Level progression | Campaign | Campaign, Endless, Practice |
| Power ups | Varied | Off, Multiball, Varied |
| Paddle size | Standard | Compact, Standard, Wide |
| Brick strength | Progressive | Single, Progressive, Armored |
| Brick material | Enamel | Enamel, Metal, Glass |
| Cabinet | Midnight | Midnight, Obsidian, Warm, Ocean |
| Ball trails | Silk | Off, Short, Silk, Long |
| Level time limit | Two minutes | Off, One minute, Two minutes, Three minutes |

Each choice supports Random. **Randomize all on start** chooses all sixteen options for a new scene without overwriting saved individual choices. An update retains existing saved values and supplies defaults for new choices.

## Campaign and game options

Gallery plays a 24-stage campaign. Twelve board patterns have a second set of variations with gaps, changing colors and progressive armor. After the last stage, a new campaign begins. A board advances after a real clear or the selected time limit. A timed advance counts separately from a clear in the scene diagnostics. Choose **Off** for the time limit to wait for physical clears throughout.

**Endless** chooses a board pattern for each new round. **Practice** repeats the opening stage. Selecting a named formation keeps that pattern across rounds. The paddle has finite movement and reaction time. Balls can miss and relaunch with the remaining bricks in place.

Up to eight balls can play at once. **Starting balls** sets the count at the beginning of every stage. A multiball pickup splits an active ball into two extra trajectories, up to eight total. Missing an extra ball removes it until another pickup. The configured starting count continues to relaunch.

Every sixth destroyed brick drops a pickup when Power ups is enabled. **Multiball** drops only ball splits. **Varied** cycles ball splits, a wider paddle and slow motion. A pickup must cross the paddle to activate. Wider paddle and slow motion last 15 seconds. A pickup that misses falls away.

Enamel, Metal and Glass change the lit brick surfaces. Cabinet chooses the background independently. Ball trails and Impact effects have separate controls. Lighting controls overall material brightness. Slow board drift can be disabled.

## Integration

The app-owned provider is `content://com.jeremykenedy.lumenbreaker.settings/settings`. `/schema` returns keys, allowed values and defaults. It accepts the declared keys and values. It contains visual preferences. Other installed apps can read and change these preferences. See the [integration contract](integrations.md).

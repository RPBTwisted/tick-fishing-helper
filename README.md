# 3-Tick Fishing Helper

A RuneLite plugin that makes 3-tick barbarian fishing learnable by telling you
**exactly what to click next**, click by click, instead of leaving you to keep
the rhythm and the click order in your head.

It is a visual/audio guide only — it never clicks or moves anything for you.

## What it does

- **Click sequencer** — an overlay lists every click of the current cycle and
  highlights the next one. It advances as you click (it listens to your actual
  menu clicks) and re-anchors itself on every Fishing XP drop.
- **Inventory highlights** — the item you should click *right now* glows in the
  action color (green by default); the item after it gets a dimmer preview
  outline so your cursor can head there early.
- **Fishing spot highlight** — spots are always outlined, and turn the action
  color on the click where you should re-click the spot.
- **Tick metronome** — pips showing your position in the 3-tick cycle, plus an
  optional sound each game tick with a distinct sound on the action tick.

## The sequences it guides

Tick 1 of every cycle is the tick you receive Fishing XP — the skilling timer
is 0 on that tick, so the timer delay must happen *on* it.

| Situation | Clicks |
|---|---|
| No fish in inventory | knife → log → spot |
| Drop mode (default) | knife → log → drop fish → spot |
| Eat mode, below threshold | knife → log → knife → fish → spot (roe accumulates) |
| Eat mode, roe/caviar ≥ threshold | eat roe/caviar → knife → fish → spot |

Fish are only cut in eat mode - cutting is what builds the roe/caviar that
becomes the timer step. In drop mode the fish is dropped whole.

Eat mode ("Eat roe/caviar" in the config): cutting leaping fish stacks up
roe/caviar; once the stack reaches your threshold, eating it on the XP-drop
tick replaces the knife-log combo (eating non-karambwan food also sets the
skilling timer to 3).

The herb + swamp tar method is also supported ("Timer method" in the config):
any clean low-level herb (guam through irit) combined with swamp tar, with a
pestle and mortar in the inventory. The two combine clicks count in either
order. The cycle length is configurable (2–5) for 2-tick variants.

## Warnings it gives you

- **Missing supplies** - a red overlay line if your inventory lacks what the
  current method needs (log, knife, herb, swamp tar, pestle & mortar).
- **Accidental completion** - if you gain Fletching XP (log became a stock) or
  Herblore XP (herb tar actually got made), a red alert tells you the timer
  action completed instead of being interrupted, so you know that cycle broke
  and why your log is gone.
- **Eat mode incoming** - with eat mode on, your roe/caviar shows an x/x
  progress counter (like an item charge count) toward the eat threshold, and
  gets an outline in the dedicated eat-warning color (cyan by default,
  distinct from the next-step orange) starting a couple of catches before the
  threshold - so the switch from knife-log to eating doesn't ambush you.
  Toggle: "Warn before eat mode".

Multiple knives are supported naturally: every knife in your inventory is
highlighted on knife steps, so you can click whichever is closest.

## Running it

Requirements: JDK 11+ (tested on 17) and Gradle.

```
gradle runClient
```

This launches a full RuneLite client with the plugin loaded. Log in, enable
**3-Tick Fishing Helper** in the plugin list, and go fish.

### Using it in your normal RuneLite install (sideloading)

```
gradle deploy
```

This copies the plugin jar into `~/.runelite/sideloaded-plugins`. RuneLite
only loads jars from that folder when started with `--developer-mode`: open
**RuneLite (configure)** from the Start Menu (or the launcher settings), put
`--developer-mode` in the **Client arguments** field, and save. Every launch
after that (including through the Jagex launcher) loads the plugin. After
code changes, run `gradle deploy` again and restart the client.

The `runelite-plugin.properties` file is also set up should you ever want to
submit it to the Plugin Hub.

## How the sync works

- A **Fishing XP drop** resets the metronome to tick 1 and rebuilds the click
  sequence from your current inventory (fish held? roe stack size?).
- Your **menu clicks** advance the pointer through the sequence. Matching is
  lenient: skipping a step doesn't wedge the guide, and starting a new
  knife/herb/eat click after finishing a cycle resyncs to you.
- If no Fishing XP arrives for a while (configurable idle timeout), the
  metronome pauses and the overlay shows the first click to start back up.

## Config highlights

- **Timer method** - knife + log, or herb + tar
- **Eat roe/caviar** + **threshold** - enables the eat variant above
- **Cycle length** - 3 for 3-tick, 2 for 2-tick methods
- **Tick sound / volume** - audible metronome using the GE plop sounds
- **Action / secondary colors** - now-click vs next-click colors

## Fair-play note

This plugin only draws overlays and plays sounds based on information the
game client already shows you. All inputs are your own — that keeps it within
Jagex's third-party client rules, same category as Plugin Hub metronome and
fishing plugins.

# Space Adventureering 302

COMP302 Fall 2026 – Group 12 – Design 1 partial demo.

## Run
Java 17 or newer.

```
javac -d out $(find src -name "*.java")
java -cp out:src sa302.Main          (Windows: java -cp "out;src" sa302.Main)
```

IntelliJ / Eclipse: open the folder, mark `src` as the source folder, run `sa302.Main`.

## What works
- Main menu: **New Game**, **Build Mode** (placeholder), **Exit**
- New Game (`GameController.selectMapSource(RANDOM)`): arrow keys move the hero
  (walls and enemies block it, Energy decreases); `1` equips the weapon, `2` the armor (SHIELD increases).

## Packages (logical architecture, Design 1 Section 1)
| Layer | Package | Classes in this demo |
|---|---|---|
| UI | `sa302.ui.screens` | MainMenuScreen, PlayScreen (implements GameListener) |
| Application | `sa302.application.controllers` | GameController, GameListener, MapSource |
| Domain | `sa302.domain.model` | PlaySession, Level, Tile, Character, Hero, Enemy, Inventory, InventorySlot, Item, Container, Action, Effect, ActionName, Direction, ItemKind, Result |
| Domain | `sa302.domain.generation` | LevelGenerator |

## Design alternatives in the code (Design 1, Section 5)
- 5.1 Actions: `Action` and `Effect` interfaces in `sa302.domain.model` (TAKE, OPEN, SEARCH and BREAK implement them).
- 5.2 `Character` is the abstract superclass of `Hero` and `Enemy`; a `Tile` holds one `Character` occupant.
- 5.3 `Item` has a `kind` attribute (`ItemKind`) instead of one subclass per kind.
- 5.4 Observer: `PlayScreen` implements `GameListener`, so the controller never depends on a screen class.

The UI only calls GameController; the game rules are in the domain classes (Model-View separation).
Sprites in `src/sa302/ui/assets` are cut from the course tilesets.

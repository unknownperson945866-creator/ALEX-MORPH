# Built-in test model assets

ALEX MORPH now includes three small, low-complexity geometry fixtures:

- `alexmorph:lion` — body, head, mane, tail, and four legs.
- `alexmorph:slime` — body, inner core, and eyes.
- `alexmorph:robot` — body, head, arms, and legs.

## Asset format

These files use the project-local `alexmorph:model_v1` JSON fixture schema. Each bone has a name, optional parent, pivot, and axis-aligned cube list. Texture metadata currently uses a placeholder base color; no PNG textures are included yet.

## Important testing status

These are geometry test assets committed as resources. The current project does not yet have a runtime JSON model loader, model renderer, morph selection screen, or animation engine, so the assets are not selectable/renderable in-game yet. They are intended as known sample inputs for implementing and testing those systems next.

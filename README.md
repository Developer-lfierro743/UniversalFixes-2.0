# UniversalFixes 2.0

Cross-mod compatibility and crash patches for Luis's NeoForge 1.20.1 modpack.
Every fix is a small, surgical mixin against a specific upstream bug - no rebalancing, no gameplay changes.

## Included fixes

| # | Mod | Bug | Fix |
|---|-----|-----|-----|
| 1 | Tinkers' Construct 3.12.1.231 + Mantle | `tconstruct:tools/parts/fake_storage_block_casting` has no `cast` field, defaults to `Ingredient.EMPTY`; the JEI display fetch then throws `IllegalStateException: Casts cannot be empty` (logged as ERROR by Mantle on every launch) | `MaterialCastingRecipeMixin`: treat a cast that resolves to zero items like the existing empty-fluids guard - the broken recipe is simply skipped from JEI |

## Building

GitHub Actions only (the toolchain needs more than the 2GB cgroup available locally).
Push to branch `1.20.1` (or tag `v*`) and the workflow builds + publishes a release `mc-1.20.1-<sha>`.

## Installing

Drop the production jar (not the `-sources` one) into `mods/`.
Tinkers' Construct and Mantle are *optional* dependencies - the mod is safe standalone.

## Adding a new fix

1. New mixin class under `dev.lfierro.universalfixes.mixin.<modname>`
2. Register it in `universalfixes.mixins.json`
3. Keep `require = 0` / `required = false` conventions so a missing or updated target mod degrades to a log warning, never a crash
4. Bump `mod_version` in `gradle.properties`, push, let CI release

## License

MIT

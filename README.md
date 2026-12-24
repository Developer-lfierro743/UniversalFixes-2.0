# UniversalFixes 2.0

**A growing collection of surgical, behavior-safe mixin patches that fix known bugs in popular mods.**
Built for modpacks: if your log shows one of the errors below, this mod makes it go away.

Modpacks stack dozens of mods, and upstream bugs slip into stable releases - so everyone ends up living with the same ERROR spam or crash. UniversalFixes ships tiny, targeted fixes instead of waiting on upstream, and every fix is conditional: if a target mod is missing or has changed, you get a log warning, **never a crash**.

## Fixes included

### 1. Tinkers' Construct - `Casts cannot be empty` JEI error spam

| | |
|---|---|
| **Error signature** | `java.lang.IllegalStateException: Casts cannot be empty` at `slimeknights.tconstruct.library.recipe.casting.DisplayCastingRecipe$Builder.build` |
| **Seen as** | `[Mantle/]: Failed to fetch JEI recipes for multi recipe tconstruct:tools/parts/fake_storage_block_casting` (logged as ERROR on every launch) |
| **Affects** | Tinkers' Construct 1.20.1 + JEI - reproduced on **3.12.1.231 (latest 1.20.1 build)**; every pack, not just yours |
| **Root cause** | The `fake_storage_block_casting` recipe JSON has no `cast` field, so it defaults to `Ingredient.EMPTY`; the JEI display builder collapses that to zero casts and throws. Upstream guards the empty-fluids case but forgot the empty-cast case. |
| **Behavior after fix** | The broken recipe is skipped from JEI (it is uncastable anyway). All other casting recipes are untouched. |
| **Safe if you update Tinkers** | Yes - the patch no-ops with a log warning instead of crashing. |

## Install (NeoForge 1.20.1)

1. Grab the production jar from [Releases](https://github.com/Developer-lfierro743/UniversalFixes-2.0/releases) (not the `-sources` one)
2. Drop it into your `mods/` folder
3. Done. Tinkers' Construct and Mantle are *optional* dependencies - the mod is safe to keep installed without them

Client-safe: patches only affect JEI display fetching and logging. No gameplay rebalancing, ever.

## Found a bug this should fix?

[Open a fix request](https://github.com/Developer-lfierro743/UniversalFixes-2.0/issues/new?template=fix-request.yml) with:

- Mod name + exact version
- The exact error line (and ~20 lines of log around it)
- When it happens (startup / JEI load / in-game) and whether the game crashes

Good fit = an upstream bug that is safe to patch client-side. It ships as the next fix in the next release.

## Building

GitHub Actions only - the NeoForge 1.20.1 toolchain needs more memory than most dev containers allow.
Push to branch `1.20.1` (or tag `v*`) and the workflow builds and publishes a `mc-1.20.1-<sha>` release with SHA256 checksums.

## License

MIT

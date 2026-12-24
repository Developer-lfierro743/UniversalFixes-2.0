package dev.lfierro.universalfixes.mixin.tconstruct;

import java.util.List;

import net.minecraft.world.item.crafting.Ingredient;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import slimeknights.tconstruct.library.recipe.casting.material.MaterialCastingRecipe;

/**
 * TConstruct 3.12.1.231 (latest 1.20.1): MaterialCastingRecipe.getRecipes() guards the
 * empty-fluids case but not the empty-cast case. The data recipe
 * tconstruct:tools/parts/fake_storage_block_casting has no "cast" field, so its cast
 * defaults to Ingredient.EMPTY; DisplayCastingRecipe.Builder.cast(Ingredient) then
 * collapses it to a zero-length list (List.of(cast.getItems())) and
 * DisplayCastingRecipe.Builder.build() throws "Casts cannot be empty" during the JEI
 * display fetch. Mantle logs it as an ERROR for every launch.
 *
 * Fix: treat "cast resolves to zero items" exactly like the existing empty-fluids guard,
 * producing no JEI display for that recipe instead of throwing.
 */
@Mixin(value = MaterialCastingRecipe.class, remap = false, priority = 900)
public abstract class MaterialCastingRecipeMixin {

    @Redirect(
        method = "getRecipes(Lnet/minecraft/core/RegistryAccess;)Ljava/util/List;",
        at = @At(
            value = "INVOKE",
            target = "Ljava/util/List;isEmpty()Z"
        ),
        require = 0,
        remap = false
    )
    private boolean universalfixes$skipRecipesWithBrokenCasts(List<?> fluids) {
        Ingredient cast = ((MaterialCastingRecipe) (Object) this).getCast();
        if (cast.getItems().length == 0) {
            // upstream would throw IllegalStateException("Casts cannot be empty") at build();
            // take the same "no multi recipes" branch the empty-fluids case takes
            return true;
        }

        return fluids.isEmpty();
    }
}

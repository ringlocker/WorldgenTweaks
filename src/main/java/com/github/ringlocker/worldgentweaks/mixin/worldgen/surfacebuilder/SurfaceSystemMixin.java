package com.github.ringlocker.worldgentweaks.mixin.worldgen.surfacebuilder;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(SurfaceSystem.class)
public class SurfaceSystemMixin {

    @Inject(method = "topMaterial", at = @At("RETURN"), cancellable = true)
    private void steepSurfaceTopMaterial(CallbackInfoReturnable<Optional<BlockState>> cir, @Local SurfaceRules.Context context) {
        cir.setReturnValue(cir.getReturnValue().map(state -> state.is(BlockTags.DIRT) && context.steep.test() ? Blocks.STONE.defaultBlockState() : state));
    }

    @ModifyExpressionValue(method = {"buildSurface"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/SurfaceRules$SurfaceRule;tryApply(III)Lnet/minecraft/world/level/block/state/BlockState;")})
    private BlockState steepSurfaceBuildSurface(BlockState original, @Local SurfaceRules.Context context) {
        return original != null && original.is(BlockTags.DIRT) && context.steep.test() ? Blocks.STONE.defaultBlockState() : original;
    }

}

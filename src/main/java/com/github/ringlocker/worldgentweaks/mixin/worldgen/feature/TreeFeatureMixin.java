package com.github.ringlocker.worldgentweaks.mixin.worldgen.feature;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

@Mixin(TreeFeature.class)
public class TreeFeatureMixin {

    @Shadow @Final private static int BLOCK_UPDATE_FLAGS;

    @Inject(method = "place(Lnet/minecraft/world/level/levelgen/feature/FeaturePlaceContext;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/structure/BoundingBox;encapsulatingPositions(Ljava/lang/Iterable;)Ljava/util/Optional;", shift = At.Shift.BEFORE))
    private void snowOnLeaves(FeaturePlaceContext<TreeConfiguration> featurePlaceContext, CallbackInfoReturnable<Boolean> cir, @Local(ordinal = 2) Set<BlockPos> leaves) {
        WorldGenLevel world = featurePlaceContext.level();
        for (BlockPos leafPos : leaves) {
            BlockPos snowPos = leafPos.above();
            if (world.isEmptyBlock(snowPos) && world.getBiome(snowPos).value().shouldSnow(world, snowPos)) {
                world.setBlock(snowPos, Blocks.SNOW.defaultBlockState(), BLOCK_UPDATE_FLAGS);
            }
        }
    }

}

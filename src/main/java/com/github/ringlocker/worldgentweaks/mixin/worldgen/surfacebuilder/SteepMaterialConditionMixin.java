package com.github.ringlocker.worldgentweaks.mixin.worldgen.surfacebuilder;

import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(SurfaceRules.Context.SteepMaterialCondition.class)
public abstract class SteepMaterialConditionMixin extends SurfaceRules.LazyXZCondition {

    SteepMaterialConditionMixin(SurfaceRules.Context context) {
        super(context);
    }

    /**
     * @author ringlocker
     * @reason fixes MC-258859
     */
    @Overwrite
    public boolean compute() {
        int x = this.context.blockX & 15;
        int z = this.context.blockZ & 15;
        int north = Math.max(z - 1, 0);
        int south = Math.min(z + 1, 15);
        ChunkAccess chunk = this.context.chunk;
        int northY = chunk.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, north);
        int southY = chunk.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, south);
        if (Math.abs(southY - northY) >= 4) {
            return true;
        } else {
            int west = Math.max(x - 1, 0);
            int east = Math.min(x + 1, 15);
            int westY = chunk.getHeight(Heightmap.Types.WORLD_SURFACE_WG, west, z);
            int eastY = chunk.getHeight(Heightmap.Types.WORLD_SURFACE_WG, east, z);
            return Math.abs(westY - eastY) >= 4;
        }
    }

}

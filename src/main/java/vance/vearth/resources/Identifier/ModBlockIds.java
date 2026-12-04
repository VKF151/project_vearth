package vance.vearth.resources.Identifier;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import vance.vearth.Project_vearth;

public class ModBlockIds {
    public static final ResourceKey<Block> LCL = create("lcl");

    public static ResourceKey<Block> create(String name) {
        return ResourceKey.create(Registries.BLOCK, Project_vearth.id(name));
    }
}

package vance.vearth.resources.Identifier;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.material.Fluid;
import vance.vearth.Project_vearth;

public class ModFluidIds {
    public static final ResourceKey<Fluid> LCL = create("lcl");

    public static ResourceKey<Fluid> create(String name) {
        return ResourceKey.create(Registries.FLUID, Project_vearth.id(name));
    }
}

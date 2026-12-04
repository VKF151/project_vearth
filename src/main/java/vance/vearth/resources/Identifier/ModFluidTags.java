package vance.vearth.resources.Identifier;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import vance.vearth.Project_vearth;

public class ModFluidTags {
    public static final TagKey<Fluid> LCL = TagKey.create(Registries.FLUID, Project_vearth.id("lcl"));
}

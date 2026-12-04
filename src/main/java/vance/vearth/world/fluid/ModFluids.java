package vance.vearth.world.fluid;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import vance.vearth.resources.Identifier.ModFluidIds;
import vance.vearth.world.fluid.vearth.PerfluorocarbonFluid;

public class ModFluids {
    public static final FlowingFluid LCL_STILL = register(ModFluidIds.LCL_STILL, new PerfluorocarbonFluid.Source());
    public static final FlowingFluid LCL_FLOWING = register(ModFluidIds.LCL_FLOWING, new PerfluorocarbonFluid.Flowing());

    private static FlowingFluid register(ResourceKey<Fluid> key, FlowingFluid fluid) {
        return Registry.register(BuiltInRegistries.FLUID, key, fluid);
    }

    public static void initialize() {}
}

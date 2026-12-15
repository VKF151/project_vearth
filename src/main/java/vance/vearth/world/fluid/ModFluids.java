package vance.vearth.world.fluid;

import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FogType;
import vance.vearth.resources.Identifier.ModFluidIds;
import vance.vearth.resources.Identifier.ModItemIds;
import vance.vearth.world.fluid.vearth.PerfluorocarbonFluid;

public class ModFluids {
    public static final FlowingFluid LCL;

    private static FlowingFluid register(ResourceKey<Fluid> key, FlowingFluid fluid) {
        return Registry.register(BuiltInRegistries.FLUID, key, fluid);
    }

    static {
        LCL = register(ModFluidIds.LCL, new PerfluorocarbonFluid(Fluid.Properties.of().bucketItem(ModItemIds.LCL_BUCKET).soundEvent(SoundEvents.BUCKET_FILL).dripParticle(ParticleTypes.DRIPPING_WATER).explosionResistance(100.0F).drag(0.8F).fogType(FogType.WATER).useCameraPositionForFogDetection().fallDistanceMultiplier(0.0F).dripstoneTransferProbability((double)0.17578125F).pathfindable()));

        for(Fluid fluid : BuiltInRegistries.FLUID) {

            for (FluidState state : fluid.getStateDefinition().getPossibleStates()) {
                Fluid.FLUID_STATE_REGISTRY.add(state);
            }
        }
    }

    public static void initialize() {}
}

package vance.vearth.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.FluidTags;
import vance.vearth.resources.Identifier.ModFluidIds;
import vance.vearth.resources.Identifier.ModFluidTags;

import java.util.concurrent.CompletableFuture;

public class VearthFluidTagProvider extends FabricTagsProvider.FluidTagsProvider {
    public VearthFluidTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }


    @Override
    protected void addTags(HolderLookup.Provider provider) {
        builder(ModFluidTags.LCL)
                .add(ModFluidIds.LCL_STILL)
                .add(ModFluidIds.LCL_FLOWING);
        builder(FluidTags.WATER)
                .add(ModFluidIds.LCL_STILL)
                .add(ModFluidIds.LCL_FLOWING);
    }
}

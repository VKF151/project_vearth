package vance.vearth;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import org.jspecify.annotations.NonNull;
import vance.vearth.datagen.VearthFluidTagProvider;
import vance.vearth.datagen.VearthItemTagProvider;
import vance.vearth.world.level.levelgen.feature.ModFeatures;

public class Project_vearthDataGenerator implements DataGeneratorEntrypoint {


	@Override
	public void onInitializeDataGenerator(@NonNull FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(VearthItemTagProvider::new);
		pack.addProvider(VearthFluidTagProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.FEATURE, ModFeatures::bootstrap);


	}
}

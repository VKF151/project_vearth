package vance.vearth;

import com.google.common.collect.ImmutableSet;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import vance.vearth.world.block.ModBlocks;
import vance.vearth.resources.components.ModComponents;
import vance.vearth.resources.gravity.GravityHandler;
import vance.vearth.world.fluid.ModFluids;
import vance.vearth.world.item.ModItems;
import vance.vearth.resources.registry.ModRegistries;
import vance.vearth.world.ModGameRules;
import vance.vearth.world.effects.ModMobEffects;
import vance.vearth.world.item.crafting.SmithingRepairRecipe;
import vance.vearth.world.item.crafting.SmithingSuitRecipe;
import vance.vearth.world.item.equipment.spaceSuit.SuitDesigns;
import vance.vearth.world.item.equipment.spaceSuit.SuitMaterials;
import vance.vearth.world.level.levelgen.feature.ModFeatures;

public class Project_vearth implements ModInitializer {
	public static final String MOD_ID = "project_vearth";
	public static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath(MOD_ID, name);
	}
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final Holder<PoiType> OPEN_ECHOFLOWER = PoiTypes.register(ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, id("open_echoflower")), ImmutableSet.copyOf(ModBlocks.OPEN_ECHOFLOWER.getStateDefinition().getPossibleStates()), 0, 1);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.initialize();
		ModComponents.initialize();
		GravityHandler.register();
		RecipeSynchronization.synchronizeRecipeSerializer(SMITHING_SUIT_RECIPE_SERIALIZER);
		RecipeSynchronization.synchronizeRecipeSerializer(SMITHING_REPAIR_RECIPE_SERIALIZER);
		ModRegistries.initialize();
		SuitDesigns.initialize();
		SuitMaterials.initialize();
		ModFeatures.initialize();
		ModMobEffects.initialize();
		ModGameRules.initialize();
		ModFluids.initialize();

		ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipFlag, lines) -> {
			if (stack.has(ModComponents.RESPIRANT_STORAGE)) {
				int storedOxygen = stack.get(ModComponents.RESPIRANT_STORAGE).respirantAmount();
				int maxOxygen = stack.get(ModComponents.RESPIRANT_STORAGE).maxRespirantAmount();
				lines.add(Component.literal("Oxygen: " + storedOxygen + " / " + maxOxygen).withColor(TextColor.WHITE));
			}
		});

	}
	public static final RecipeSerializer<SmithingSuitRecipe> SMITHING_SUIT_RECIPE_SERIALIZER = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER,
			Identifier.fromNamespaceAndPath(MOD_ID, "smithing_suit"),
			new RecipeSerializer<>(SmithingSuitRecipe.MAP_CODEC, SmithingSuitRecipe.STREAM_CODEC)
	);
	public static final RecipeType<SmithingSuitRecipe> SMITHING_SUIT_RECIPE_TYPE = Registry.register(
			BuiltInRegistries.RECIPE_TYPE,
			Identifier.fromNamespaceAndPath(MOD_ID, "smithing_suit"),
			new RecipeType<SmithingSuitRecipe>() {}
	);
	public static final RecipeSerializer<SmithingRepairRecipe> SMITHING_REPAIR_RECIPE_SERIALIZER = Registry.register(
			BuiltInRegistries.RECIPE_SERIALIZER,
			Identifier.fromNamespaceAndPath(MOD_ID, "smithing_repair"),
			new RecipeSerializer<>(SmithingRepairRecipe.MAP_CODEC, SmithingRepairRecipe.STREAM_CODEC)
	);
	public static final RecipeType<SmithingRepairRecipe> SMITHING_REPAIR_RECIPE_TYPE = Registry.register(
			BuiltInRegistries.RECIPE_TYPE,
			Identifier.fromNamespaceAndPath(MOD_ID, "smithing_repair"),
			new RecipeType<SmithingRepairRecipe>() {}
	);
}
package vance.vearth.world.item.crafting;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Optional;

public class SmithingRepairRecipe extends SimpleSmithingRecipe {
    private final Ingredient template;
    private final Ingredient base;
    private final Ingredient addition;
    protected SmithingRepairRecipe(CommonInfo commonInfo, final Ingredient template, final Ingredient base, final Ingredient addition) {
        super(commonInfo);
        this.template = template;
        this.base = base;
        this.addition = addition;
    }

    public static final MapCodec<SmithingRepairRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            CommonInfo.MAP_CODEC.forGetter(o -> o.commonInfo),
            Ingredient.CODEC.fieldOf("template").forGetter(o -> o.template),
            Ingredient.CODEC.fieldOf("base").forGetter(o -> o.base),
            Ingredient.CODEC.fieldOf("addition").forGetter(o -> o.addition)
    ).apply(i , SmithingRepairRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, SmithingRepairRecipe> STREAM_CODEC = StreamCodec.composite(
            Recipe.CommonInfo.STREAM_CODEC,
            o -> o.commonInfo,
            Ingredient.CONTENTS_STREAM_CODEC,
            o -> o.template,
            Ingredient.CONTENTS_STREAM_CODEC,
            o -> o.base,
            Ingredient.CONTENTS_STREAM_CODEC,
            o -> o.addition,
            SmithingRepairRecipe::new
    );

    public static final RecipeSerializer<SmithingRepairRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    @Override
    public @NonNull RecipeSerializer<? extends SimpleSmithingRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    protected @NonNull PlacementInfo createPlacementInfo() {
        return PlacementInfo.create(List.of(this.template, this.base, this.addition));
    }

    @Override
    public @NonNull Optional<Ingredient> templateIngredient() {
        return Optional.of(this.template);
    }

    @Override
    public @NonNull Ingredient baseIngredient() {
        return this.base;
    }

    @Override
    public @NonNull Optional<Ingredient> additionIngredient() {
        return Optional.of(this.addition);
    }

    @Override
    public @NonNull ItemStack assemble(@NonNull SmithingRecipeInput input) {
        return repairItem(input.base());
    }

    public static ItemStack repairItem(final ItemStack baseItem) {
        int damageValue = baseItem.getDamageValue();
        if (damageValue > 0) {
            ItemStack repairedItem = baseItem.copyWithCount(1);
            repairedItem.set(DataComponents.DAMAGE, 0);
            return repairedItem;
        } else {
            return ItemStack.EMPTY;
        }

    }
}

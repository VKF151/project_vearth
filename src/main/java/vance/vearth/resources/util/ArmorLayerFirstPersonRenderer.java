package vance.vearth.resources.util;

import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.client.resources.palette.PalettedTextureManager;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import vance.vearth.client.renderer.entity.armor.MaterialSuitRenderer;
import vance.vearth.resources.components.ModComponents;
import vance.vearth.world.item.equipment.spaceSuit.SpaceSuit;

import java.util.function.Function;

public class ArmorLayerFirstPersonRenderer {

    private final Function<MaterialSuitRenderer.SuitTextureKey, PalettedTextureManager.Handle> suitTextureLookup;

    public ArmorLayerFirstPersonRenderer(final PalettedTextureManager palettedTextures) {
        this.suitTextureLookup = Util.memoize((key) -> key.getOrPrepareTexture(palettedTextures));
    }

    public PalettedTextureManager.@Nullable Handle getSuitArmTexture(final ItemStack stack) {
        if (stack.has(ModComponents.SUIT)) {
            SpaceSuit suit = stack.get(ModComponents.SUIT);
            boolean hasSuit = suit != null;
            if (hasSuit) {

                return (PalettedTextureManager.Handle) this.suitTextureLookup.apply(new MaterialSuitRenderer.SuitTextureKey(suit, EquipmentClientInfo.LayerType.HUMANOID, false));
            }
        }
        return null;
    }
}

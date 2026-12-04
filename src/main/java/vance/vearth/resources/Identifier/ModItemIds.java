package vance.vearth.resources.Identifier;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import vance.vearth.Project_vearth;

public class ModItemIds {
    public static final ResourceKey<Item> MOD_ICON = create("mod_icon");
    public static final ResourceKey<Item> LCL_BUCKET = create("lcl_bucket");

    private static ResourceKey<Item> create(final String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Project_vearth.MOD_ID, name));
    }
}

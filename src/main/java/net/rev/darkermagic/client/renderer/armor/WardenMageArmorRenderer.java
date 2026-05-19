package net.rev.darkermagic.client.renderer.armor;

import net.minecraft.resources.ResourceLocation;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.item.WardenMageArmorItem;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public final class WardenMageArmorRenderer extends GeoArmorRenderer<WardenMageArmorItem> {
    public WardenMageArmorRenderer() {
        super(new DefaultedItemGeoModel<>(ResourceLocation.fromNamespaceAndPath(DarkerMagic.MOD_ID, "armor/warden_mage_armor")));
    }
}

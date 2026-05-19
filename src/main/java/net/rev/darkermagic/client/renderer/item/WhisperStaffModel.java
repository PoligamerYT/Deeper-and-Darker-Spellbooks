package net.rev.darkermagic.client.renderer.item;

import net.minecraft.resources.ResourceLocation;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.item.weapon.WhisperStaffItem;
import software.bernie.geckolib.model.DefaultedItemGeoModel;

public class WhisperStaffModel extends DefaultedItemGeoModel<WhisperStaffItem> {
    public WhisperStaffModel() {
        super(ResourceLocation.fromNamespaceAndPath(DarkerMagic.MOD_ID, ""));
    }

    public ResourceLocation getModelResource(WhisperStaffItem object) {
        return ResourceLocation.fromNamespaceAndPath(DarkerMagic.MOD_ID, "geo/item/whisper_staff.geo.json");
    }

    public ResourceLocation getTextureResource(WhisperStaffItem object) {
        return ResourceLocation.fromNamespaceAndPath(DarkerMagic.MOD_ID, "textures/item/whisper_staff.png");
    }

    public ResourceLocation getAnimationResource(WhisperStaffItem animatable) {
        return ResourceLocation.fromNamespaceAndPath(DarkerMagic.MOD_ID, "animations/item/whisper_staff.animation.json");
    }
}


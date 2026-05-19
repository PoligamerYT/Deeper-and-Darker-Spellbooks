package net.rev.darkermagic.client.renderer.item;

import net.rev.darkermagic.item.weapon.WhisperStaffItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class WhisperStaffRenderer extends GeoItemRenderer<WhisperStaffItem> {
    public WhisperStaffRenderer() {
        super(new WhisperStaffModel());
    }
}

package net.rev.darkermagic.item;

import io.redspace.ironsspellbooks.item.armor.ImbuableChestplateArmorItem;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.rev.darkermagic.client.renderer.armor.WardenMageArmorExtensions;
import net.rev.darkermagic.registeries.DDISSArmorMaterials;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public final class WardenMageArmorItem extends ImbuableChestplateArmorItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public WardenMageArmorItem(Type type, Properties properties) {
        super(DDISSArmorMaterials.WARDEN_MAGE_ARMOR, type, properties, withManaAndSpellPowerAttribute(125, 0.05));
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        WardenMageArmorExtensions.register(consumer);
    }

    @Override
    public GeoArmorRenderer<?> supplyRenderer() {
        return null;
    }


}

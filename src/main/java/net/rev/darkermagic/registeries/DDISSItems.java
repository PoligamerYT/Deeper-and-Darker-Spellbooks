package net.rev.darkermagic.registeries;

import io.redspace.ironsspellbooks.util.ItemPropertiesHelper;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.item.VolumeOfTheDeep;
import net.rev.darkermagic.item.WardenMageArmorItem;
import net.rev.darkermagic.item.weapon.WhisperStaffItem;

public class DDISSItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DarkerMagic.MOD_ID);

    public static final RegistryObject<Item> WARDEN_STICK = ITEMS.register("warden_stick",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VOLUME_OF_THE_DEEP = ITEMS.register("volume_of_the_deep", VolumeOfTheDeep::new);
    public static final RegistryObject<Item> WARDEN_MAGE_HELMET = ITEMS.register("warden_mage_helmet",
            () -> new WardenMageArmorItem(ArmorItem.Type.HELMET, ItemPropertiesHelper.equipment().fireResistant()));
    public static final RegistryObject<Item> WARDEN_MAGE_CHESTPLATE = ITEMS.register("warden_mage_chestplate",
            () -> new WardenMageArmorItem(ArmorItem.Type.CHESTPLATE, ItemPropertiesHelper.equipment().fireResistant()));
    public static final RegistryObject<Item> WARDEN_MAGE_LEGGINGS = ITEMS.register("warden_mage_leggings",
            () -> new WardenMageArmorItem(ArmorItem.Type.LEGGINGS, ItemPropertiesHelper.equipment().fireResistant()));
    public static final RegistryObject<Item> WARDEN_MAGE_BOOTS = ITEMS.register("warden_mage_boots",
            () -> new WardenMageArmorItem(ArmorItem.Type.BOOTS, ItemPropertiesHelper.equipment().fireResistant()));
    public static final RegistryObject<Item> WHISPER_STAFF = ITEMS.register("whisper_staff", WhisperStaffItem::new);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

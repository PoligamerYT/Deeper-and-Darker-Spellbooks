package net.rev.darkermagic.registeries;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.rev.darkermagic.DarkerMagic;

public class DDISSCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DarkerMagic.MOD_ID);

    public static final RegistryObject<CreativeModeTab> DEEPER_DARKER_SPELLBOOKS = CREATIVE_MODE_TAB.register("deeper_darker_spellbooks", () -> CreativeModeTab.builder().icon(()-> new ItemStack(DDISSItems.VOLUME_OF_THE_DEEP.get()))
            .title(Component.translatable("creativetab.deeper_darker_spellbooks"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(DDISSItems.WARDEN_MAGE_HELMET.get());
                output.accept(DDISSItems.WARDEN_MAGE_CHESTPLATE.get());
                output.accept(DDISSItems.WARDEN_MAGE_LEGGINGS.get());
                output.accept(DDISSItems.WARDEN_MAGE_BOOTS.get());
                output.accept(DDISSItems.VOLUME_OF_THE_DEEP.get());
                output.accept(DDISSItems.WHISPER_STAFF.get());
                output.accept(DDISSItems.WARDEN_STICK.get());
            })
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}

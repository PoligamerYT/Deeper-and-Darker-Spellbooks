package net.rev.darkermagic.client;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.entity.mobs.SummonedSculkCentipede;
import net.rev.darkermagic.entity.mobs.SummonedSculkSnapper;
import net.rev.darkermagic.entity.mobs.SummonedShattered;
import net.rev.darkermagic.entity.mobs.SummonedWarden;
import net.rev.darkermagic.registeries.DDISSEntityRegistery;

@Mod.EventBusSubscriber(modid = DarkerMagic.MOD_ID,bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonSetup {
    @SubscribeEvent
    public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
        event.put(DDISSEntityRegistery.SUMMONED_WARDEN.get(), SummonedWarden.createAttributes().build());
        event.put(DDISSEntityRegistery.SUMMONED_SHATTERED.get(), SummonedShattered.createAttributes());
        event.put(DDISSEntityRegistery.SUMMONED_SCULK_CENTIPEDE.get(), SummonedSculkCentipede.createAttributes());
        event.put(DDISSEntityRegistery.SUMMONED_SCULK_SNAPPER.get(), SummonedSculkSnapper.createAttributes());
    }
}

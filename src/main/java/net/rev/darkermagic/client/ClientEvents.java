package net.rev.darkermagic.client;

import com.kyanite.deeperdarker.client.render.SculkCentipedeRenderer;
import com.kyanite.deeperdarker.client.render.SculkSnapperRenderer;
import com.kyanite.deeperdarker.client.render.ShatteredRenderer;
import com.kyanite.deeperdarker.client.render.ShriekWormRenderer;
import net.minecraft.client.renderer.entity.WardenRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.registeries.DDISSEntityRegistery;

@Mod.EventBusSubscriber(modid = DarkerMagic.MOD_ID,bus = Mod.EventBusSubscriber.Bus.MOD,value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DDISSEntityRegistery.SUMMONED_WARDEN.get(), WardenRenderer::new);
        event.registerEntityRenderer(DDISSEntityRegistery.SUMMONED_SHATTERED.get(), ShatteredRenderer::new);
        event.registerEntityRenderer(DDISSEntityRegistery.SUMMONED_SCULK_CENTIPEDE.get(), SculkCentipedeRenderer::new);
        event.registerEntityRenderer(DDISSEntityRegistery.SUMMONED_SCULK_SNAPPER.get(), SculkSnapperRenderer::new);
    }
}

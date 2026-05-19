package net.rev.darkermagic.registeries;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.entity.mobs.SummonedSculkCentipede;
import net.rev.darkermagic.entity.mobs.SummonedShattered;
import net.rev.darkermagic.entity.mobs.SummonedSculkSnapper;
import net.rev.darkermagic.entity.mobs.SummonedWarden;

public class DDISSEntityRegistery {
    private static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, DarkerMagic.MOD_ID);
    public static void register(IEventBus eventBus) {
        ENTITIES.register(eventBus);
    }

    public static final RegistryObject<EntityType<SummonedWarden>> SUMMONED_WARDEN = ENTITIES.register("summoned_warden", () -> EntityType.Builder.of(SummonedWarden::new, MobCategory.MONSTER).sized(0.9F, 2.9F).build("summoned_warden"));
    public static final RegistryObject<EntityType<SummonedShattered>> SUMMONED_SHATTERED = ENTITIES.register("summoned_shattered", () -> EntityType.Builder.of(SummonedShattered::new, MobCategory.MONSTER).sized(0.8F, 2.125F).build("summoned_shattered"));
    public static final RegistryObject<EntityType<SummonedSculkCentipede>> SUMMONED_SCULK_CENTIPEDE = ENTITIES.register("summoned_sculk_centipede", () -> EntityType.Builder.of(SummonedSculkCentipede::new, MobCategory.MONSTER).sized(1F, 0.2F).build("summoned_sculk_centipede"));
    public static final RegistryObject<EntityType<SummonedSculkSnapper>> SUMMONED_SCULK_SNAPPER = ENTITIES.register("summoned_sculk_snapper", () -> EntityType.Builder.of(SummonedSculkSnapper::new, MobCategory.MONSTER).sized(0.65f, 0.65f).build("summoned_sculk_snapper"));
}


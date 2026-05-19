package net.rev.darkermagic.spells.eldritch;

import com.kyanite.deeperdarker.content.DDSounds;
import com.kyanite.deeperdarker.content.entities.SculkCentipede;
import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.entity.mobs.SummonedSculkCentipede;
import net.rev.darkermagic.registeries.DDISSEntityRegistery;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class SummonSculkCentipedeSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(DarkerMagic.MOD_ID, "summoned_sculk_centipede");

    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(Component.translatable("ui.irons_spellbooks.summon_count", new Object[]{this.getSummonCount(spellLevel, caster)}),
                Component.translatable("ui.irons_spellbooks.hp", Utils.stringTruncation(getCentipedeHealth(spellLevel, caster), 1)),
                Component.translatable("ui.irons_spellbooks.damage",Utils.stringTruncation(getCentipedeDamage(spellLevel, caster), 1)),
                Component.literal("§9Deeper and Darker: Spellbooks"));

    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.RARE)
            .setSchoolResource(SchoolRegistry.ELDRITCH_RESOURCE)
            .setMaxLevel(4)
            .setCooldownSeconds(180)
            .build();


    public SummonSculkCentipedeSpell() {
        this.manaCostPerLevel = 20;
        this.baseSpellPower = 6;
        this.spellPowerPerLevel = 4;
        this.castTime = 40;
        this.baseManaCost = 100;
    }


    @Override
    public CastType getCastType() {return CastType.LONG;}

    @Override
    public DefaultConfig getDefaultConfig() {return defaultConfig;}

    @Override
    public ResourceLocation getSpellResource() {return spellId;}

    @Override
    public Optional<SoundEvent> getCastStartSound() {return Optional.of(DDSounds.SHATTERED_NOTICE.get());}

    @Override
    public int getRecastCount(int spellLevel, @Nullable LivingEntity entity) {return 2;}

    @Override
    public ICastDataSerializable getEmptyCastData() {return new SummonedEntitiesCastData();}

    @Override
    public void onRecastFinished(ServerPlayer serverPlayer, RecastInstance recastInstance, RecastResult recastResult, ICastDataSerializable castDataSerializable) {
        if (SummonManager.recastFinishedHelper(serverPlayer, recastInstance, recastResult, castDataSerializable)) {
            super.onRecastFinished(serverPlayer, recastInstance, recastResult, castDataSerializable);
        }
    }

    public int getSummonCount(int spellLevel, LivingEntity caster) {return spellLevel + 1;}


    @Override
    public void onCast(Level level, int spellLevel, LivingEntity caster, CastSource castSource, MagicData playerMagicData) {
        PlayerRecasts recasts = playerMagicData.getPlayerRecasts();
        if (!recasts.hasRecastForSpell(this)) {
            SummonedEntitiesCastData summonedEntitiesCastData = new SummonedEntitiesCastData();
            int summonTime = 12000;
            int count = this.getSummonCount(spellLevel, caster);

            for(int i = 0; i < count; ++i) {
                Vec3 spawn = Utils.moveToRelativeGroundLevel(level, caster.getEyePosition().add(new Vec3(Utils.getRandomScaled(2.0F), 0.0D, Utils.getRandomScaled(2.0F))), 10);
                SummonedSculkCentipede sculkCentipede = new SummonedSculkCentipede(DDISSEntityRegistery.SUMMONED_SCULK_CENTIPEDE.get(), level);
                sculkCentipede.setPos(spawn.x, spawn.y, spawn.z);
                sculkCentipede.finalizeSpawn((ServerLevel)level, level.getCurrentDifficultyAt(sculkCentipede.getOnPos()), MobSpawnType.MOB_SUMMONED, (SpawnGroupData)null, (CompoundTag)null);
                sculkCentipede.getAttribute(Attributes.MAX_HEALTH).setBaseValue(getCentipedeHealth(spellLevel, caster));
                sculkCentipede.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(getCentipedeDamage(spellLevel, caster));
                sculkCentipede.setHealth(sculkCentipede.getMaxHealth());
                level.addFreshEntity(sculkCentipede);
                SummonManager.initSummon(caster, sculkCentipede, summonTime, summonedEntitiesCastData);
            }

            RecastInstance recastInstance = new RecastInstance(this.getSpellId(), spellLevel, this.getRecastCount(spellLevel, caster), summonTime, castSource, summonedEntitiesCastData);
            recasts.addRecast(recastInstance, playerMagicData);
        }

        super.onCast(level, spellLevel, caster, castSource, playerMagicData);
    }

    public float getCentipedeHealth(int spellLevel, LivingEntity caster) {
        return (12 + spellLevel) * getEntityPowerMultiplier(caster);
    }

    public float getCentipedeDamage(int spellLevel, LivingEntity caster) {
        return (4 + spellLevel) * getEntityPowerMultiplier(caster);
    }

    @Override
    public boolean requiresLearning() {
        return false;
    }

}

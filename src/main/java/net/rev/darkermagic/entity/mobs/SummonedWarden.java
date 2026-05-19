//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.rev.darkermagic.entity.mobs;

import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.capabilities.magic.SummonManager;
import io.redspace.ironsspellbooks.entity.mobs.IMagicSummon;
import io.redspace.ironsspellbooks.entity.mobs.goals.*;

import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SummonedWarden extends Warden implements IMagicSummon {
    public SummonedWarden(EntityType<? extends Warden> type, Level level) {
        super(type, level);
        xpReward = 0;
    }

    private int emergeTicks = 80;

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2f, true));
        this.goalSelector.addGoal(7, new GenericFollowOwnerGoal(this, this::getSummoner,0.9, 15, 5, false, 25));
        this.goalSelector.addGoal(8, new RandomStrollGoal(this, 0.80));
        this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
        this.targetSelector.addGoal(1, new GenericOwnerHurtByTargetGoal(this, this::getSummoner));
        this.targetSelector.addGoal(2, new GenericOwnerHurtTargetGoal(this, this::getSummoner));
        this.targetSelector.addGoal(3, new GenericCopyOwnerTargetGoal(this, this::getSummoner));
        this.targetSelector.addGoal(4, (new GenericHurtByTargetGoal(this, (entity) -> entity == this.getSummoner())).setAlertOthers(new Class[0]));
        this.targetSelector.addGoal(5, new GenericProtectOwnerTargetGoal(this, this::getSummoner));
    }


    public void setSummoner(@Nullable LivingEntity owner) {
        if (owner != null) {
            SummonManager.setOwner(this, owner);
        }
    }

    public void die(DamageSource pDamageSource) {
        this.onDeathHelper();
        super.die(pDamageSource);
    }

    public void onRemovedFromWorld() {
        this.onRemovedHelper(this);
        super.onRemovedFromWorld();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                //Health and Damage overridden by summoning via spell
                .add(Attributes.MAX_HEALTH, 250.0D)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 16.0D);
    }

    public boolean isAlliedTo(Entity entityIn) {
        if (entityIn == this) {
            return true;
        } else if (entityIn != this.getSummoner() && !this.isAlliedHelper(entityIn)) {
            if (this.getSummoner() != null && !entityIn.isAlliedTo(this.getSummoner())) {
                return false;
            } else {
                return this.getTeam() == null && entityIn.getTeam() == null;
            }
        } else {
            return true;
        }
    }

    private static final EntityDataAccessor<Boolean> DATA_EMERGING = SynchedEntityData.defineId(SummonedWarden.class, EntityDataSerializers.BOOLEAN);


    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_EMERGING, false);
    }

    public boolean isEmerging() {
        return this.entityData.get(DATA_EMERGING);
    }


    public void triggerEmergence() {
        this.entityData.set(DATA_EMERGING, true);
        this.setPose(Pose.EMERGING);
        this.setNoAi(true);
        this.level().playSound(null, this.blockPosition(),
                SoundEvents.WARDEN_EMERGE, this.getSoundSource(), 5.0F, 1.0F);
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount) {
        if (!pSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && (isEmerging() || shouldIgnoreDamage(pSource))) {
            return false;
        }
        return super.hurt(pSource, pAmount);
    }

    @Override
    public void tick() {
        if (isEmerging()) {
            if (--emergeTicks <= 0) {
                this.entityData.set(DATA_EMERGING, false);
                this.setNoAi(false);
                this.setPose(Pose.STANDING);
            }
        } else {
            super.tick();
        }
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {return false;}

    public void onUnSummon() {
        if (!this.level().isClientSide) {
            MagicManager.spawnParticles(this.level(), ParticleTypes.POOF, this.getX(), this.getY() + (double)1.5F, this.getZ(), 25, this.level().random.nextGaussian() * 0.007, this.level().random.nextGaussian() * 0.009, this.level().random.nextGaussian() * 0.007, 0.1, false);
            this.discard();
        }

    }

    @Override
    public boolean isPushable() {
        return super.isPushable() && !isEmerging();
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || isEmerging();
    }
}

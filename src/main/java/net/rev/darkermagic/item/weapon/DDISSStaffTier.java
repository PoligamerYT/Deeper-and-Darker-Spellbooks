package net.rev.darkermagic.item.weapon;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.item.weapons.AttributeContainer;
import io.redspace.ironsspellbooks.item.weapons.IronsWeaponTier;
import io.redspace.ironsspellbooks.item.weapons.StaffTier;
import io.redspace.ironsspellbooks.util.ItemPropertiesHelper;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class DDISSStaffTier extends StaffTier implements IronsWeaponTier {
    public static DDISSStaffTier WHISPER_STAFF = new DDISSStaffTier(ItemPropertiesHelper.equipment().stacksTo(1).rarity(Rarity.EPIC), 9, -3,
            new AttributeContainer(AttributeRegistry.MANA_REGEN, .15, AttributeModifier.Operation.MULTIPLY_BASE),
            new AttributeContainer(AttributeRegistry.ELDRITCH_SPELL_POWER, .2, AttributeModifier.Operation.MULTIPLY_BASE),
            new AttributeContainer(AttributeRegistry.SPELL_POWER, .15, AttributeModifier.Operation.MULTIPLY_BASE)
    );


    float damage;
    float speed;
    AttributeContainer[] attributes;



    public DDISSStaffTier(Item.Properties rarity, float damage, float speed, AttributeContainer... attributes) {
        super(damage, speed, attributes);
        this.damage = damage;
        this.speed = speed;
        this.attributes = attributes;
    }

    public float getAttackDamageBonus() {
        return this.damage;
    }

    public float getSpeed() {
        return this.speed;
    }

    public AttributeContainer[] getAdditionalAttributes() {
        return this.attributes;
    }
}
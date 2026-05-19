package net.rev.darkermagic.registeries;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.rev.darkermagic.DarkerMagic;
import net.rev.darkermagic.spells.eldritch.SummonSculkSnapperSpell;
import net.rev.darkermagic.spells.eldritch.SummonWardenSpell;
import net.rev.darkermagic.spells.eldritch.SummonSculkCentipedeSpell;
import net.rev.darkermagic.spells.eldritch.SummonShatteredSpell;

public class DDISSSpellRegistries {

    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, DarkerMagic.MOD_ID);
    public static void register(IEventBus eventBus) {
        SPELLS.register(eventBus);
    }
    public static RegistryObject<AbstractSpell> registerSpell(AbstractSpell spell) {return SPELLS.register(spell.getSpellName(), () -> spell);}

    public static final RegistryObject<AbstractSpell> SUMMON_WARDEN = registerSpell(new SummonWardenSpell());
    public static final RegistryObject<AbstractSpell> SUMMON_SHATTERED = registerSpell(new SummonShatteredSpell());
    public static final RegistryObject<AbstractSpell> SUMMON_SCULK_CENTIPEDE = registerSpell(new SummonSculkCentipedeSpell());
    public static final RegistryObject<AbstractSpell> SUMMON_SHRIEK_WORM = registerSpell(new SummonSculkSnapperSpell());
}

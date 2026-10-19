package net.nolando.valiant.spells;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nolando.valiant.Valiant;
import net.nolando.valiant.spells.ender.ShadowsAriseSpell;

import java.util.function.Supplier;

public class ModSpells {
    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, Valiant.MOD_ID);

    public static Supplier<AbstractSpell> registerSpell(AbstractSpell spell) {
        return SPELLS.register(spell.getSpellName(), () -> spell);
    }

    public static final Supplier<AbstractSpell> SHADOWSARISE = registerSpell(new ShadowsAriseSpell());

    public static void register(IEventBus eventBus) {
        SPELLS.register(eventBus);
    }
}

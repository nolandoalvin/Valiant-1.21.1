package net.nolando.valiant.spells.ender;

import io.redspace.ironsspellbooks.api.config.DefaultConfig;
import io.redspace.ironsspellbooks.api.events.SpellSummonEvent;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.*;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.RecastInstance;
import io.redspace.ironsspellbooks.capabilities.magic.RecastResult;
import io.redspace.ironsspellbooks.capabilities.magic.SummonManager;
import io.redspace.ironsspellbooks.capabilities.magic.SummonedEntitiesCastData;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.nolando.valiant.Valiant;
import net.nolando.valiant.entity.mobs.shadowmage.ShadowMageEntity;
import net.nolando.valiant.entity.mobs.shadowwarrior.ShadowWarriorEntity;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Optional;

@AutoSpellConfig
public class ShadowsAriseSpell extends AbstractSpell {
    private final ResourceLocation spellId = ResourceLocation.fromNamespaceAndPath(Valiant.MOD_ID, "shadowsarise");

    @Override
    public List<MutableComponent> getUniqueInfo(int spellLevel, LivingEntity caster) {
        return List.of(
                Component.translatable("ui.irons_spellbooks.summon_count", getSummonCount(spellLevel, caster)),
                Component.translatable("ui.irons_spellbooks.hp", Utils.stringTruncation(getShadowHealth(spellLevel, caster), 1)),
                Component.translatable("ui.irons_spellbooks.damage", Utils.stringTruncation(getShadowDamage(spellLevel, caster), 1))
        );
    }

    public ShadowsAriseSpell() {
        this.manaCostPerLevel = 50;
        this.baseSpellPower = 2;
        this.spellPowerPerLevel = 1;
        this.castTime = 30;
        this.baseManaCost = 550;

    }

    @Override
    public CastType getCastType() {
        return CastType.LONG;
    }

    private final DefaultConfig defaultConfig = new DefaultConfig()
            .setMinRarity(SpellRarity.LEGENDARY)
            .setSchoolResource(SchoolRegistry.ENDER_RESOURCE)
            .setMaxLevel(3)
            .setCooldownSeconds(360)
            .build();

    @Override
    public DefaultConfig getDefaultConfig() {
        return defaultConfig;
    }

    @Override
    public ResourceLocation getSpellResource() {
        return spellId;
    }

    @Override
    public Optional<SoundEvent> getCastStartSound() {
        return Optional.of(SoundRegistry.RAISE_DEAD_START.get());
    }

    public int getSummonCount(int spellLevel, LivingEntity caster) {
        return spellLevel + 4;
    }

    @Override
    public Optional<SoundEvent> getCastFinishSound() {
        return Optional.empty();
    }

    @Override
    public int getRecastCount(int spellLevel, @Nullable LivingEntity entity) {
        return 2;
    }

    @Override
    public void onRecastFinished(ServerPlayer serverPlayer, RecastInstance recastInstance, RecastResult recastResult, ICastDataSerializable castDataSerializable) {
        if (SummonManager.recastFinishedHelper(serverPlayer, recastInstance, recastResult, castDataSerializable)) {
            super.onRecastFinished(serverPlayer, recastInstance, recastResult, castDataSerializable);
        }
    }

    @Override
    public ICastDataSerializable getEmptyCastData() {
        return new SummonedEntitiesCastData();
    }

    @Override
    public void onCast(Level world, int spellLevel, LivingEntity entity, CastSource castSource, MagicData playerMagicData) {
        var recasts = playerMagicData.getPlayerRecasts();
        if (!recasts.hasRecastForSpell(this)) {
            SummonedEntitiesCastData summonedEntitiesCastData = new SummonedEntitiesCastData();
            int summonTime = 20 * 60 * 10;
            int count = getSummonCount(spellLevel, entity);
            int mageCount = Math.min(2, count);
            float radius = 1.5f + .185f * count;
            for (int i = 0; i < count; i++) {
                boolean isMage = i < mageCount;

                Mob undead = isMage
                        ? new ShadowMageEntity(world, entity)
                        : new ShadowWarriorEntity(world, entity);

                undead.finalizeSpawn((ServerLevel) world, world.getCurrentDifficultyAt(undead.getOnPos()), MobSpawnType.MOB_SUMMONED, null);

                var yrot = 6.281f / count * i + entity.getYRot() * Mth.DEG_TO_RAD;
                Vec3 spawn = Utils.moveToRelativeGroundLevel(world, entity.getEyePosition().add(new Vec3(radius * Mth.cos(yrot), 0, radius * Mth.sin(yrot))), 10);
                undead.setPos(spawn.x, spawn.y, spawn.z);
                undead.setYRot(entity.getYRot());
                undead.setOldPosAndRot();

    //            undead.getAttributes().getInstance(Attributes.ATTACK_DAMAGE).setBaseValue(getShadowDamage(spellLevel, entity));
    //            undead.getAttributes().getInstance(Attributes.MAX_HEALTH).setBaseValue(getShadowHealth(spellLevel, entity));
    //            undead.setHealth(undead.getMaxHealth());

                if (isMage) { // shadow mage
                    undead.getAttributes().getInstance(AttributeRegistry.SPELL_POWER).setBaseValue(getShadowSpellPower(spellLevel, entity));
                } else {

                }
                undead.getAttributes().getInstance(Attributes.ATTACK_DAMAGE).setBaseValue(getShadowDamage(spellLevel, entity));
                undead.getAttributes().getInstance(Attributes.MAX_HEALTH).setBaseValue(getShadowHealth(spellLevel, entity));
                undead.setHealth(undead.getMaxHealth());

                var creature = NeoForge.EVENT_BUS.post(new SpellSummonEvent<>(entity, undead, this.spellId, spellLevel)).getCreature();
                world.addFreshEntity(creature);
                SummonManager.initSummon(entity, creature, summonTime, summonedEntitiesCastData);
            }

            RecastInstance recastInstance = new RecastInstance(this.getSpellId(), spellLevel, getRecastCount(spellLevel, entity), summonTime, castSource, summonedEntitiesCastData);
            recasts.addRecast(recastInstance, playerMagicData);
            world.playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.WITHER_SPAWN, entity.getSoundSource(), 2.0f, .9f + Utils.random.nextFloat() * .2f);
        } else {
//todo: sound?
        }
        super.onCast(world, spellLevel, entity, castSource, playerMagicData);
    }

    private float getShadowHealth(int spellLevel, LivingEntity caster) {
        return (18 + spellLevel * 2) * getEntityPowerMultiplier(caster);
    }

    private float getShadowDamage(int spellLevel, LivingEntity caster) {
        return getSpellPower(spellLevel, caster);
    }

    private float getShadowSpellPower(int spellLevel, LivingEntity caster) {
        return (float) (0.5 + spellLevel * 0.25) * getEntityPowerMultiplier(caster);
    }
}

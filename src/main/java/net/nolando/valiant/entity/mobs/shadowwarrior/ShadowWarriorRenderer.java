package net.nolando.valiant.entity.mobs.shadowwarrior;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.nolando.valiant.Valiant;

public class ShadowWarriorRenderer extends HumanoidMobRenderer<ShadowWarriorEntity, HumanoidModel<ShadowWarriorEntity>> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.parse(Valiant.MOD_ID + ":textures/entity/shadowwarrior.png");

    public ShadowWarriorRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.5F);

    }

    @Override
    public ResourceLocation getTextureLocation(ShadowWarriorEntity entity) {
        return TEXTURE;
    }
}

package com.fwfoxs.mixin;

import com.fwfoxs.FwFoxsClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

    @Inject(
            method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void fwfoxs$renderAsSword(LivingEntity entity, float yaw, float tickDelta,
                                      MatrixStack matrices, VertexConsumerProvider vertexConsumers,
                                      int light, CallbackInfo ci) {
        if (!(entity instanceof PlayerEntity player) || !FwFoxsClient.isSworded(player)) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        ItemStack sword = new ItemStack(Items.DIAMOND_SWORD);
        BakedModel model = mc.getItemRenderer().getModels().getModel(sword);

        matrices.push();
        matrices.translate(0.0, player.getHeight() / 2.0, 0.0);
        matrices.scale(1.5f, 1.5f, 1.5f);

        mc.getItemRenderer().renderItem(
                sword,
                ModelTransformationMode.FIXED,
                false,
                matrices,
                vertexConsumers,
                light,
                OverlayTexture.DEFAULT_UV,
                model
        );

        matrices.pop();
        ci.cancel();
    }
}

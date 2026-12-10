package com.playerfire.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.playerfire.PlayerFire;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer;
import net.minecraft.client.resources.model.AtlasManager;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FlameFeatureRenderer.class)
public class FlameFeatureRendererMixin {
	@Inject(method = "renderFlame", at = @At("HEAD"))
	private void playerfire$begin(PoseStack.Pose pose, MultiBufferSource bufferSource, EntityRenderState renderState,
			Quaternionf rotation, AtlasManager atlasManager, CallbackInfo ci) {
		PlayerFire.RENDERING_PLAYER_FLAME.set(renderState instanceof AvatarRenderState);
	}

	@Inject(method = "renderFlame", at = @At("RETURN"))
	private void playerfire$end(PoseStack.Pose pose, MultiBufferSource bufferSource, EntityRenderState renderState,
			Quaternionf rotation, AtlasManager atlasManager, CallbackInfo ci) {
		PlayerFire.RENDERING_PLAYER_FLAME.set(Boolean.FALSE);
	}
}

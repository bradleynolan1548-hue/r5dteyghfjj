package com.playerfire.mixin;

import com.playerfire.PlayerFire;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.AtlasManager;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AtlasManager.class)
public abstract class AtlasManagerMixin {
	@Inject(
		method = "get(Lnet/minecraft/client/resources/model/Material;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
		at = @At("HEAD"),
		cancellable = true
	)
	private void playerfire$swapFireSprite(Material material, CallbackInfoReturnable<TextureAtlasSprite> cir) {
		Identifier replacement = PlayerFire.replacementFor(material.texture());
		if (replacement != null) {
			cir.setReturnValue(((AtlasManager) (Object) this).get(new Material(material.atlasLocation(), replacement)));
		}
	}
}

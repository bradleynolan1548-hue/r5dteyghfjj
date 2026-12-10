package com.playerfire.mixin;

import com.playerfire.PlayerFire;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Backup hook: covers the case where the flame code asks the atlas for the sprite directly by id. */
@Mixin(TextureAtlas.class)
public abstract class TextureAtlasMixin {
	@Inject(
		method = "getSprite(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;",
		at = @At("HEAD"),
		cancellable = true,
		require = 0
	)
	private void playerfire$swapFireSprite(Identifier id, CallbackInfoReturnable<TextureAtlasSprite> cir) {
		Identifier replacement = PlayerFire.replacementFor(id);
		if (replacement != null) {
			cir.setReturnValue(((TextureAtlas) (Object) this).getSprite(replacement));
		}
	}
}

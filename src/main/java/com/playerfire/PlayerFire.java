package com.playerfire;

import net.minecraft.resources.Identifier;

/**
 * Shared state for the mixins. While a PLAYER's flame is being rendered the flag is set, and any
 * lookup of the vanilla fire sprites during that time is redirected to this mod's own copies
 * (which no resource pack touches).
 */
public final class PlayerFire {
	private PlayerFire() {}

	public static final ThreadLocal<Boolean> RENDERING_PLAYER_FLAME = ThreadLocal.withInitial(() -> Boolean.FALSE);

	private static final Identifier VANILLA_FIRE_0 = Identifier.fromNamespaceAndPath("minecraft", "block/fire_0");
	private static final Identifier VANILLA_FIRE_1 = Identifier.fromNamespaceAndPath("minecraft", "block/fire_1");
	private static final Identifier OWN_FIRE_0 = Identifier.fromNamespaceAndPath("playerfire", "block/player_fire_0");
	private static final Identifier OWN_FIRE_1 = Identifier.fromNamespaceAndPath("playerfire", "block/player_fire_1");

	/** Returns this mod's replacement sprite id for a vanilla fire sprite id, or null if not a fire sprite. */
	public static Identifier replacementFor(Identifier original) {
		if (!RENDERING_PLAYER_FLAME.get()) {
			return null;
		}
		if (VANILLA_FIRE_0.equals(original)) {
			return OWN_FIRE_0;
		}
		if (VANILLA_FIRE_1.equals(original)) {
			return OWN_FIRE_1;
		}
		return null;
	}
}

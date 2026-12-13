package com.hannessc.cleanerhit.client.mixin;

import com.hannessc.cleanerhit.client.CleanerHitConfig;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Vanilla senkt das Item in der Hand nach einem Schlag ab, solange der Angriffs-Cooldown
 * noch nicht voll ist (Höhe = Stärke^3). Wir melden dort immer "voll geladen" (1.0),
 * dadurch bleibt das Item oben. Die Schwing-Animation bleibt unverändert,
 * Schlagen sieht also aus wie Abbauen. Item-Wechsel-Animationen bleiben ebenfalls erhalten.
 */
@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {
	@ModifyExpressionValue(
		method = "tick",
		at = @At(value = "INVOKE", target = "getAttackStrengthScale(F)F")
	)
	private float cleanerhit$noDip(float original) {
		return CleanerHitConfig.enabled ? 1.0F : original;
	}
}

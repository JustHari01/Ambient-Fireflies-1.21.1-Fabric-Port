// Modified by JustHari01 on 2026-12-31 for Minecraft 1.21.1. See NOTICE.
package com.mod.compat.dynamiclights;

import com.mod.registry.EntityRegister;
import dev.lambdaurora.lambdynlights.api.DynamicLightHandler;
import dev.lambdaurora.lambdynlights.api.DynamicLightHandlers;
import dev.lambdaurora.lambdynlights.api.DynamicLightsInitializer;

public class DynamicLights implements DynamicLightsInitializer {
	public void onInitializeDynamicLights(dev.lambdaurora.lambdynlights.api.item.ItemLightSourceManager manager) {
		DynamicLightHandlers.registerDynamicLightHandler(EntityRegister.FIREFLY, DynamicLightHandler.makeHandler((firefly) ->
				switch (firefly.getLuminance()) {
					default -> 0;
					case 1 -> 4;
					case 2 -> 6;
					case 3 -> 8;
				}, firefly -> false));
	}
}

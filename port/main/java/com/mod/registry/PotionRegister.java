// Modified by JustHari01 on 2026-12-31 for Minecraft 1.21.1. See NOTICE.
package com.mod.registry;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import static com.mod.AmbientFireflies.MODID;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.registry.entry.RegistryEntry;

public class PotionRegister {
    public static RegistryEntry<Potion> GLOW_POTION, LONG_GLOW_POTION;
    private static RegistryEntry<Potion> register(String id, int duration) {
        return Registry.registerReference(Registries.POTION, Identifier.of(MODID,id),
            new Potion(new StatusEffectInstance(StatusEffects.GLOWING, duration)));
    }
    public static void registerPotions() {
        GLOW_POTION = register("glow_potion", 2400);
        LONG_GLOW_POTION = register("long_glow_potion", 4800);
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, ItemRegister.GLOW_POWDER, GLOW_POTION);
            builder.registerPotionRecipe(GLOW_POTION, Items.REDSTONE, LONG_GLOW_POTION);
        });
    }
}

package com.classicbabymobs;

import com.classicbabymobs.screen.ClassicConfigScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Client entry point (NeoForge): loads the config, registers the "open menu" key (unbound by
 * default), and puts the options screen behind the Config button in NeoForge's mod list.
 */
@Mod(value = ClassicBabies.MOD_ID, dist = Dist.CLIENT)
public class ClassicBabyMobs {
    public static final KeyMapping.Category KEY_CATEGORY =
            new KeyMapping.Category(Identifier.fromNamespaceAndPath(ClassicBabies.MOD_ID, "main"));

    private static final KeyMapping OPEN_MENU_KEY = new KeyMapping(
            "key.classic_baby_mobs.open_menu",
            InputConstants.UNKNOWN.getValue(),
            KEY_CATEGORY
    );

    public ClassicBabyMobs(IEventBus modBus, ModContainer container) {
        ClassicConfig.load();
        modBus.addListener(ClassicBabyMobs::registerKeys);
        NeoForge.EVENT_BUS.addListener(ClassicBabyMobs::onClientTick);
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parent) -> new ClassicConfigScreen(parent));
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        event.registerCategory(KEY_CATEGORY);
        event.register(OPEN_MENU_KEY);
    }

    private static void onClientTick(ClientTickEvent.Post event) {
        Minecraft client = Minecraft.getInstance();
        while (OPEN_MENU_KEY.consumeClick()) {
            if (client.gui.screen() == null) {
                client.gui.setScreen(new ClassicConfigScreen(null));
            }
        }
    }
}

package com.classicbabymobs;

import com.classicbabymobs.screen.ClassicConfigScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Client entry point (Forge): loads the config, registers the "open menu" key (unbound by default),
 * and puts the options screen behind the Config button in Forge's mod list.
 *
 * <p>mods.toml marks the mod {@code clientSideOnly}, so a dedicated server never loads this class.
 */
@Mod(ClassicBabies.MOD_ID)
public final class ClassicBabyMobs {
    // Forge has no category registration event; categories missing from vanilla's sort list are
    // placed after the vanilla ones in the Controls screen.
    public static final KeyMapping.Category KEY_CATEGORY =
            new KeyMapping.Category(Identifier.fromNamespaceAndPath(ClassicBabies.MOD_ID, "main"));

    private static final KeyMapping OPEN_MENU_KEY = new KeyMapping(
            "key.classic_baby_mobs.open_menu",
            InputConstants.UNKNOWN.getValue(),
            KEY_CATEGORY
    );

    public ClassicBabyMobs(FMLJavaModLoadingContext context) {
        ClassicConfig.load();
        RegisterKeyMappingsEvent.BUS.addListener(ClassicBabyMobs::registerKeys);
        TickEvent.ClientTickEvent.Post.BUS.addListener(ClassicBabyMobs::onClientTick);
        context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new ClassicConfigScreen(parent)));
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU_KEY);
    }

    private static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        Minecraft client = Minecraft.getInstance();
        while (OPEN_MENU_KEY.consumeClick()) {
            if (client.gui.screen() == null) {
                client.gui.setScreen(new ClassicConfigScreen(null));
            }
        }
    }
}

package net.kyrptonaught.diggusmaximus.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.kyrptonaught.diggusmaximus.ModConstants;
import net.kyrptonaught.diggusmaximus.config.ConfigHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class DiggusMaximusClient {
    public static final KeyMapping.Category KEY_CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(ModConstants.MOD_ID, "keys"));

    public static final KeyMapping EXCAVATE = new KeyMapping(ModConstants.KEY_EXCAVATE, InputConstants.KEY_GRAVE, KEY_CATEGORY);
    public static final KeyMapping CYCLE = new KeyMapping(ModConstants.KEY_CYCLE_SHAPE, InputConstants.UNKNOWN.getValue(), KEY_CATEGORY);

    public static void onClientTick(Minecraft mc) {
        var cycled = false;
        while (CYCLE.consumeClick()) {
            cycled = true;
        }

        var config = ConfigHelper.getConfig();
        if (cycled) {
            var shape = config.client.selectedShape;
            if (mc.player != null && mc.player.isShiftKeyDown()) {
                shape = shape.prev();
            } else {
                shape = shape.next();
            }
            config.client.selectedShape = shape;
            ConfigHelper.save();
        }

        if (mc.player != null && (cycled || EXCAVATE.isDown())) {
            var shape = config.client.selectedShape;
            mc.player.sendOverlayMessage(Component.translatable(shape.getName()));
        }
    }
}

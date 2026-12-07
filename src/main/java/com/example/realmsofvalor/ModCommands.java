package com.example.realmsofvalor;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("valor").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "Realms of Valor: brave the dungeons, claim the rare weapons, master the magic, storm the castles!"), false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}

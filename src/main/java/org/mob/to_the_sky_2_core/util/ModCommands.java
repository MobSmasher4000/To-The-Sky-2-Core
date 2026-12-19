package org.mob.to_the_sky_2_core.util;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import org.mob.to_the_sky_2_core.block.custom.multiblock.MultiblockPatterns;

public class ModCommands {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("tts2core")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("reload")
                        .executes(context -> {

                            MultiblockPatterns.init();

                            context.getSource().sendSuccess(() -> 
                                Component.literal("Successfully reloaded all Multiblock JSONs!"), true);
                            
                            return 1;
                        })
                )
        );
    }
}
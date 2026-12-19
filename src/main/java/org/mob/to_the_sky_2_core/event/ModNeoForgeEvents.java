package org.mob.to_the_sky_2_core.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.util.ModCommands;

@EventBusSubscriber(modid = ToTheSky2Core.MOD_ID)
public class ModNeoForgeEvents {

    @SubscribeEvent
    public static void onCommandsRegister(RegisterCommandsEvent event) {
        ModCommands.register(event.getDispatcher());
    }
}
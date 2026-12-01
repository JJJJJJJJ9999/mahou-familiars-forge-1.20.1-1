package com.mtfamiliars.client;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;

public final class ClientSetup {
    private ClientSetup() {}

    public static void init(IEventBus modBus) {
        modBus.addListener(ClientSetup::registerKeys);
        ClientEvents.register(MinecraftForge.EVENT_BUS);
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(Keybinds.OPEN_INVENTORY);
        event.register(Keybinds.SIGNAL_ATTACK);
        event.register(Keybinds.EXIT_EXPERIENCE);
        event.register(Keybinds.DESCEND);
    }
}

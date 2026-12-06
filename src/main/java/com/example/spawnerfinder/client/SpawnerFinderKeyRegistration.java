package com.example.spawnerfinder.client;

import com.example.spawnerfinder.SpawnerFinder;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = SpawnerFinder.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class SpawnerFinderKeyRegistration {
    private SpawnerFinderKeyRegistration() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(SpawnerFinderClient.TOGGLE);
    }
}

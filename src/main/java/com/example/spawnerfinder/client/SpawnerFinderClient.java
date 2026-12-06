package com.example.spawnerfinder.client;

import com.example.spawnerfinder.SpawnerFinder;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.event.TickEvent;
import org.lwjgl.glfw.GLFW;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = SpawnerFinder.MODID, value = Dist.CLIENT)
public final class SpawnerFinderClient {
    static final KeyMapping TOGGLE = new KeyMapping(
            "key.spawnerfinder.toggle", InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_O, "key.categories.misc");
    private static final Set<BlockPos> FOUND = ConcurrentHashMap.newKeySet();
    private static boolean enabled = true;
    private static int tickCounter = 0;

    private SpawnerFinderClient() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE);
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (TOGGLE.consumeClick()) {
            enabled = !enabled;
            mc.gui.setOverlayMessage(Component.literal("Spawner Finder: " + (enabled ? "ON" : "OFF")), false);
        }
        if (!enabled || mc.level == null || mc.player == null) {
            FOUND.clear();
            return;
        }
        if (++tickCounter < 40) return;
        tickCounter = 0;

        int rangeChunks = 8; // scan within 8 chunks of the player
        ChunkPos center = mc.player.chunkPosition();
        Set<BlockPos> current = ConcurrentHashMap.newKeySet();

        for (int cx = center.x - rangeChunks; cx <= center.x + rangeChunks; cx++) {
            for (int cz = center.z - rangeChunks; cz <= center.z + rangeChunks; cz++) {
                LevelChunk chunk = mc.level.getChunkSource().getChunkNow(cx, cz);
                if (chunk == null) continue; // never request or force-load a chunk
                LevelChunkSection[] sections = chunk.getSections();
                int minSectionY = mc.level.getMinSection();
                for (int si = 0; si < sections.length; si++) {
                    LevelChunkSection section = sections[si];
                    if (section == null || section.hasOnlyAir()) continue;
                    int baseY = (minSectionY + si) << 4;
                    for (int y = 0; y < 16; y++) {
                        for (int x = 0; x < 16; x++) {
                            for (int z = 0; z < 16; z++) {
                                if (section.getBlockState(x, y, z).is(Blocks.SPAWNER)) {
                                    current.add(new BlockPos((cx << 4) + x, baseY + y, (cz << 4) + z));
                                }
                            }
                        }
                    }
                }
            }
        }
        FOUND.clear();
        FOUND.addAll(current);
    }

    public static Set<BlockPos> foundSpawners() { return FOUND; }
    public static boolean isEnabled() { return enabled; }
}

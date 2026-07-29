package awa.Aether_254.enderman_warning.client;

import awa.Aether_254.enderman_warning.EndermanWarningConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.EnderMan;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class EndermanWarningClient {
    private static boolean warning;
    private static int soundCooldown;

    private EndermanWarningClient() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(EndermanWarningClient::tick);
        NeoForge.EVENT_BUS.addListener(EndermanWarningClient::render);
    }

    private static void tick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        EndermanWarningConfig.Data config = EndermanWarningConfig.get();
        if (soundCooldown > 0)
            soundCooldown--;
        warning = false;
        if (!config.enabled || minecraft.player == null || minecraft.level == null)
            return;
        double maxDistance = config.radius * config.radius;
        for (Entity entity : minecraft.level.entitiesForRendering()) {
            if (entity instanceof EnderMan enderman && enderman.hasBeenStaredAt()
                && enderman.distanceToSqr(minecraft.player) <= maxDistance) {
                warning = true;
                break;
            }
        }
        if (warning && config.sound && soundCooldown == 0) {
            minecraft.level.playLocalSound(minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ(),
                SoundEvents.ENDERMAN_STARE, SoundSource.HOSTILE, 0.7F, 1.0F, false);
            soundCooldown = config.soundCooldownTicks;
        }
    }

    private static void render(RenderGuiEvent.Post event) {
        if (!warning || !EndermanWarningConfig.get().purpleWarning)
            return;
        int width = event.getGuiGraphics().guiWidth();
        int height = event.getGuiGraphics().guiHeight();
        int color = 0x704B0082;
        int border = 18;
        event.getGuiGraphics().fill(0, 0, width, border, color);
        event.getGuiGraphics().fill(0, height - border, width, height, color);
        event.getGuiGraphics().fill(0, border, border, height - border, color);
        event.getGuiGraphics().fill(width - border, border, width, height - border, color);
    }
}

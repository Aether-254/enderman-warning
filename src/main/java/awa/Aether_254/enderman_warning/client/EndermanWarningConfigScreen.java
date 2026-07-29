package awa.Aether_254.enderman_warning.client;

import awa.Aether_254.enderman_warning.EndermanWarningConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class EndermanWarningConfigScreen {
    private EndermanWarningConfigScreen() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> create(parent));
    }

    private static Screen create(Screen parent) {
        EndermanWarningConfig.Data config = EndermanWarningConfig.get();
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent)
            .setTitle(Component.literal("Enderman Warning"));
        ConfigCategory category = builder.getOrCreateCategory(Component.literal("Warning"));
        ConfigEntryBuilder entries = builder.entryBuilder();
        category.addEntry(entries.startBooleanToggle(Component.literal("Enabled"), config.enabled)
            .setDefaultValue(true).setSaveConsumer(value -> config.enabled = value).build());
        category.addEntry(entries.startIntField(Component.literal("Detection radius"), config.radius)
            .setDefaultValue(32).setMin(4).setMax(128).setSaveConsumer(value -> config.radius = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Purple screen border"), config.purpleWarning)
            .setDefaultValue(true).setSaveConsumer(value -> config.purpleWarning = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Warning sound"), config.sound)
            .setDefaultValue(true).setSaveConsumer(value -> config.sound = value).build());
        category.addEntry(entries.startIntField(Component.literal("Sound cooldown ticks"),
                config.soundCooldownTicks).setDefaultValue(100).setMin(10).setMax(1200)
            .setSaveConsumer(value -> config.soundCooldownTicks = value).build());
        builder.setSavingRunnable(EndermanWarningConfig::save);
        return builder.build();
    }
}

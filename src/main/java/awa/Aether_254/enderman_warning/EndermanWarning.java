package awa.Aether_254.enderman_warning;

import awa.Aether_254.enderman_warning.client.EndermanWarningClient;
import awa.Aether_254.enderman_warning.client.EndermanWarningConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(EndermanWarning.MOD_ID)
public final class EndermanWarning {
    public static final String MOD_ID = "enderman_warning";

    public EndermanWarning(ModContainer container) {
        EndermanWarningConfig.load();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            EndermanWarningConfigScreen.register(container);
            EndermanWarningClient.register();
        }
    }
}

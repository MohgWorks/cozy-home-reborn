package net.luckystudio.cozyhome.fabric;

import net.fabricmc.loader.api.FabricLoader;
import net.luckystudio.cozyhome.platform.CozyPlatform;

public class FabricCozyPlatform implements CozyPlatform {
    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}

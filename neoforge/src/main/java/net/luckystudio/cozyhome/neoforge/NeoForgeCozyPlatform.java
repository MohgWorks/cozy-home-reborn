package net.luckystudio.cozyhome.neoforge;

import net.luckystudio.cozyhome.platform.CozyPlatform;
import net.neoforged.fml.ModList;

public class NeoForgeCozyPlatform implements CozyPlatform {
    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }
}

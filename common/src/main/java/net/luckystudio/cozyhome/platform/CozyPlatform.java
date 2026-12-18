package net.luckystudio.cozyhome.platform;

import java.util.ServiceLoader;

/** Loader-specific bits, found with ServiceLoader. */
public interface CozyPlatform {
    CozyPlatform INSTANCE = ServiceLoader.load(CozyPlatform.class, CozyPlatform.class.getClassLoader())
            .findFirst().orElseThrow(() -> new IllegalStateException("No CozyPlatform service found"));

    boolean isModLoaded(String modId);
}

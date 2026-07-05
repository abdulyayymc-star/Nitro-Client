package com.nightclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import com.nightclient.config.PerformanceConfig;
import com.nightclient.config.CosmeticsConfig;
import com.nightclient.util.ConfigManager;

@Environment(EnvType.CLIENT)
public class NightClientClient implements ClientModInitializer {
    public static final String MOD_ID = "nightclient";
    public static final String MOD_NAME = "NightClient";

    @Override
    public void onInitializeClient() {
        ConfigManager.loadConfigs();
        PerformanceConfig.init();
        CosmeticsConfig.init();
    }
}

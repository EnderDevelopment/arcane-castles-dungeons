package com.example.realmsofvalor;

import net.fabricmc.api.ModInitializer;

public class RealmsOfValorMod implements ModInitializer {
    public static final String MOD_ID = "realmsofvalor";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}

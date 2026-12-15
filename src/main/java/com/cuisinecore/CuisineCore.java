package com.cuisinecore;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(CuisineCore.MOD_ID)
public class CuisineCore {

    public static final String MOD_ID = "cuisinecore";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CuisineCore() {
    }

    public static IEventBus modEventBus() {
        return FMLJavaModLoadingContext.get().getModEventBus();
    }

    @SafeVarargs
    public static <T> void register(DeferredRegister<T>... deferredRegisters) {
        IEventBus modEventBus = modEventBus();
        for (DeferredRegister<T> deferredRegister : deferredRegisters) {
            deferredRegister.register(modEventBus);
        }
    }
}

package net.farkas.slimebounce;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(SlimeBounce.MOD_ID)
public class SlimeBounce {
    public static final String MOD_ID = "slimebounce";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SlimeBounce(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }
}

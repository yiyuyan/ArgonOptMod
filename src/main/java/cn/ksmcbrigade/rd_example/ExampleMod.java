package cn.ksmcbrigade.rd_example;

import net.fabricmc.api.ModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ExampleMod implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger(ExampleMod.class.getSimpleName());

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Minecraft Fabric rd-132211!");
	}
}

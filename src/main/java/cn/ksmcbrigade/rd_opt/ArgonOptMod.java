package cn.ksmcbrigade.rd_opt;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.api.ModInitializer;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;

public class ArgonOptMod implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger(ArgonOptMod.class.getSimpleName());

	public static File configFile = new File("config/ao-config.json");

	public static int renderRadius = 16;
	public static int pickReach = 4;

	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	@Override
	public void onInitialize() {
		LOGGER.info("Hello Minecraft Fabric rd-132211!");
		try {
			if(!configFile.exists()){
				save();
				return;
			}
			JsonObject object = JsonParser.parseString(FileUtils.readFileToString(configFile)).getAsJsonObject();
			if(object.has("render-radius")) renderRadius = object.get("render-radius").getAsInt();
			if(object.has("pick-reach")) pickReach = object.get("pick-reach").getAsInt();

			save();
		} catch (Throwable e) {
			LOGGER.error("Failed to load configs.",e);
		}
	}

	public static void save() throws IOException {
		JsonObject object = new JsonObject();
		object.addProperty("render-radius",renderRadius);
		object.addProperty("pick-reach",pickReach);
		FileUtils.writeStringToFile(configFile,GSON.toJson(object));
	}
}

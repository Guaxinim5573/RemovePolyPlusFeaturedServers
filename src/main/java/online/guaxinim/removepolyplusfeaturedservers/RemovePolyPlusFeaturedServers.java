package online.guaxinim.removepolyplusfeaturedservers;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class RemovePolyPlusFeaturedServers implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger("RemovePolyPlusFeaturedServers");

	@Override
	public void init() {
		LOGGER.info("[RemovePolyPlusFeaturedServers] Hello!");
	}
}

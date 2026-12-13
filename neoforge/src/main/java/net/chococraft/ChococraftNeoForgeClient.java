package net.chococraft;

import net.chococraft.common.config.BreedingConfig;
import net.chococraft.common.config.BreedingConfigReloadManager;
import net.chococraft.neoforge.client.NeoForgeClientHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;

@Mod(value = Chococraft.MOD_ID, dist = Dist.CLIENT)
public class ChococraftNeoForgeClient {
	public ChococraftNeoForgeClient(IEventBus eventBus, ModContainer container) {
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		NeoForgeClientHandler.ENTITY_RENDERS.register(eventBus);
		NeoForgeClientHandler.MENU_SCREENS.register(eventBus);
	}

	private void setup(final FMLCommonSetupEvent event) {
		BreedingConfig.initializeConfig();
	}

	private void onAddReloadListeners(AddServerReloadListenersEvent event) {
		event.addListener(BreedingConfigReloadManager.ID, BreedingConfigReloadManager.INSTANCE);
	}
}

package net.chococraft.registry;

import net.chococraft.Chococraft;
import net.chococraft.common.inventory.SaddleBagMenu;
import net.chococraft.platform.Services;
import net.chococraft.registration.RegistrationProvider;
import net.chococraft.registration.RegistryObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;

public class ModMenus {
	public static final RegistrationProvider<MenuType<?>> MENU_TYPES = RegistrationProvider.get(BuiltInRegistries.MENU, Chococraft.MOD_ID);

	public static final RegistryObject<MenuType<SaddleBagMenu>> CHOCOBO = MENU_TYPES.register(
			"chocobo_screen",
			Services.PLATFORM::createMenuType);


	public static void load() {
		// Load class
	}
}

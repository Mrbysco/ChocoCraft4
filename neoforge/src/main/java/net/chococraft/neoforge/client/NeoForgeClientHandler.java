package net.chococraft.neoforge.client;

import net.chococraft.registration.RegistryObject;
import net.chococraft.Chococraft;
import net.chococraft.ChococraftClient;
import net.chococraft.client.gui.ChocoboInventoryScreen;
import net.chococraft.client.models.armor.ChocoDisguiseModel;
import net.chococraft.client.models.entities.AdultChocoboModel;
import net.chococraft.client.models.entities.ChicoboModel;
import net.chococraft.client.renderer.entities.ChocoboRenderer;
import net.chococraft.common.entity.AbstractChocobo;
import net.chococraft.registry.ModEntities;
import net.chococraft.registry.ModMenus;
import net.chococraft.registry.ModRegistry;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(Dist.CLIENT)
public class NeoForgeClientHandler {
	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERS = DependentDeferredRegister.createEntityRenderers(Chococraft.MOD_ID);
	public static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Chococraft.MOD_ID);

	public static DeferredHolder<?, ?> CHOCOBO_SCREEN = registerScreen(ModMenus.CHOCOBO, ChocoboInventoryScreen::new);
	public static DeferredHolder<?, ?> CHOCOBO_RENDER = registerRenderer(ModEntities.CHOCOBO, ChocoboRenderer::new);

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ChococraftClient.CHOCOBO, AdultChocoboModel::createBodyLayer);
		event.registerLayerDefinition(ChococraftClient.CHICOBO, ChicoboModel::createBodyLayer);
		event.registerLayerDefinition(ChococraftClient.CHOCO_DISGUISE, ChocoDisguiseModel::createBodyLayer);
	}

	@SubscribeEvent
	public static void registerClientExtension(RegisterClientExtensionsEvent event) {
		event.registerItem(
				new ChocoArmorExtension(),
				ModRegistry.CHOCO_DISGUISE_HELMET.get(),
				ModRegistry.CHOCO_DISGUISE_CHESTPLATE.get(),
				ModRegistry.CHOCO_DISGUISE_LEGGINGS.get(),
				ModRegistry.CHOCO_DISGUISE_BOOTS.get()
		);
	}

	private static <M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>> DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<M, S>> registerScreen(
			RegistryObject<MenuType<M>> holder, MenuScreens.ScreenConstructor<M, S> constructor) {
		return MENU_SCREENS.register(holder.getId().getPath(), () -> constructor);
	}

	private static <E extends Entity> DeferredHolder<?, ?> registerRenderer(
			RegistryObject<EntityType<? extends AbstractChocobo>> registryObject,
			EntityRendererProvider<E> provider) {
		return ENTITY_RENDERS.register(registryObject.getId().getPath(), () -> provider);
	}
}

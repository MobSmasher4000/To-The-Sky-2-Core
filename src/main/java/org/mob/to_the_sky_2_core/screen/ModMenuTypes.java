package org.mob.to_the_sky_2_core.screen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mob.to_the_sky_2_core.ToTheSky2Core;
import org.mob.to_the_sky_2_core.screen.menu.CoreCrafterControllerMenu;
import org.mob.to_the_sky_2_core.screen.menu.NexusFactoryControllerMenu;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, ToTheSky2Core.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<CoreCrafterControllerMenu>> CORE_CRAFTER_MENU =
            registerMenuType("core_crafter_menu", CoreCrafterControllerMenu::new);

    public static final DeferredHolder<MenuType<?>, MenuType<NexusFactoryControllerMenu>> NEXUS_FACTORY_MENU =
            registerMenuType("nexus_factory_menu", NexusFactoryControllerMenu::new);


    private static <T extends AbstractContainerMenu>DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(String name,
                                                                                                              IContainerFactory<T> factory) {
        return MENUS.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}

package net.nolando.valiant.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nolando.valiant.Valiant;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Valiant.MOD_ID);

    public static final Supplier<CreativeModeTab> VALIANT_ITEMS_TAB = CREATIVE_MODE_TAB.register("valiant_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CLOWN_SPAWN_EGG.get()))
                    .title(Component.translatable("creativetab.valiant.items"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItems.CLOWN_SPAWN_EGG);
                        output.accept(ModItems.ARCANEZOMBIE_SPAWN_EGG);
                        output.accept(ModItems.COMMONMAGE_SPAWN_EGG);

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}

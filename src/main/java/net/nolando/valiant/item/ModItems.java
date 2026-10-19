package net.nolando.valiant.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nolando.valiant.Valiant;
import net.nolando.valiant.entity.ModEntities;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Valiant.MOD_ID);

    /*
    public static final DeferredItem<Item> TESTITEMNAME = ITEMS.register("testitemname",
            () -> new Item(new Item.Properties()));
    */


    public static final DeferredItem<Item> CLOWN_SPAWN_EGG = ITEMS.register("clown_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.CLOWN, 0x959B9B, 0x9C3436,
                    new Item.Properties()));

    public static final DeferredItem<Item> ARCANEZOMBIE_SPAWN_EGG = ITEMS.register("arcanezombie_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.ARCANEZOMBIE, 0xFF00AFAF, 0xFF39D6E0,
                    new Item.Properties()));

    public static final DeferredItem<Item> COMMONMAGE_SPAWN_EGG = ITEMS.register("commonmage_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.COMMONMAGE, 0xFF00AFAF, 0xFF39D6E0,
                    new Item.Properties()));




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

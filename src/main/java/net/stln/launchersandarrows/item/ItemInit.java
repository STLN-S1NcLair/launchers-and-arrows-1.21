package net.stln.launchersandarrows.item;

import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.DispenserBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.stln.launchersandarrows.LaunchersAndArrows;
import net.stln.launchersandarrows.item.bow.*;
import net.stln.launchersandarrows.item.launcher.*;
import net.stln.launchersandarrows.item.util.AttributeEffectsDictionary;
import net.stln.launchersandarrows.item.util.AttributeModifierDictionary;
import net.stln.launchersandarrows.item.util.ModifierDictionary;
import net.stln.launchersandarrows.util.AttributeEnum;
import net.stln.launchersandarrows.util.ModifierEnum;

public class ItemInit {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LaunchersAndArrows.MOD_ID);

    // Weapons
    public static final DeferredItem<Item> LONG_BOW = ITEMS.registerItem("long_bow",
            LongBowItem::new, new Item.Properties().durability(1024));

    public static final DeferredItem<Item> RAPID_BOW = ITEMS.registerItem("rapid_bow",
            RapidBowItem::new, new Item.Properties().durability(2048));

    public static final DeferredItem<Item> MODULAR_BOW = ITEMS.registerItem("modular_bow",
            ModularBowItem::new, new Item.Properties().durability(16384));

    public static final DeferredItem<Item> MULTISHOT_BOW = ITEMS.registerItem("multishot_bow",
            MultiShotBowItem::new, new Item.Properties().durability(2048));

    public static final DeferredItem<Item> MECHANICAL_BOW = ITEMS.registerItem("mechanical_bow",
            MechanicalBowItem::new, new Item.Properties().durability(4096));

    public static final DeferredItem<Item> RAINSHOT_BOW = ITEMS.registerItem("rainshot_bow",
            RainShotBowItem::new, new Item.Properties().durability(16384));

    public static final DeferredItem<Item> BOLT_THROWER = ITEMS.registerItem("bolt_thrower",
            BoltThrowerItem::new, new Item.Properties().durability(3072));

    public static final DeferredItem<Item> QUICK_BOLT_THROWER = ITEMS.registerItem("quick_bolt_thrower",
            QuickBoltThrowerItem::new, new Item.Properties().durability(16384));

    public static final DeferredItem<Item> CROSSLAUNCHER = ITEMS.registerItem("crosslauncher",
            CrossLauncherItem::new, new Item.Properties().durability(1024));

    public static final DeferredItem<Item> HOOK_LAUNCHER = ITEMS.registerItem("hook_launcher",
            HookLauncherItem::new, new Item.Properties().durability(1024));

    public static final DeferredItem<Item> SLINGSHOT = ITEMS.registerItem("slingshot",
            SlingShotItem::new, new Item.Properties().durability(1024));

    // Arrows
    public static final DeferredItem<Item> FLAME_ARROW = ITEMS.registerItem("flame_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> FREEZING_ARROW = ITEMS.registerItem("freezing_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> LIGHTNING_ARROW = ITEMS.registerItem("lightning_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> CORROSIVE_ARROW = ITEMS.registerItem("corrosive_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> FLOOD_ARROW = ITEMS.registerItem("flood_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> REVERBERATING_ARROW = ITEMS.registerItem("reverberating_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> WAVE_ARROW = ITEMS.registerItem("wave_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> PIERCING_ARROW = ITEMS.registerItem("piercing_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> HOMING_ARROW = ITEMS.registerItem("homing_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> GLITCH_ARROW = ITEMS.registerItem("glitch_arrow",
            GlitchArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> TAILWIND_ARROW = ITEMS.registerItem("tailwind_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> LINEAR_ARROW = ITEMS.registerItem("linear_arrow",
            ArrowItem::new, new Item.Properties());

    public static final DeferredItem<Item> BURST_ARROW = ITEMS.registerItem("burst_arrow",
            ArrowItem::new, new Item.Properties());

    // Boxed Bolts
    public static final DeferredItem<Item> BOXED_BOLTS = ITEMS.registerItem("boxed_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_FLAME_BOLTS = ITEMS.registerItem("boxed_flame_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_FREEZING_BOLTS = ITEMS.registerItem("boxed_freezing_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_LIGHTNING_BOLTS = ITEMS.registerItem("boxed_lightning_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_CORROSIVE_BOLTS = ITEMS.registerItem("boxed_corrosive_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_FLOOD_BOLTS = ITEMS.registerItem("boxed_flood_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_REVERBERATING_BOLTS = ITEMS.registerItem("boxed_reverberating_bolts",
            BoltItem::new, new Item.Properties());

    public static final DeferredItem<Item> BOXED_EXPLOSIVE_BOLTS = ITEMS.registerItem("boxed_explosive_bolts",
            BoltItem::new, new Item.Properties());

    // Grappling Hook
    public static final DeferredItem<Item> GRAPPLING_HOOK = ITEMS.registerItem("grappling_hook",
            ArrowItem::new, new Item.Properties());

    // Strings
    // ├ Attribute Modifiers
    public static final DeferredItem<Item> IGNITION_STRING = ITEMS.registerItem("ignition_string",
            BowModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> FROSTBITE_STRING = ITEMS.registerItem("frostbite_string",
            BowModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> CHARGING_STRING = ITEMS.registerItem("charging_string",
            BowModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> DETERIORATION_STRING = ITEMS.registerItem("deterioration_string",
            BowModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> PERMEATION_STRING = ITEMS.registerItem("permeation_string",
            BowModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> VIBRATING_STRING = ITEMS.registerItem("vibrating_string",
            BowModifierItem::new, new Item.Properties());

    // └ Modifiers
    public static final DeferredItem<Item> RANGE_STRING = ITEMS.registerItem("range_string",
            BowModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> STURDY_STRING = ITEMS.registerItem("sturdy_string",
            BowModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> LIGHTWEIGHT_STRING = ITEMS.registerItem("lightweight_string",
            BowModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> SLIMY_STRING = ITEMS.registerItem("slimy_string",
            BowModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> PRECISION_STRING = ITEMS.registerItem("precision_string",
            BowModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> OVERLOADED_STRING = ITEMS.registerItem("overloaded_string",
            BowModifierItem::new, new Item.Properties());

    // Pulleys
    // ├ Attribute Modifiers
    public static final DeferredItem<Item> IGNITION_PULLEY = ITEMS.registerItem("ignition_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> COOLING_PULLEY = ITEMS.registerItem("cooling_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> POWER_GENERATION_PULLEY = ITEMS.registerItem("power_generation_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> CORROSION_RESISTANT_PULLEY = ITEMS.registerItem("corrosion_resistant_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> HYDROPHILIC_PULLEY = ITEMS.registerItem("hydrophilic_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    public static final DeferredItem<Item> CONDUCTION_PULLEY = ITEMS.registerItem("conduction_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    // └ Modifiers
    public static final DeferredItem<Item> COMPOUND_PULLEY = ITEMS.registerItem("compound_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> REINFORCED_PULLEY = ITEMS.registerItem("reinforced_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> LUBRICATION_PULLEY = ITEMS.registerItem("lubrication_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());
    public static final DeferredItem<Item> POWERED_PULLEY = ITEMS.registerItem("powered_pulley",
            BoltThrowerModifierItem::new, new Item.Properties());

    // Self Erosion Plate
    public static final DeferredItem<Item> SELF_EROSION_PLATE = ITEMS.registerItem("self_erosion_plate",
            SelfErosionPlateItem::new, new Item.Properties());

    // Materials
    public static final DeferredItem<Item> VOLATILE_FUEL = ITEMS.registerItem("volatile_fuel",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOLANT = ITEMS.registerItem("coolant",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> REDSTONE_CAPACITOR = ITEMS.registerItem("redstone_capacitor",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ACID = ITEMS.registerItem("acid",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> VISCOUS_WATER = ITEMS.registerItem("viscous_water",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ECHO_COIL = ITEMS.registerItem("echo_coil",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> METAL_ARROWHEAD = ITEMS.registerItem("metal_arrowhead",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> CUSTOMMADE_TICKET = ITEMS.registerItem("custommade_ticket",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> MODIFICATION_STRIPPER = ITEMS.registerItem("modification_stripper",
            ModificationStripperItem::new, new Item.Properties());

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

    public static void registerArrowDispenserBehaviors() {
        DispenserBlock.registerProjectileBehavior(FLAME_ARROW.get());
        DispenserBlock.registerProjectileBehavior(FREEZING_ARROW.get());
        DispenserBlock.registerProjectileBehavior(LIGHTNING_ARROW.get());
        DispenserBlock.registerProjectileBehavior(CORROSIVE_ARROW.get());
        DispenserBlock.registerProjectileBehavior(FLOOD_ARROW.get());
        DispenserBlock.registerProjectileBehavior(REVERBERATING_ARROW.get());
        DispenserBlock.registerProjectileBehavior(WAVE_ARROW.get());
        DispenserBlock.registerProjectileBehavior(PIERCING_ARROW.get());
        DispenserBlock.registerProjectileBehavior(HOMING_ARROW.get());
        DispenserBlock.registerProjectileBehavior(GLITCH_ARROW.get());
        DispenserBlock.registerProjectileBehavior(TAILWIND_ARROW.get());
        DispenserBlock.registerProjectileBehavior(LINEAR_ARROW.get());
        DispenserBlock.registerProjectileBehavior(BURST_ARROW.get());
    }

    public static void registerAttributeEffects() {
        // Arrows
        AttributeEffectsDictionary.registerToDict(FLAME_ARROW.get(), AttributeEnum.FLAME.get(), 15);
        AttributeEffectsDictionary.registerToDict(FREEZING_ARROW.get(), AttributeEnum.FROST.get(), 15);
        AttributeEffectsDictionary.registerToDict(LIGHTNING_ARROW.get(), AttributeEnum.LIGHTNING.get(), 15);
        AttributeEffectsDictionary.registerToDict(CORROSIVE_ARROW.get(), AttributeEnum.ACID.get(), 15);
        AttributeEffectsDictionary.registerToDict(FLOOD_ARROW.get(), AttributeEnum.FLOOD.get(), 15);
        AttributeEffectsDictionary.registerToDict(REVERBERATING_ARROW.get(), AttributeEnum.ECHO.get(), 15);
        AttributeEffectsDictionary.registerToDict(PIERCING_ARROW.get(), AttributeEnum.INJURY.get(), 5);

        // Bolts
        AttributeEffectsDictionary.registerToDict(BOXED_FLAME_BOLTS.get(), AttributeEnum.FLAME.get(), 3);
        AttributeEffectsDictionary.registerToDict(BOXED_FREEZING_BOLTS.get(), AttributeEnum.FROST.get(), 3);
        AttributeEffectsDictionary.registerToDict(BOXED_LIGHTNING_BOLTS.get(), AttributeEnum.LIGHTNING.get(), 3);
        AttributeEffectsDictionary.registerToDict(BOXED_CORROSIVE_BOLTS.get(), AttributeEnum.ACID.get(), 3);
        AttributeEffectsDictionary.registerToDict(BOXED_FLOOD_BOLTS.get(), AttributeEnum.FLOOD.get(), 3);
        AttributeEffectsDictionary.registerToDict(BOXED_REVERBERATING_BOLTS.get(), AttributeEnum.ECHO.get(), 3);

        // Vanilla Items
        AttributeEffectsDictionary.registerToDict(Items.MAGMA_CREAM, AttributeEnum.FLAME.get(), 5);
        AttributeEffectsDictionary.registerToDict(Items.SNOWBALL, AttributeEnum.FROST.get(), 5);
        AttributeEffectsDictionary.registerToDict(Items.LIGHTNING_ROD, AttributeEnum.LIGHTNING.get(), 5);
        AttributeEffectsDictionary.registerToDict(Items.SLIME_BALL, AttributeEnum.ACID.get(), 3);
        AttributeEffectsDictionary.registerToDict(Items.ECHO_SHARD, AttributeEnum.ECHO.get(), 175);
        AttributeEffectsDictionary.registerToDict(Items.HEART_OF_THE_SEA, AttributeEnum.FLOOD.get(), 175);
        AttributeEffectsDictionary.registerToDict(Items.HEAVY_CORE, AttributeEnum.INJURY.get(), 10);
        AttributeEffectsDictionary.registerToDict(Items.POINTED_DRIPSTONE, AttributeEnum.INJURY.get(), 3);

        // Strings
        // ├ Attribute Modifiers
        AttributeModifierDictionary.registerToDict(IGNITION_STRING.get(), AttributeEnum.FLAME.get(), 3);
        AttributeModifierDictionary.registerToDict(IGNITION_STRING.get(), AttributeEnum.FLAME_RATIO.get(), 75);
        AttributeModifierDictionary.registerToDict(FROSTBITE_STRING.get(), AttributeEnum.FROST.get(), 3);
        AttributeModifierDictionary.registerToDict(FROSTBITE_STRING.get(), AttributeEnum.FROST_RATIO.get(), 75);
        AttributeModifierDictionary.registerToDict(CHARGING_STRING.get(), AttributeEnum.LIGHTNING.get(), 3);
        AttributeModifierDictionary.registerToDict(CHARGING_STRING.get(), AttributeEnum.LIGHTNING_RATIO.get(), 75);
        AttributeModifierDictionary.registerToDict(DETERIORATION_STRING.get(), AttributeEnum.ACID.get(), 3);
        AttributeModifierDictionary.registerToDict(DETERIORATION_STRING.get(), AttributeEnum.ACID_RATIO.get(), 75);
        AttributeModifierDictionary.registerToDict(PERMEATION_STRING.get(), AttributeEnum.FLOOD.get(), 3);
        AttributeModifierDictionary.registerToDict(PERMEATION_STRING.get(), AttributeEnum.FLOOD_RATIO.get(), 75);
        AttributeModifierDictionary.registerToDict(VIBRATING_STRING.get(), AttributeEnum.ECHO.get(), 3);
        AttributeModifierDictionary.registerToDict(VIBRATING_STRING.get(), AttributeEnum.ECHO_RATIO.get(), 75);

        // └ Modifiers
        ModifierDictionary.registerToDict(RANGE_STRING.get(), ModifierEnum.RANGE.get(), 25);
        ModifierDictionary.registerToDict(STURDY_STRING.get(), ModifierEnum.STURDY.get(), 25);
        ModifierDictionary.registerToDict(LIGHTWEIGHT_STRING.get(), ModifierEnum.LIGHTWEIGHT.get(), 15);
        ModifierDictionary.registerToDict(SLIMY_STRING.get(), ModifierEnum.RICOCHET.get(), 10);
        ModifierDictionary.registerToDict(PRECISION_STRING.get(), ModifierEnum.PRECISION.get(), 50);
        ModifierDictionary.registerToDict(OVERLOADED_STRING.get(), ModifierEnum.RANGE.get(), 40);
        ModifierDictionary.registerToDict(OVERLOADED_STRING.get(), ModifierEnum.LIGHTWEIGHT.get(), 10);
        ModifierDictionary.registerToDict(OVERLOADED_STRING.get(), ModifierEnum.PRECISION.get(), -100);

        // Pulleys
        // ├ Attribute Modifiers
        AttributeModifierDictionary.registerToDict(IGNITION_PULLEY.get(), AttributeEnum.FLAME_RATIO.get(), 80);
        AttributeModifierDictionary.registerToDict(COOLING_PULLEY.get(), AttributeEnum.FROST_RATIO.get(), 80);
        AttributeModifierDictionary.registerToDict(POWER_GENERATION_PULLEY.get(), AttributeEnum.LIGHTNING_RATIO.get(), 80);
        AttributeModifierDictionary.registerToDict(CORROSION_RESISTANT_PULLEY.get(), AttributeEnum.ACID_RATIO.get(), 80);
        AttributeModifierDictionary.registerToDict(HYDROPHILIC_PULLEY.get(), AttributeEnum.FLOOD_RATIO.get(), 80);
        AttributeModifierDictionary.registerToDict(CONDUCTION_PULLEY.get(), AttributeEnum.ECHO_RATIO.get(), 80);

        // └ Modifiers
        ModifierDictionary.registerToDict(COMPOUND_PULLEY.get(), ModifierEnum.RANGE.get(), 15);
        ModifierDictionary.registerToDict(REINFORCED_PULLEY.get(), ModifierEnum.STURDY.get(), 30);
        ModifierDictionary.registerToDict(LUBRICATION_PULLEY.get(), ModifierEnum.LIGHTWEIGHT.get(), 25);
        ModifierDictionary.registerToDict(POWERED_PULLEY.get(), ModifierEnum.CAPACITY.get(), 50);
        ModifierDictionary.registerToDict(POWERED_PULLEY.get(), ModifierEnum.LIGHTWEIGHT.get(), -15);
    }
}

package dev.mechy.mechaniclutter;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import dev.mechy.mechaniclutter.event.ModCommands;
import dev.mechy.mechaniclutter.event.WorldCreationEventHandlers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.*;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

@Mod(MechaniClutter.MODID)
public class MechaniClutter {
    public static final String MODID = "mechaniclutter";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
        DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);

    public static final Supplier<AttachmentType<HashMap<String, Boolean>>> ENABLED_CLUTTERS =
        ATTACHMENT_TYPES.register(
            "enabled_clutters", () -> AttachmentType
                .builder(() -> new HashMap<String, Boolean>())
                .serialize(
                    Codec.unboundedMap(Codec.STRING, Codec.BOOL)
                        .xmap(HashMap::new, Function.identity())
                        .fieldOf("enabled_clutters")
                        .codec()
                    )
                .build()
        );

    public MechaniClutter(IEventBus modEventBus, ModContainer modContainer) {
        // Add the AttachmentType for clutters
        ATTACHMENT_TYPES.register(modEventBus);

        // Register event listeners
        NeoForge.EVENT_BUS.register(WorldCreationEventHandlers.class);
        NeoForge.EVENT_BUS.register(ModCommands.class);

        // Create and register the default addon
        ClutterManager.Addon defaultAddon = new ClutterManager.Addon(
                "mechaniclutter",
                "Mechaniclutter",
                List.of(
                    new ClutterManager.Clutter("benches", "Restful Benches", "Rest at benches or in bed to regain your health!"),
                    new ClutterManager.Clutter("gnomes", "Gnomish", "Gnomes invade your world with their over-the-counter hallucinogenics and crazy trades!"),
                    new ClutterManager.Clutter("bubbles", "Saponification", "Blow bubbles and have fun!"),
                    new ClutterManager.Clutter("marshmallows", "Stargazer", "Gaze into the night sky"),
                    new ClutterManager.Clutter("music", "Ostinato", "Compact disks into cassettes and bring your own music into the game!"),
                    new ClutterManager.Clutter("giants", "They Might be Giants", "Giant overhaul (idk bro I haven't been told what the idea for this is)")
                ),
            new ClutterManager.Gradient(0xabff8c, 0x8cabff)
        );

        ClutterManager.Addon winterAddon = new ClutterManager.Addon(
            "winter",
            "Mechaniclutter - Winter",
            List.of(
                new ClutterManager.Clutter("santa", "Santa", "Ho ho ho! Santa Claus enters your world!"),
                new ClutterManager.Clutter("elves", "Elves", "Santa's little helpers join the fun!"),
                new ClutterManager.Clutter("presents", "Presents", "Fun gifts in your world"),
                new ClutterManager.Clutter("stockings", "Stockings", "Stockings full of gifts from Santa!")
            ),
            new ClutterManager.Gradient(0xe9e9ea, 0xa9a9ff)
        );

        ClutterManager.registerAddon(defaultAddon);
        ClutterManager.registerAddon(winterAddon);
    }
}

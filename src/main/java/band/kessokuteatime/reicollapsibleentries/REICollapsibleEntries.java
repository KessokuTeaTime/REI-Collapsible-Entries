package band.kessokuteatime.reicollapsibleentries;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import me.shedaniel.rei.RoughlyEnoughItemsCoreClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import band.kessokuteatime.reicollapsibleentries.client.listener.ClientCommandRegistryListener;
import band.kessokuteatime.reicollapsibleentries.config.REICollapsibleEntriesConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class REICollapsibleEntries implements ClientModInitializer {
	public static final String NAME = "REI Collapsible Entries", ID = "reicollapsibleentries";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);
	public static final ConfigHolder<REICollapsibleEntriesConfig> CONFIG;

	static {
		AutoConfig.register(REICollapsibleEntriesConfig.class, GsonConfigSerializer::new);
		CONFIG = AutoConfig.getConfigHolder(REICollapsibleEntriesConfig.class);
	}

	@Override
	public void onInitializeClient() {
		ClientCommandRegistrationCallback.EVENT.register(new ClientCommandRegistryListener());

		CONFIG.registerSaveListener((configHolder, config) -> {
			RoughlyEnoughItemsCoreClient.reloadPlugins(null, null);
			return InteractionResult.PASS;
		});
	}

	public static MutableComponent paintIdentifier(@NotNull Identifier identifier) {
		return Component.translatable("tagged.#").withStyle(ChatFormatting.GRAY)
				.append(Component.literal(identifier.getNamespace()).withStyle(ChatFormatting.AQUA))
				.append(Component.literal(":").withStyle(ChatFormatting.GRAY))
				.append(Component.literal(identifier.getPath()).withStyle(ChatFormatting.YELLOW));
	}
}

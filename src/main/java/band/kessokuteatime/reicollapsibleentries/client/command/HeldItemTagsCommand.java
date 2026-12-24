package band.kessokuteatime.reicollapsibleentries.client.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import band.kessokuteatime.reicollapsibleentries.REICollapsibleEntries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class HeldItemTagsCommand implements Command<FabricClientCommandSource> {
	@Override
	@SuppressWarnings("all")
	public int run(CommandContext<FabricClientCommandSource> context) {
		ItemStack stack = context.getSource().getPlayer().getMainHandItem();

		if (stack.is(Items.AIR)) return 0;
		long size = stack.getItem().builtInRegistryHolder().tags().count();

		context.getSource().sendFeedback(Component.translatable(
				size == 0 ? "tagged.none" : size == 1 ? "tagged.only" : "tagged.more",
				stack.getHoverName()
		));

		if (size > 0) {
			context.getSource().sendFeedback(streamTags(stack));
		}

		return SINGLE_SUCCESS;
	}

	private Component streamTags(ItemStack stack) {
		return stack.getItem().builtInRegistryHolder().tags()
				.map(tag -> REICollapsibleEntries.paintIdentifier(tag.location())
						.withStyle(style -> style
								.withHoverEvent(new HoverEvent.ShowText(
										Component.translatable("command.reicollapsibleentries.tags.click")
								))
								.withClickEvent(new ClickEvent.RunCommand(
										"/" + REICollapsibleEntries.ID + " toggle " + tag.location()
								)))
				)
				.reduce((a, b) -> a.append("\n").append(b))
				.orElse(Component.empty());
	}

	public static int toggle(CommandContext<FabricClientCommandSource> context) {
		Identifier tag = Identifier.tryParse(StringArgumentType.getString(context, "tag"));
		if (tag == null) return 0;

		String value = tag.toString();
		boolean removed = REICollapsibleEntries.CONFIG.get().customTags.remove(value);
		if (!removed) REICollapsibleEntries.CONFIG.get().customTags.add(value);
		REICollapsibleEntries.CONFIG.save();
		context.getSource().sendFeedback(Component.translatable(
				removed ? "command.reicollapsibleentries.tags.remove" : "command.reicollapsibleentries.tags.add"
		).append(" ").append(REICollapsibleEntries.paintIdentifier(tag)));
		return SINGLE_SUCCESS;
	}
}

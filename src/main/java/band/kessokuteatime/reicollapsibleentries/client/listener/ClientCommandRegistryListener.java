package band.kessokuteatime.reicollapsibleentries.client.listener;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import band.kessokuteatime.reicollapsibleentries.REICollapsibleEntries;
import band.kessokuteatime.reicollapsibleentries.client.command.HeldItemTagsCommand;
import net.minecraft.commands.CommandBuildContext;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class ClientCommandRegistryListener implements ClientCommandRegistrationCallback {
    @Override
    public void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
        dispatcher.register(literal(REICollapsibleEntries.ID)
                .then(literal("tags").executes(new HeldItemTagsCommand()))
                .then(literal("toggle")
                        .then(net.fabricmc.fabric.api.client.command.v2.ClientCommands
                                .argument("tag", StringArgumentType.string())
                                .executes(HeldItemTagsCommand::toggle))));
    }
}

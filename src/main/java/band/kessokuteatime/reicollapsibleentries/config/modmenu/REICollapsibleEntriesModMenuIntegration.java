package band.kessokuteatime.reicollapsibleentries.config.modmenu;

import band.kessokuteatime.reicollapsibleentries.REICollapsibleEntries;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;

public final class REICollapsibleEntriesModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Component.literal(REICollapsibleEntries.NAME))
                    .setSavingRunnable(REICollapsibleEntries.CONFIG::save);

            builder.getOrCreateCategory(Component.translatable("text.autoconfig.reicollapsibleentries.title"))
                    .addEntry(builder.entryBuilder()
                            .startStrList(
                                    Component.translatable("text.autoconfig.reicollapsibleentries.option.customTags"),
                                    REICollapsibleEntries.CONFIG.get().customTags
                            )
                            .setTooltip(Component.translatable("text.autoconfig.reicollapsibleentries.option.customTags.@Tooltip"))
                            .setSaveConsumer(tags -> REICollapsibleEntries.CONFIG.get().customTags = new ArrayList<>(tags))
                            .build());
            return builder.build();
        };
    }
}

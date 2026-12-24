package band.kessokuteatime.reicollapsibleentries.core;

import me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry;
import me.shedaniel.rei.api.common.entry.EntryStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.function.Predicate;

public class ModPredicateBuilder {
    private final Identifier identifier;
    private final Component name;
    private final Predicate<EntryStack<?>> predicate;

    ModPredicateBuilder(Identifier identifier, Component name, Predicate<EntryStack<?>> predicate) {
        this.identifier = identifier;
        this.name = name;
        this.predicate = predicate;
    }

    public ModPredicateBuilder name(Component name) {
        return new ModPredicateBuilder(identifier, name, predicate);
    }

    public ModPredicateBuilder predicate(Predicate<EntryStack<?>> predicate) {
        return new ModPredicateBuilder(identifier, name, predicate);
    }

    public ModPredicateBuilder negate() {
        return predicate(this.predicate.negate());
    }

    public boolean test(EntryStack<?> entryStack) {
        return predicate.test(entryStack);
    }

    public void register(CollapsibleEntryRegistry registry) {
        registry.group(
                identifier,
                name,
                predicate
        );
    }
}

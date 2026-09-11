package eu.pb4.glideaway.datagen;

import eu.pb4.glideaway.entity.GliderEntity;
import eu.pb4.glideaway.item.GlideItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.DistancePredicate;
import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.advancements.triggers.DistanceTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static eu.pb4.glideaway.ModInit.id;


class AdvancementsProvider extends FabricAdvancementProvider {

    protected AdvancementsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> exporter) {
        var item = registryLookup.lookupOrThrow(Registries.ITEM);
        //noinspection removal
        var root = Advancement.Builder.advancement()
                .display(
                        GlideItems.HANG_GLIDER,
                        Component.translatable("advancements.glideaway.into_the_skies.title"),
                        Component.translatable("advancements.glideaway.into_the_skies.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .parent(Identifier.withDefaultNamespace("adventure/root"))
                .addCriterion("any_item", GliderEntity.FLY_WITH_GLIDER.createCriterion(new DistanceTrigger.TriggerInstance(Optional.empty(), Optional.empty(), Optional.of(DistancePredicate.absolute(MinMaxBounds.Doubles.atLeast(5))))))
                .save(exporter, id("into_the_skies"));

    }
}

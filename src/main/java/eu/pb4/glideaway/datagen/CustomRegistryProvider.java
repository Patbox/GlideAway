package eu.pb4.glideaway.datagen;

import eu.pb4.glideaway.ModInit;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;


class CustomRegistryProvider extends FabricDynamicRegistryProvider {

    protected CustomRegistryProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        registries.lookupOrThrow(Registries.VILLAGER_TRADE).listElements()
                .filter(x -> x.key().identifier().getNamespace().equals(ModInit.ID))
                .forEach(entries::add);
    }

    @Override
    public String getName() {
        return "Villager Trades";
    }
}

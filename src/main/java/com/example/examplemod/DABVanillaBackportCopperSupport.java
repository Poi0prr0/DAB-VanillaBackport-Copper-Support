package com.example.examplemod;

import com.redlimerl.detailab.api.DetailArmorBarAPI;
import com.redlimerl.detailab.api.render.ArmorBarRenderManager;
import com.redlimerl.detailab.api.render.TextureOffset;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(DABVanillaBackportCopperSupport.MODID)
public class DABVanillaBackportCopperSupport {
    public static final String MODID = "dabvanillabackportcoppersupport";

    public DABVanillaBackportCopperSupport(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::onClientSetup);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ResourceLocation texturaBase = ResourceLocation.fromNamespaceAndPath("detailab", "textures/armor_bar.png");

            Item casco = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace("copper_helmet"));
            Item pechera = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace("copper_chestplate"));
            Item pantalones = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace("copper_leggings"));
            Item botas = BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace("copper_boots"));

            if (casco instanceof ArmorItem aCasco
                    && pechera instanceof ArmorItem aPechera
                    && pantalones instanceof ArmorItem aPantalones
                    && botas instanceof ArmorItem aBotas) {
                DetailArmorBarAPI.customArmorBarBuilder()
                    .armor(aCasco, aPechera, aPantalones, aBotas)
                    .render(stack -> new ArmorBarRenderManager(
                        texturaBase, 128, 128,
                        new TextureOffset(9, 74),   // Ícono lleno de cobre
                        new TextureOffset(0, 74),   // Medio ícono de cobre
                        new TextureOffset(9, 0),    // Contorno lleno
                        new TextureOffset(27, 0)    // Medio contorno
                    ))
                    .register();
            }
        });
    }
}
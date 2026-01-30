package net.amy.amythest;

import net.amy.amythest.client.render.entity.AmethystArrowEntityRenderer;
import net.amy.amythest.client.render.entity.AmethystTridentEntityRenderer;
import net.amy.amythest.entity.ModEntityType;
import net.amy.amythest.item.ModItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EntityModelLoader;
import net.minecraft.client.render.entity.model.TridentEntityModel;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;

public class AmysAmethystClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntityType.AMETHYST_ARROW, AmethystArrowEntityRenderer::new);
        EntityRendererRegistry.register(ModEntityType.AMETHYST_TRIDENT, AmethystTridentEntityRenderer::new);

        BuiltinItemRendererRegistry.INSTANCE.register(ModItems.AMETHYST_TRIDENT, AmethystTridentItemRenderer.INSTANCE);
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(AmethystTridentItemRenderer.INSTANCE);
    }

    public static final class AmethystTridentItemRenderer implements BuiltinItemRendererRegistry.DynamicItemRenderer, SimpleSynchronousResourceReloadListener {
        public static final AmethystTridentItemRenderer INSTANCE = new AmethystTridentItemRenderer();
        public static final ModelIdentifier AMYTHEST_TRIDENT = ModelIdentifier.ofInventoryVariant(Identifier.of(AmysAmethyst.MOD_ID, "amethyst_trident"));
        private static final Identifier RELOADER_ID = Identifier.of(AmysAmethyst.MOD_ID, "amethyst_trident_item_renderer");
;
        private Model modelTrident;

        @Override
        public void render(ItemStack stack, ModelTransformationMode modelTransformationMode, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
            matrices.push();
            matrices.scale(1.0F, -1.0F, -1.0F);
            VertexConsumer vertexConsumer2 = ItemRenderer.getDirectItemGlintConsumer(
                    vertexConsumers, this.modelTrident.getLayer(AmethystTridentEntityRenderer.TEXTURE), false, stack.hasGlint()
            );
            this.modelTrident.render(matrices, vertexConsumer2, light, overlay);
            matrices.pop();
        }

        @Override
        public Identifier getFabricId() {
            return RELOADER_ID;
        }

        /*@Override
        public Collection<Identifier> getFabricDependencies() {
            return List.of(ResourceReloadListenerKeys.MODELS, ResourceReloadListenerKeys.TEXTURES);
        }*/

        @Override
        public void reload(ResourceManager manager) {
            EntityModelLoader modelLoader = MinecraftClient.getInstance().getEntityModelLoader();
            this.modelTrident = new TridentEntityModel(modelLoader.getModelPart(EntityModelLayers.TRIDENT));
        }
    }
}
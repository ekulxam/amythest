package net.amy.amythest.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.amy.amythest.AmysAmethystClient;
import net.amy.amythest.item.ModItems;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Debug(export = true)
@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @WrapOperation(method = "*", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isOf(Lnet/minecraft/item/Item;)Z"))
    private boolean checkModdedTrident(ItemStack instance, Item item, Operation<Boolean> original) {
        if (original.call(instance, item)) {
            return true;
        }
        return item == Items.TRIDENT && original.call(instance, ModItems.AMETHYST_TRIDENT);
    }

    @ModifyExpressionValue(method = "renderItem(Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/render/model/BakedModel;)V", at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/item/ItemRenderer;TRIDENT:Lnet/minecraft/client/util/ModelIdentifier;"))
    private ModelIdentifier getModdedTridentInventory(ModelIdentifier original, @Local(argsOnly = true) ItemStack stack) {
        return stack.isOf(ModItems.AMETHYST_TRIDENT) ? AmysAmethystClient.AmethystTridentItemRenderer.AMYTHEST_TRIDENT : original;
    }
}

package me.kall.arrowcollector.mixin;

import me.kall.arrowcollector.ArrowCollector;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BowItem.class)
public abstract class MixinBowItem {
    @Inject(method = "shootProjectile", at = @At("HEAD"))
    private void onShoot(LivingEntity shooter, Projectile projectile, int index, float velocity, float inaccuracy, float angle, LivingEntity target, CallbackInfo ci) {
        ItemStack stack = ArrowCollector.getBow(shooter);
        if (!stack.isEmpty() && stack.getEnchantmentLevel(shooter.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchantments.INFINITY)) == 0 && projectile instanceof AbstractArrow arrow) {
            arrow.pickup = AbstractArrow.Pickup.ALLOWED;
        }
    }
}
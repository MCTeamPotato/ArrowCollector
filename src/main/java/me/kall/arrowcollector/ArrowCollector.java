package me.kall.arrowcollector;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.common.Mod;

@Mod(ArrowCollector.MOD_ID)
public final class ArrowCollector {
    public static final String MOD_ID = "arrowcollector";

    public static ItemStack getBow(LivingEntity entity) {
        if (entity.getMainHandItem().getItem() instanceof BowItem) {
            return entity.getMainHandItem();
        } else if (entity.getOffhandItem().getItem() instanceof BowItem) {
            return entity.getOffhandItem();
        }

        return ItemStack.EMPTY;
    }
}

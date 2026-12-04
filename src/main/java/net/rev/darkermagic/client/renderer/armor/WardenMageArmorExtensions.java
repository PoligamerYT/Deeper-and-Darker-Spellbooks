package net.rev.darkermagic.client.renderer.armor;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public final class WardenMageArmorExtensions implements IClientItemExtensions {
    private WardenMageArmorRenderer renderer;

    public static void register(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new WardenMageArmorExtensions());
    }

    @Override
    public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
        if (renderer == null) {
            renderer = new WardenMageArmorRenderer();
        }
        renderer.prepForRender(entity, stack, slot, original);
        return renderer;
    }
}

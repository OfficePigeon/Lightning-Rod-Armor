package fun.wich;

import net.fabricmc.api.ModInitializer;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class LightningRodArmorMod implements ModInitializer {
	public static final String MOD_ID = "wich";
	public static final TagKey<Item> TAG_LIGHTNING_ROD_ARMOR = TagKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "lightning_rod_armor"));
	@Override
	public void onInitialize() { }

	public static boolean CanLightningRod(World world, Entity entity, BlockPos pos) {
		if (!world.isSkyVisible(pos)) return false; //Don't get struck indoors
		if (entity instanceof LivingEntity living && living.isAlive()) {
			for (EquipmentSlot slot : EquipmentSlot.values()) {
				if (living.getEquippedStack(slot).isIn(TAG_LIGHTNING_ROD_ARMOR)) return true;
			}
		}
		return false;
	}
	public static int GetLightningRodRadius(Entity entity) {
		int radius = 0;
		if (entity instanceof LivingEntity living && living.isAlive()) {
			for (EquipmentSlot slot : EquipmentSlot.values()) {
				if (living.getEquippedStack(slot).isIn(TAG_LIGHTNING_ROD_ARMOR)) {
					switch (slot) {
						case HEAD -> radius += 16;
						case CHEST, BODY, SADDLE -> radius += 8;
						case LEGS -> radius += 6;
						case FEET, MAINHAND, OFFHAND -> radius += 2;
					}
				}
			}
		}
		return radius;
	}
}
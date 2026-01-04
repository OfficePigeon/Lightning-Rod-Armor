package fun.wich.mixin;

import fun.wich.LightningRodArmorMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.*;
import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Optional;

@Mixin(ServerWorld.class)
public abstract class LightningRodCopperArmorServerWorldMixin extends World implements EntityLookupView, StructureWorldAccess {
	protected LightningRodCopperArmorServerWorldMixin(MutableWorldProperties properties, RegistryKey<World> registryRef, DynamicRegistryManager registryManager, RegistryEntry<DimensionType> dimensionEntry, boolean isClient, boolean debugWorld, long seed, int maxChainedNeighborUpdates) {
		super(properties, registryRef, registryManager, dimensionEntry, isClient, debugWorld, seed, maxChainedNeighborUpdates);
	}
	@Inject(method="getLightningRodPos", at = @At(value="HEAD"), cancellable = true)
	private void LightningRodArmor_getLightningRodPos(BlockPos pos, CallbackInfoReturnable<Optional<BlockPos>> cir) {
		BlockPos blockPos = this.getTopPosition(Heightmap.Type.MOTION_BLOCKING, pos);
		Box box = Box.enclosing(blockPos, blockPos.withY(this.getTopYInclusive() + 1)).expand(64);
		List<LivingEntity> list = this.getEntitiesByClass(
				LivingEntity.class, box, entity -> {
					if (entity == null || !entity.isAlive() || !this.isSkyVisible(entity.getBlockPos())) return false;
					int radius = LightningRodArmorMod.GetLightningRodRadius(entity);
					return radius > 0 && this.random.nextInt(64) <= radius;
				}
		);
		int size = list.size();
		if (size > 0) cir.setReturnValue(Optional.of(list.get(this.random.nextInt(size)).getBlockPos().up(1)));
	}
}

package fun.wich.mixin;

import fun.wich.LightningRodArmorMod;
import net.minecraft.entity.Attackable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import net.minecraft.world.waypoint.ServerWaypoint;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LightningRodCopperArmorLivingEntityMixin extends Entity implements Attackable, ServerWaypoint {
	public LightningRodCopperArmorLivingEntityMixin(EntityType<?> type, World world) { super(type, world); }
	@Inject(method="tickMovement", at=@At("HEAD"))
	private void LightningRodArmor_SparkleDuringThunderstorms(CallbackInfo ci) {
		World world = this.getEntityWorld();
		BlockPos pos = this.getBlockPos();
		if (world.isThundering() && world.isSkyVisible(pos) && LightningRodArmorMod.CanLightningRod(world, this, pos)) {
			if ((long)world.random.nextInt(1000) <= world.getTime() % 200L) {
				ParticleUtil.spawnParticle(this.getFacing().getAxis(), world, pos.up((int)this.getHeight()), 0.25, ParticleTypes.ELECTRIC_SPARK, UniformIntProvider.create(1, 2));
			}
		}
	}
}

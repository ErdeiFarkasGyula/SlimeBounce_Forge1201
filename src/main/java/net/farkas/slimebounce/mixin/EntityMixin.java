package net.farkas.slimebounce.mixin;

import net.farkas.slimebounce.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow
    public abstract Level level();

    @Shadow
    public abstract BlockPos blockPosition();

    @Inject(method = "push", at = @At("HEAD"), cancellable = true)
    private void push(Entity pushedEntity, CallbackInfo ci) {
        if (pushedEntity.level().isClientSide()) return;

        Entity pushingEntity = (Entity) (Object) this;

        if (!(pushingEntity instanceof Slime slime)) return;

        Vec3 motion = pushedEntity.getDeltaMovement();

        if (motion.y >= 0) return;

        if (!Config.enableSlimeBouncing) return;

        if (bounceOnSlime(pushedEntity, slime)) {
            ci.cancel();
        }
    }

    private boolean bounceOnSlime(Entity bouncing, Slime slime) {
        Vec3 motion = bouncing.getDeltaMovement();

        double livingEntityMultiplier = bouncing instanceof LivingEntity ? 1.0D : 0.8D;

        double bounceVelocity = -motion.y * livingEntityMultiplier;

        if (bounceVelocity < Config.minBounceVelocity) {
            return false;
        }

        double newVelocity = bounceVelocity * Config.bounceForceMultiplier;

        if (Config.maxBounceVelocity != 0) {
            newVelocity = Math.min(Config.maxBounceVelocity, newVelocity);
        }

        bouncing.setDeltaMovement(motion.x, newVelocity, motion.z);
        bouncing.fallDistance = 0.0F;

        bouncing.hurtMarked = true;

        level().playSound(null, blockPosition(), SoundEvents.SLIME_SQUISH, SoundSource.HOSTILE, 1.0F, 1.0F);

        if (Config.enableSlimeSquashing) {
            squashSlime(slime, bouncing, bounceVelocity);
        }

        return true;
    }

    private void squashSlime(Slime slime, Entity bouncing, double bounceVelocity) {
        if (Config.preventSlimeOnSlimeSquashing && bouncing instanceof Slime) return;

        double bounceCount = slime.getPersistentData().getDouble("storedBounceVelocity");
        bounceCount += bounceVelocity * 2;

        if (bounceCount >= slime.getSize() * Config.bounceSquashingCountMultiplier) {
            slime.kill();

            if (Config.enableVelocityBonusAfterSquashKillingSlime) {
                Vec3 motion = bouncing.getDeltaMovement();
                bouncing.setDeltaMovement(motion.x, motion.y * Config.bonusSquashKillVelocityMultiplier, motion.z);
            }

            return;
        }

        slime.getPersistentData().putDouble("storedBounceVelocity", bounceCount);
    }
}
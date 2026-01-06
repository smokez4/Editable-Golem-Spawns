package smokez4.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.sensor.GolemLastSeenSensor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import static smokez4.EditableGolemSpawns.config;


@Mixin(GolemLastSeenSensor.class)
public abstract class GolemSpawningMixin {
	@Inject(method = "rememberIronGolem", at = @At("TAIL"), cancellable = true)
	private static void GolemCooldownInTicks(LivingEntity entity, CallbackInfo ci) {
     entity.getBrain().remember(MemoryModuleType.GOLEM_DETECTED_RECENTLY, true, config.golemcooldowninticks);
	}
}



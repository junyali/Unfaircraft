package io.github.junyali.unfaircraft.mixin.world;

import io.github.junyali.unfaircraft.feature.nightmare.RandomEvents;
import io.github.junyali.unfaircraft.feature.world.Weather;
import io.github.junyali.unfaircraft.util.DelayedTasks;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin implements DelayedTasks.Holder {
	@Unique
	private final DelayedTasks unfaircraft$delayedTasks = new DelayedTasks();

	@Unique
	private boolean unfaircraft$wasRaining = true;

	@Override
	public DelayedTasks unfaircraft$delayedTasks() {
		return unfaircraft$delayedTasks;
	}

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$tick(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
		ServerLevel self = (ServerLevel) (Object) this;
		unfaircraft$delayedTasks.tick(self.getGameTime());
		RandomEvents.tick(self);
		unfaircraft$wasRaining = Weather.tick(self, unfaircraft$wasRaining);
	}
}

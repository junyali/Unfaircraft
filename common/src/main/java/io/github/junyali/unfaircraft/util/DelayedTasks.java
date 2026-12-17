package io.github.junyali.unfaircraft.util;

import net.minecraft.server.level.ServerLevel;

import java.util.ArrayList;
import java.util.List;

public final class DelayedTasks {
	private final List<Task> tasks = new ArrayList<>();

	public static void schedule(ServerLevel level, int delay, Runnable action) {
		((Holder) level).unfaircraft$delayedTasks().tasks.add(new Task(level.getGameTime() + delay, action));
	}

	public void tick(long gameTime) {
		List<Task> due = tasks.stream().filter(task -> task.time <= gameTime).toList();
		tasks.removeAll(due);
		due.forEach(task -> task.action.run());
	}

	public interface Holder {
		DelayedTasks unfaircraft$delayedTasks();
	}

	private record Task(long time, Runnable action) {

	}
}

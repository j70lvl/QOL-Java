package qol.utils;

import arc.struct.ObjectMap;
import arc.util.Timer;
import arc.util.Timer.Task;

public class Schedule {
    private static ObjectMap<String, Task> tasks = new ObjectMap<>();
    private static short index = 0;

    public static short start(float interval, Runnable task) {
        start(String.valueOf(++index), interval, 0f, task);
        return index;
    }

    public static void start(String name, float interval, Runnable task) {
        start(name, interval, 0f, task);
    }

    public static void start(String name, float interval, float delay, Runnable task) {
        Task timerTask = new Task() {
            @Override public void run() {
                task.run();
            }
        };
        tasks.put(name, timerTask);
        Timer.schedule(timerTask, delay, interval);
    }

    public static boolean isScheduled(String name) {
        return tasks.containsKey(name);
    }

    public static boolean isScheduled(short taskIndex) {
        return tasks.containsKey(String.valueOf(taskIndex));
    }

    public static void stop(String name) {
        tasks.get(name).cancel();
        tasks.remove(name);
    }

    public static void stop(short taskIndex) {
        String name = String.valueOf(taskIndex);
        tasks.get(name).cancel();
        tasks.remove(name);
    }
}

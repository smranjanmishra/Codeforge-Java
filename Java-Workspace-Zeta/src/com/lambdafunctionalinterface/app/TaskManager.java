package com.lambdafunctionalinterface.app;

import com.lambdafunctionalinterface.functional.TaskExecutor;
import com.lambdafunctionalinterface.functional.TaskFilter;
import com.lambdafunctionalinterface.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    public static void processTasks(List<Task> tasks, TaskFilter filter, TaskExecutor executor) {
        for (Task task : tasks) {
            if (filter.filter(task)) {
                executor.execute(task);
            }
        }
    }

    public static void main(String[] args) {

        List<Task> taskList = new ArrayList<>();
        taskList.add(new Task("send weekly report", "email", 2));
        taskList.add(new Task("update antivirus", "system", 5));
        taskList.add(new Task("prepare presentation", "work", 3));
        taskList.add(new Task("database backup", "system", 1));
        taskList.add(new Task("client meeting", "work", 4));
        taskList.add(new Task("social media update", "marketing", 2));

        System.out.println("high priority tasks (priority <= 3)");
        TaskFilter highPriorityFilter = task -> task.getPriority() <= 3;
        TaskExecutor simpleExecutor = task -> System.out.println("Executing: " + task);
        processTasks(taskList, highPriorityFilter, simpleExecutor);
        System.out.println("system tasks only");
        TaskFilter systemTasksFilter = task -> "system".equalsIgnoreCase(task.getType());

        TaskExecutor systemExecutor = task -> {
            System.out.println("performing system maintenance:");
            System.out.println("-> " + task.getName());
            System.out.println("-> priority: " + task.getPriority());
            System.out.println("-> logging to system audit\n");
        };

        processTasks(taskList, systemTasksFilter, systemExecutor);
        System.out.println("All astks sorted by priority");
        taskList.sort((t1, t2) -> Integer.compare(t1.getPriority(), t2.getPriority()));
        TaskExecutor displayExecutor = task -> System.out.println(task);
        processTasks(taskList, task -> true, displayExecutor);
    }
}

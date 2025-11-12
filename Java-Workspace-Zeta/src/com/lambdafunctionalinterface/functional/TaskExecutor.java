package com.lambdafunctionalinterface.functional;

import com.lambdafunctionalinterface.model.Task;

@FunctionalInterface
public interface TaskExecutor {
    void execute(Task task);
}

package com.lambdafunctionalinterface.functional;

import com.lambdafunctionalinterface.model.Task;

@FunctionalInterface
public interface TaskFilter {
    boolean filter(Task task);
}

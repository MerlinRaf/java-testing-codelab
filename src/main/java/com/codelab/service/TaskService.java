package com.codelab.service;

import com.codelab.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    public synchronized List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    public synchronized Task create(String titulo) {
        String clean = titulo == null ? "" : titulo.trim();
        if (clean.isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea es obligatorio.");
        }
        Task task = new Task(seq.getAndIncrement(), clean);
        tasks.add(task);
        return task;
    }

    public synchronized void toggle(long id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setCompletada(!t.isCompletada());
                return;
            }
        }
        throw new IllegalArgumentException("Tarea no encontrada.");
    }

    public synchronized void delete(long id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (!removed) {
            throw new IllegalArgumentException("Tarea no encontrada.");
        }
    }

    public synchronized void clear() {
        tasks.clear();
        seq.set(1);
    }
}

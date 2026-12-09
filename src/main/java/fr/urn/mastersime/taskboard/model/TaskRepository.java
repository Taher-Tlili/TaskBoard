package fr.urn.mastersime.taskboard.model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;

@ApplicationScoped
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    @PostConstruct
    public void init() {
        FacesContext facesContext = FacesContext.getCurrentInstance();

        if (facesContext == null) {
            return;
        }

        ServletContext servletContext = (ServletContext) facesContext.getExternalContext().getContext();
        String path = servletContext.getRealPath("/WEB-INF/tasks.txt");

        if (path == null || !Files.exists(Paths.get(path))) {
            return;
        }

        try {
            for (String line : Files.readAllLines(Paths.get(path), StandardCharsets.UTF_8)) {
                addFromLine(line);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de lire tasks.txt", e);
        }
    }

    private void addFromLine(String line) {
        if (line.isBlank()) {
            return;
        }

        String[] parts = line.split(",");

        if (parts.length != 4) {
            return;
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            Task.Status status = Task.Status.valueOf(parts[3].trim());

            tasks.add(new Task(id, parts[1].trim(), parts[2].trim(), status));

            if (id >= nextId) {
                nextId = id + 1;
            }
        } catch (IllegalArgumentException e) {

        }
    }

    public synchronized Task add(Task task) {
        task.setId(nextId++);
        tasks.add(task);
        return task;
    }

    public synchronized Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }

        return null;
    }

    public synchronized List<Task> findByStatus(Task.Status status) {
        List<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }

        return result;
    }

    public synchronized boolean update(Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == updatedTask.getId()) {
                tasks.set(i, updatedTask);
                return true;
            }
        }

        return false;
    }

    public synchronized boolean delete(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }
}
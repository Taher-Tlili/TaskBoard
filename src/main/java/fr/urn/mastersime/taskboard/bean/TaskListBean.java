package fr.urn.mastersime.taskboard.bean;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.TaskRepository;

@Named
@RequestScoped
public class TaskListBean {

    @Inject
    private TaskRepository taskRepository;

    public List<Task> getTodoTasks() {
        return taskRepository.findByStatus(Task.Status.TODO);
    }

    public List<Task> getDoingTasks() {
        return taskRepository.findByStatus(Task.Status.DOING);
    }

    public List<Task> getDoneTasks() {
        return taskRepository.findByStatus(Task.Status.DONE);
    }
}
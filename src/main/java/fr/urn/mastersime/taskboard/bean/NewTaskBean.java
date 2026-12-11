package fr.urn.mastersime.taskboard.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.TaskRepository;

@Named
@RequestScoped
public class NewTaskBean {

    @Inject
    private TaskRepository taskRepository;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String name;

    @NotBlank(message = "La description est obligatoire")
    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
    private String description;

    private Task.Status status = Task.Status.TODO;

    // Valeurs proposées dans la liste déroulante
    public Task.Status[] getStatuses() {
        return Task.Status.values();
    }

    // Action du bouton « Create Task »
    public String create() {
        Task task = new Task();
        task.setName(name);
        task.setDescription(description);
        task.setStatus(status);

        taskRepository.add(task);

        return "tasks?faces-redirect=true";
    }

    // Action du bouton « Cancel »
    public String cancel() {
        return "tasks?faces-redirect=true";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Task.Status getStatus() {
        return status;
    }

    public void setStatus(Task.Status status) {
        this.status = status;
    }
}
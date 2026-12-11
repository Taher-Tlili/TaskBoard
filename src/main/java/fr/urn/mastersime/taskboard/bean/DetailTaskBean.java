package fr.urn.mastersime.taskboard.bean;

import java.io.Serializable;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import fr.urn.mastersime.taskboard.model.Task;
import fr.urn.mastersime.taskboard.model.TaskRepository;

@Named
@ViewScoped
public class DetailTaskBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private TaskRepository taskRepository;

    // Identifiant reçu dans l'URL
    private Integer id;

    // Vrai si la tâche demandée existe
    private boolean found;

    @NotBlank(message = "Le nom est obligatoire")
    @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
    private String name;

    @NotBlank(message = "La description est obligatoire")
    @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
    private String description;

    private Task.Status status;

    // Appelée avant l'affichage : charge la tâche dont l'identifiant est dans l'URL
    public void onload() {
        Task task = null;

        if (id != null) {
            task = taskRepository.findById(id);
        }

        if (task == null) {
            found = false;
            return;
        }

        found = true;
        name = task.getName();
        description = task.getDescription();
        status = task.getStatus();
    }

    // Valeurs proposées dans la liste déroulante
    public Task.Status[] getStatuses() {
        return Task.Status.values();
    }

    // Bouton « Update »
    public String update() {
        taskRepository.update(new Task(id, name, description, status));

        return "tasks?faces-redirect=true";
    }

    // Bouton Delete
    public String delete() {
        taskRepository.delete(id);

        return "tasks?faces-redirect=true";
    }

    // Bouton Cancel
    public String cancel() {
        return "tasks?faces-redirect=true";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isFound() {
        return found;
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
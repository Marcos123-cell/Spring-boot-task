package io.Spring.Start.Contador.Model;

public class Task {
    private String description;
    private boolean completed;
    private String responsiblePerson;

    public Task() {
    }

    public Task(String description, boolean completed, String responsiblePerson) {
        this.description = description;
        this.completed = completed;
        this.responsiblePerson = responsiblePerson;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getResponsiblePerson() {
        return responsiblePerson;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setResponsiblePerson(String responsiblePerson) {
        this.responsiblePerson = responsiblePerson;
    }

    @Override
    public String toString() {
        return "Task:" +
                "\ndescription: " + description +
                "\ncompleted: " + completed +
                "\nresponsiblePerson='" + responsiblePerson;
    }
}

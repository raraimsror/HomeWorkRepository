package HW31Okt01;

import java.util.Objects;

public class Task {
   private int number;
  private String description;
  private Status status;
 private int daysInProcessing;

    public int getNumber() {
        return number;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public int getDaysInProcessing() {
        return daysInProcessing;
    }

    @Override
    public String toString() {
        return String.format("Task Nr: %d. description: %s. Status: %s. Days In Processing: %d ",number,description,status,daysInProcessing) +
                "number=" + number +
                ", ='" + description + '\'' +
                ", =" + status +
                ", =" + daysInProcessing +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return number == task.number && daysInProcessing == task.daysInProcessing && Objects.equals(description, task.description) && status == task.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, description, status, daysInProcessing);
    }

    public Task(int number, String description, Status status, int daysInProcessing) {
        this.number = number;
        this.description = description;
        this.status = status;
        this.daysInProcessing = daysInProcessing;






    }
}

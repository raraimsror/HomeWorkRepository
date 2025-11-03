package HW31Okt01;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/* ********** 1 ****************
Сформировать Map<String, Integer> где ключ, это имя программиста
(в данной задаче оно уникально), а значение количество задач в
списке у данного программиста (в рамках этой задачи, считаем
что список не пустой и в нем нет null значений)

 */
public class Main {
    public static void main(String[] args) {

        List<Programmer> programmerList = List.of(
                new Programmer("Jack", "New York", List.of(
                        new Task(1, "Make images", Status.CANCELED,1)
                )),
                new Programmer("Lena", "Berlin", List.of(
                        new Task(2, "Fix login bug", Status.IN_PROGESS, 2)
                )),
                new Programmer("Max", "London", List.of(
                        new Task(3, "Update UI", Status.COMPLETED, 3)
                )),
                new Programmer("Sophie", "Paris", List.of(
                        new Task(4, "Write tests", Status.OPEN, 2)
                )),
                new Programmer("Emma", "Toronto", List.of(
                        new Task(5, "Refactor code", Status.IN_PROGESS, 1)
                )),
                new Programmer("Jack", "Oslo", List.of(
                        new Task(6, "Optimize DB", Status.COMPLETED, 3)
                )),
                new Programmer("Sophie", "Amsterdam", List.of(
                        new Task(7, "Add dark mode", Status.OPEN, 2)
                )),
                new Programmer("Emma", "Stockholm", List.of(
                        new Task(8, "Translate app", Status.IN_PROGESS, 1)
                )),
                new Programmer("Jack", "Vienna", List.of(
                        new Task(9, "Implement search", Status.COMPLETED, 2)
                )),
                new Programmer("Nina", "Prague", List.of(
                        new Task(10, "Fix crash on exit", Status.OPEN, 3)
                ))
        );
        //     programmerList.forEach(System.out::println);
        System.out.println("\n_________________1__________________\n" +
                "Сформировать Map<String, Integer> где ключ, это имя программиста\n " +
                "(в данной задаче оно уникально), а значение количество задач в списке \n" +
                "у данного программиста (в рамках этой задачи, считаем что список не \n" +
                "пустой и в нем нет null значений) \n");
// task 1
        Map<String, Integer> task1 = programmerList.stream()
                .collect(Collectors.toMap(
                        Programmer::getName,                  // Key = Name
                        p -> p.getTasks().size(),   // Value = .size
                        Integer::sum)                           // Key repeat => summ to Value
                );

        for (var entry : task1.entrySet()) {
            System.out.println("Name: " + entry.getKey());
            System.out.println("Task count: " + entry.getValue());
            System.out.println("-------------------------------\n");
        }

 // task 2
        System.out.println("\n_________________2__________________\n" +
                "Сформировать Map<Integer, Task> где ключ,\n " +
                "это номер задачи, а значение сама задача\n");
        Map<Integer, Task> task2 = programmerList.stream()
                .flatMap(p -> p.getTasks().stream()) // List pod Programmer
                .collect(Collectors.toMap(
                        Task::getNumber, // get Key
                        t -> t) // Map<Integer i Task> a ne deskription
                );
        for (var entry : task2.entrySet()) {
            System.out.println("Task Num: " + entry.getKey());
            System.out.println("Task: " + entry.getValue());
            System.out.println("*********************************");
        }

 // Task 3
        System.out.println("\n_________________3__________________\n" +
                " Сформировать Map<String, List<Task>>\n " +
                "где ключ, это статус задачи, а значение список задач в этом статусе\n");
        Map<String, List<Task>> task3 = programmerList.stream()
                .flatMap(p -> p.getTasks().stream())
                .collect(Collectors.groupingBy(
                        task -> task.getStatus().toString()
                ));
        for (var entry : task3.entrySet()) {
            System.out.println("Task Status: " + entry.getKey());
            for (Task t : entry.getValue()) {
                System.out.println(" Task:" + t.getNumber() + ": " + t.getDescription()+" Days:"+t.getDaysInProcessing());
            }

            System.out.println("*********************************");
        }
    }
}

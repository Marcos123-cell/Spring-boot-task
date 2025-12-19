package io.Spring.Start.Contador.Service;

import io.Spring.Start.Contador.Model.Task;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class CounterApplication {
    public static void main(String[] args) {
        SpringApplication.run(CounterApplication.class, args);

        var json = new ConvertData();
        var task = new Task();
        task.setDescription("estudar Java pela alura.");
        task.setCompleted(true);
        task.setResponsiblePerson("Marcos Eduardo");
        String jsonTask = json.methodGetJson(task);
        System.out.println(jsonTask);
    }
}

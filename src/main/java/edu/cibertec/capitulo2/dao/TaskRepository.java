/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.cibertec.capitulo2.dao;

import edu.cibertec.capitulo2.model.TaskDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author j_mac
 */
@Repository
public class TaskRepository {

    private static final List<TaskDTO> tasks = new ArrayList<>();
    private static int sequence = 1;

    public List<TaskDTO> getAll() {
        return tasks;
    }

    public void create(TaskDTO task) {
        task.setId(sequence++);
        task.setStatus("PENDING");
        tasks.add(task);
    }

    public void updateStatus(Integer id, String status) {
        /*
        tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(t -> t.setStatus(status));
         */
        for (TaskDTO t : tasks) {
            if (t.getId().equals(id)) {
                t.setStatus(status);
                break;
            }
        }
    }

    public void delete(Integer id) {
        //tasks.removeIf(t -> t.getId().equals(id));

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().intValue() == id.intValue()) {
                tasks.remove(i);
                break;
            }
        }
    }
}

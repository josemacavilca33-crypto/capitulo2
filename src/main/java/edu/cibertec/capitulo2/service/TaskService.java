package edu.cibertec.capitulo2.service;

import edu.cibertec.capitulo2.dao.TaskRepository;
import edu.cibertec.capitulo2.model.TaskDTO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    public List<TaskDTO> getAll() {
        return taskRepository.getAll();
    }
    
    public void create(TaskDTO task) {
        taskRepository.create(task);
    }
    
    public void updateStatus(Integer id, String status) {
        taskRepository.updateStatus(id, status);
    }
    
    public void delete(Integer id) {
        taskRepository.delete(id);
    }
    
}

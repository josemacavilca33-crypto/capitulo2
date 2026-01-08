package edu.cibertec.capitulo2.controller;

import edu.cibertec.capitulo2.model.TaskDTO;
import edu.cibertec.capitulo2.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TaskController {

    @Autowired
    private TaskService taskService;

    @RequestMapping("taskBoard.do")
    public ModelAndView taskBoard() {
        return new ModelAndView(
                "taskList",
                "list",
                taskService.getAll()
        );
    }

    @RequestMapping("taskAccion.do")
    public ModelAndView taskAccion() {
        return new ModelAndView(
                "taskList",
                "list",
                taskService.getAll()
        );
    }

    @RequestMapping("taskCreate.do")
    public ModelAndView taskCreate() {
        return new ModelAndView(
                "taskForm",
                "taskBean",
                new TaskDTO()
        );
    }

    @RequestMapping("taskSave.do")
    public ModelAndView taskSave(
            @Valid @ModelAttribute("taskBean") TaskDTO taskDTO,
            BindingResult result,
            ModelMap model) {
        if (result.hasErrors()) {
            return new ModelAndView(
                    "taskForm",
                    "taskBean",
                    taskDTO);
        }
        taskService.create(taskDTO);
        return new ModelAndView(
                "taskList",
                "list",
                taskService.getAll()
        );
    }

    @PostMapping("taskUpdateStatus.do")
    @ResponseBody
    public String updateStatus(
            @RequestParam("id") Integer id,
            @RequestParam("status") String status) {
        taskService.updateStatus(id, status);
        return "OK";
    }

    @PostMapping("taskDelete.do")
    @ResponseBody
    public String deleteTask(
            @RequestParam("id") Integer id) {
        taskService.delete(id);
        return "OK";
    }

}

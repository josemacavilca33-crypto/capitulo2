/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.cibertec.capitulo2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

/**
 *
 * @author dukz
 */
@Controller
public class SaludoController {

    @RequestMapping("saludo.do")
    //invocacion de ingformacion usando model hacia jsp ${mensaje}
  /*  public String saludar(Model model) {
        model.addAttribute("mensaje", "Bienvenodo desde el controller");
        return "saludo";
    }*/
    
    /* //Usando model and View
    public ModelAndView saludar() {
     ModelAndView mv = new ModelAndView();
     mv.addObject("mensaje", "Bienvenido desde el controller MV Usuario");
     mv.setViewName("saludo");
     return mv;
    }*/
    
    //menos lineas de codigo:
    public ModelAndView saludar() {
     return new ModelAndView("saludo", "mensaje", "Bienvenido desde el controller MV Usuario"); 
    }
}

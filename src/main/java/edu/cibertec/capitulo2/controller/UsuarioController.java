/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.cibertec.capitulo2.controller;

import edu.cibertec.capitulo2.model.UsuarioDTO;
import edu.cibertec.capitulo2.service.TaskService;
import edu.cibertec.capitulo2.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

/**
 *
 * @author j_mac
 */
@Controller
@SessionAttributes("contador")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private TaskService taskService;

    //mustra el login en la pantalla de iniicio
    @RequestMapping("loginMostrar.do")
    public String loginMostrar() {
        return "login";
    }

    //recibe la accion del logeo
    //va a pasar los objetos desde la vista con model and view
    @RequestMapping("loginAccion.do")
    public ModelAndView loginAccion(UsuarioDTO usuarioValida) {
        ModelAndView mv = null;

        //AQUI SE HACEN LAS VALIDACIONES DEL USUARIO XD
        UsuarioDTO ue = usuarioService.validarLogin(usuarioValida);
        if (ue == null) {
            mv = new ModelAndView("login", "msgError", "Usuario y clave no existen."
                    + " Vuelva a Intentar!");
        } else {
            mv = new ModelAndView("taskList", "list", taskService.getAll());
        }
        return mv;

    }

    //CREAR USUARIO
    @RequestMapping("usuarioCrear.do")
    public ModelAndView crearUsuario() {
        return new ModelAndView("usuarioDatos", "usuarioBean", new UsuarioDTO());
    }

    @RequestMapping("usuarioGrabar.do")
    public ModelAndView grabarUsuario(
            @Valid @ModelAttribute("usuarioBean") UsuarioDTO usuario,
            BindingResult resulta, ModelMap modelo) {
        ModelAndView mv = null;
        if (resulta.hasErrors()) {
            mv = new ModelAndView("usuarioDatos", "usuarioBean", usuario);
        } else {
            usuarioService.insertarUsuario(usuario);
            mv = new ModelAndView("usuarioLista", "lista", usuarioService.getListaUsuarios());
            int contador = (int) modelo.get("contador");
            contador++;
            mv.addObject("contador", contador);
        }
        return mv;
    }

    @RequestMapping("fotoMostrar.do")
    public String fotoMostrar(HttpServletRequest request, Model modelo) {
        modelo.addAttribute("usuario",
                usuarioService.getUsuario(
                        request.getParameter("codigoUsuario")));
        return "fotoUsuario";
    }

    @RequestMapping("fotoGrabar.do")
    public ModelAndView fotoGrabar(@RequestParam("archivo") MultipartFile archivo,
            @RequestParam("codigoUsuario") String codigoUsuario) throws IOException {
        UsuarioDTO usuario = usuarioService.getUsuario(codigoUsuario);
        usuario.setFoto(archivo.getBytes());
        return new ModelAndView("usuarioLista", "lista", usuarioService.getListaUsuarios());
    }

}

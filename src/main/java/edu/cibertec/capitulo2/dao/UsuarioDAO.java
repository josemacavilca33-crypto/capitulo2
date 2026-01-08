/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.cibertec.capitulo2.dao;

import edu.cibertec.capitulo2.model.UsuarioDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author j_mac
 */
@Repository
public class UsuarioDAO {

    private List<UsuarioDTO> listaUsuarios;

    public UsuarioDAO() {
        listaUsuarios = new ArrayList<>();
        listaUsuarios.add(new UsuarioDTO("jose", "12345", "Jose Perez"));
        listaUsuarios.add(new UsuarioDTO("yaddif", "54321", "Yaddif Medina"));
        listaUsuarios.add(new UsuarioDTO("carmen", "c1rm3n", "Carmen Rios"));
        listaUsuarios.add(new UsuarioDTO("maria", "m2ria", "Maria Quispe"));

    }

    public void insertarUsuario(UsuarioDTO usuario) {

        listaUsuarios.add(usuario);
    }

    public List<UsuarioDTO> getListaUsuarios() {
        return listaUsuarios;
    }
    
    public UsuarioDTO getUsuario(String codigo) {
        UsuarioDTO rpta = null;
        for (UsuarioDTO usuario : listaUsuarios) {
            if (usuario.getUsuario().equalsIgnoreCase(codigo)) {
                rpta = usuario;
                break;
            }
        }
        return rpta;
    }

    public UsuarioDTO validarLogin(UsuarioDTO usuario) {
        if (usuario.getUsuario().equalsIgnoreCase("user")
                && usuario.getClave().equals("12345")) {
            usuario.setNombreCompleto("Nombre completo del usuario");
        } else {
            usuario = null;
        }

        return usuario;
    }

}

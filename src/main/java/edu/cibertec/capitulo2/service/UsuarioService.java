/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.cibertec.capitulo2.service;

import edu.cibertec.capitulo2.dao.UsuarioDAO;
import edu.cibertec.capitulo2.model.UsuarioDTO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author j_mac
 */
@Service
public class UsuarioService {
    @Autowired
    private UsuarioDAO usuarioDAO;
    
    public UsuarioDTO validarLogin (UsuarioDTO usuario) {
        return usuarioDAO.validarLogin(usuario);
    }
    
    public void insertarUsuario(UsuarioDTO usuario){
        usuarioDAO.insertarUsuario(usuario);
    }
    
    public List<UsuarioDTO> getListaUsuarios() {
        return usuarioDAO.getListaUsuarios();
    }
    
    public UsuarioDTO getUsuario (String codigo) {
        return usuarioDAO.getUsuario(codigo);
    }
}

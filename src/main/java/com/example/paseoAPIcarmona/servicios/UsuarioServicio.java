package com.example.paseoAPIcarmona.servicios;

import com.example.paseoAPIcarmona.modelos.Usuario;
import com.example.paseoAPIcarmona.repositorios.IRepositorioUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UsuarioServicio {

    //Inyectando una dependencia al repositorio Usuario
    @Autowired
    private IRepositorioUsuario repositorioUsuario;
    public boolean guardarUsuarioenBD(Usuario datos) {
        //validar que datos te envian y si estos cumple la regla de negocio
        //guardar los datos en BD con ayuda del repositorio

        return false;

    }
    public boolean modificarUsuarioenBD(UUID id) {
        //validar que datos te envian y si estos cumple la regla de negocio
        //modificar los datos en BD con ayuda del repositorio
        return false;
    }
    public boolean eliminarUsuarioenBD(Usuario datos, UUID id) {
        //buscar y validar si el ID que te envian existe
        //eliminar el registro en BD
        return false;
    }

    public boolean buscarUsuarioenBD() {
        //***** Dependiendo del parametro de busqueda debo implementar validaciones
        //devuelve los usuarios o usuario que se encuentre en BD
        return false;
    }
}

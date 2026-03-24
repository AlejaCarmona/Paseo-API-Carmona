package com.example.paseoAPIcarmona.repositorios;

import com.example.paseoAPIcarmona.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IRepositorioUsuario extends JpaRepository <Usuario, UUID > {

}

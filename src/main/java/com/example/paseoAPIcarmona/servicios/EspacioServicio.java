package com.example.paseoAPIcarmona.servicios;

import com.example.paseoAPIcarmona.modelos.Espacio;
import com.example.paseoAPIcarmona.repositorios.IRepositorioEspacio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EspacioServicio {
    @Autowired
    private IRepositorioEspacio repositorioEspacio;

    public boolean guardarEspacioenBD(Espacio datos) {return false;}
    public boolean eliminarEspacioenBD(Espacio datos, UUID id) {return false;}
    public boolean modificarEspacioenBD(UUID id) {return false;}
    public boolean buscarEspacioenBD() {return false;}
}

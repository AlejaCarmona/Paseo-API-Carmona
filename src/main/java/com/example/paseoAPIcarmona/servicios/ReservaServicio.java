package com.example.paseoAPIcarmona.servicios;

import com.example.paseoAPIcarmona.modelos.Reserva;
import com.example.paseoAPIcarmona.repositorios.IRepositorioEspacio;
import com.example.paseoAPIcarmona.repositorios.IRepositorioReserva;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ReservaServicio {
    private IRepositorioEspacio repositorioEspacio;

    @Autowired
    private IRepositorioReserva repositorioReserva;

    public boolean guardarReservaenBD(Reserva datos) {return false;}
    public boolean eliminarReservaenBD(Reserva datos, UUID id) {return false;}
    public boolean modificarReservaenBD(UUID id) {return false;}
    public boolean buscarReservaenBD() {return false;}
}

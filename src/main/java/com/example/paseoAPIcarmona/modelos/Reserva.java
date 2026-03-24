package com.example.paseoAPIcarmona.modelos;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reserva {

    private class  reservas{
        private UUID id;
        private LocalDateTime fecha;
        private Integer tiempo;

        public reservas() {
        }

        public reservas(UUID id, LocalDateTime fecha, Integer tiempo) {
            this.id = id;
            this.fecha = fecha;
            this.tiempo = tiempo;
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public LocalDateTime getFecha() {
            return fecha;
        }

        public void setFecha(LocalDateTime fecha) {
            this.fecha = fecha;
        }

        public Integer getTiempo() {
            return tiempo;
        }

        public void setTiempo(Integer tiempo) {
            this.tiempo = tiempo;
        }
    }
}

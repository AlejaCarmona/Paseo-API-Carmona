package com.example.paseoAPIcarmona.modelos;

import jakarta.persistence.*;

import java.util.UUID;
@Entity
@Table(name = "usuario")
public class Usuario {


    private class usuarios{
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;
        private String nombre;
        private String correo;
        private String contrasena;
        private String rol;

        public usuarios() {
        }

        public usuarios(UUID id, String nombre, String correo, String contrasena, String rol) {
            this.id = id;
            this.nombre = nombre;
            this.correo = correo;
            this.contrasena = contrasena;
            this.rol = rol;
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getCorreo() {
            return correo;
        }

        public void setCorreo(String correo) {
            this.correo = correo;
        }

        public String getContrasena() {
            return contrasena;
        }

        public void setContrasena(String contrasena) {
            this.contrasena = contrasena;
        }

        public String getRol() {
            return rol;
        }

        public void setRol(String rol) {
            this.rol = rol;
        }
    }
}

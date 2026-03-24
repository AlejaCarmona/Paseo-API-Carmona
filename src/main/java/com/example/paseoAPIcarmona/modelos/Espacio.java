package com.example.paseoAPIcarmona.modelos;

import java.util.UUID;

public class Espacio {
     private class espacios{
         private UUID id;
         private String nombre;
         private String descripcion;
         private String foto;
         private Integer aforo;

         public espacios() {
         }

         public espacios(UUID id, String nombre, String descripcion, String foto, Integer aforo) {
             this.id = id;
             this.nombre = nombre;
             this.descripcion = descripcion;
             this.foto = foto;
             this.aforo = aforo;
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

         public String getDescripcion() {
             return descripcion;
         }

         public void setDescripcion(String descripcion) {
             this.descripcion = descripcion;
         }

         public String getFoto() {
             return foto;
         }

         public void setFoto(String foto) {
             this.foto = foto;
         }

         public Integer getAforo() {
             return aforo;
         }

         public void setAforo(Integer aforo) {
             this.aforo = aforo;
         }
     }
}

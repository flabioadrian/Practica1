package com.example.practica1

class Agenda {
    val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono: String){
        val contacto = Contacto();
        contacto.nombre = nombre;
        contacto.telefono = telefono;
        contactos.add(contacto);
    }

    fun mostrarTodosLosContactos(){
        for (contacto in contactos){
            println("Nombre: ${contacto.nombre}, Telefono: ${contacto.telefono}");
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        for (contacto in contactos) {
            if(contacto.nombre.equals(nombre, ignoreCase = true)){
                return contacto;
            }
        }
        return null
    }
}
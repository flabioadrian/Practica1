package com.example.practica1

fun main(){
    val agenda = Agenda();
    var opcion: Int = 0;
    do {
        println("Agenda de contactos");
        println("1. Agregar contacto");
        println("2. Mostrar todos los contactos");
        println("3. Buscar contacto");
        println("4. Salir");
        print("Ingrese una opcion: ");
        opcion = readln().toInt();
        when(opcion){
            1 -> {
                print("Ingrese el nombre del contacto: ");
                val nombre = readln();
                print("Ingrese el teléfono del contacto: ");
                val telefono = readln();
                agenda.agregarContacto(nombre, telefono);
            }
            2 -> agenda.mostrarTodosLosContactos();
            3 -> {
                print("Ingrese el nombre del contacto a buscar: ");
                val nombre = readln();
                val contacto = agenda.buscarContacto(nombre);
                if (contacto != null) {
                    println("Nombre: ${contacto.nombre}, Telefono: ${contacto.telefono}");
                }
            }
        }
    }while(opcion!=4);
}
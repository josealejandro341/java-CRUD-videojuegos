/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author josea
 */
// Asegúrate de que el paquete coincida con la ubicación donde creaste el archivo.
package crud.java.mvc;

import Controllers.ControllerVideojuego;
import Models.ModelVideojuego;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class TestControlador {

    public static void main(String[] args) throws InterruptedException {
        // Creamos una instancia de nuestro controlador.
        ControllerVideojuego controller = new ControllerVideojuego();

        System.out.println("--- 1. PRUEBA DE LISTAR VIDEOJUEGOS INICIALES ---");
        // Llamamos al método listar.
        List<ModelVideojuego> lista = controller.listar();
        // Imprimimos los resultados para verificar.
        for (ModelVideojuego v : lista) {
            System.out.println("ID: " + v.getId() + ", Título: " + v.getTitulo() + ", Desarrollador: " + v.getDesarrollador());
        }
        System.out.println("-------------------------------------------------\n");
        TimeUnit.SECONDS.sleep(1); // Pequeña pausa para leer la salida.

        System.out.println("--- 2. PRUEBA DE INSERTAR NUEVO VIDEOJUEGO ---");
        ModelVideojuego nuevoJuego = new ModelVideojuego();
        nuevoJuego.setTitulo("Portal 2");
        nuevoJuego.setDesarrollador("Valve");
        nuevoJuego.setEditor("Valve");
        // Ojo: el constructor de Date con año, mes, día está obsoleto, pero funciona para la prueba.
        // El año es (año deseado - 1900). Mes es 0-11.
        nuevoJuego.setFechaLanzamiento(new Date(2011 - 1900, 3, 19)); // 19 de Abril de 2011
        nuevoJuego.setPlataforma("PC, PS3, Xbox 360");
        nuevoJuego.setGenero_id(4); // Estrategia (o Puzzle, en este caso usamos uno existente)
        
        if (controller.insertar(nuevoJuego)) {
            System.out.println("¡'Portal 2' insertado con éxito!");
        } else {
            System.out.println("ERROR al insertar el juego.");
        }
        System.out.println("----------------------------------------------\n");
        TimeUnit.SECONDS.sleep(1);

        System.out.println("--- 3. PRUEBA DE BUSCAR POR TÍTULO ---");
        ModelVideojuego juegoEncontrado = controller.buscarPorTitulo("Portal 2");
        if (juegoEncontrado != null) {
            System.out.println("Juego encontrado -> ID: " + juegoEncontrado.getId() + ", Título: " + juegoEncontrado.getTitulo());
        } else {
            System.out.println("ERROR: No se encontró 'Portal 2'.");
        }
        System.out.println("--------------------------------------\n");
        TimeUnit.SECONDS.sleep(1);

        System.out.println("--- 4. PRUEBA DE ACTUALIZAR EL VIDEOJUEGO ---");
        if (juegoEncontrado != null) {
            juegoEncontrado.setPlataforma("Multiplataforma Moderna");
            if (controller.actualizar(juegoEncontrado)) {
                System.out.println("¡'Portal 2' actualizado con éxito! Nueva plataforma: " + juegoEncontrado.getPlataforma());
            } else {
                System.out.println("ERROR al actualizar el juego.");
            }
        }
        System.out.println("-----------------------------------------------\n");
        TimeUnit.SECONDS.sleep(1);

        System.out.println("--- 5. PRUEBA DE ELIMINAR EL VIDEOJUEGO ---");
        if (juegoEncontrado != null) {
            if (controller.eliminar(juegoEncontrado.getId())) {
                System.out.println("¡'Portal 2' eliminado con éxito!");
            } else {
                System.out.println("ERROR al eliminar el juego.");
            }
        }
        System.out.println("-------------------------------------------\n");
        TimeUnit.SECONDS.sleep(1);

        System.out.println("--- 6. VERIFICACIÓN FINAL: LISTADO DE VIDEOJUEGOS ---");
        lista = controller.listar();
        for (ModelVideojuego v : lista) {
            // Buscamos si "Portal 2" sigue en la lista.
            if (v.getTitulo().equals("Portal 2")) {
                System.out.println("ERROR: El juego 'Portal 2' no fue eliminado correctamente.");
            }
        }
        System.out.println("Prueba finalizada. La lista final tiene " + lista.size() + " juegos. Deberían ser los 20 iniciales.");
        System.out.println("------------------------------------------------------\n");
    }
}

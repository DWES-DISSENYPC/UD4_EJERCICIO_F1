package com.example;

import java.util.Scanner;

public class GestorArchivos {

    public static void main(String[] args) {
        // Creamos el scanner y una variable para la ruta inicial
        Scanner ent = new Scanner(System.in); 
        String rutaEntrada;
        Boolean info = false; // para saber si queremos detalada o simple
        String resultado; // se almacena el resultado para sacar el error

        // Bucle Principal (Capa de Controlador/Flujo)
        do {
            rutaEntrada = obtenerRuta(ent); // Pide la ruta al usuario

            if (!rutaEntrada.isEmpty()) {

                info = obtenerOpcion(ent);

                try {
                    // Llama al Modelo (RutaAnalyzerNIO) para obtener el resultado completo (info=true)
                    resultado = AnalizarRuta.analizarRuta(rutaEntrada, info); 

                    if (!resultado.equals("OK")) {
                        System.out.println(resultado);
                    }
                    
                    

                } catch (Exception e) {
                    // Captura cualquier otro error inesperado
                    System.err.println("Ocurrió un error inesperado: " + e.getMessage());
                }
            }
        } while (!rutaEntrada.isEmpty());

        ent.close();
        System.out.println("Programa finalizado.");
    }

    private static Boolean obtenerOpcion(Scanner ent) {

          System.out.print("¿Quieres informacion detallada: S/N ");
        if (ent.nextLine().equalsIgnoreCase("s")) return true;

        return false;

    }

    // --- Pedimos la ruta ---
    private static String obtenerRuta(Scanner ent) {
               
        System.out.print("Introduce una ruta del sistema (o 'Intro' para salir): ");
        return ent.nextLine().trim();
    }

   
}
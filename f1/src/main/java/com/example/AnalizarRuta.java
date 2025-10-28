package com.example;


import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class AnalizarRuta {

    // Constante para el formato de fecha
    private static final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    public static String analizarRuta(String ruta, boolean info) {
        // Convertimos la String de ruta a un objeto Path de NIO
        Path path = Paths.get(ruta);
        String tipo = "";

        if (!Files.exists(path))
            return "El fichero no existe.";

        if (Files.isRegularFile(path))
            tipo = "fichero";
        else if (Files.isDirectory(path))
            tipo = "directorio";

        if (info) {

            if (tipo.equals("directorio")) {
                ArrayList<Path> lista = null;
                ArrayList<String> directorios = new ArrayList<>();
                ArrayList<String> archivos = new ArrayList<>();

                try {
                    lista = new ArrayList<>(Files.list(path).toList());

                    for (Path elemento : lista) {

                        if (Files.isDirectory(elemento))
                            directorios.add("[D] " + elemento.toString() + "   " + Files.getLastModifiedTime(path));
                        else
                            archivos.add("[A] " + elemento.toString() + "   " + Files.getLastModifiedTime(path) + "   "
                                    + Files.size(path) + "bytes.");

                    }

                    for (String elemento : directorios) {
                        System.out.println(elemento);
                    }

                    for (String elmento : archivos) {
                        System.out.println(elmento);
                    }

                    return "OK";

                } catch (IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                    return "Fallo al leer la informacion del directorio";
                }

            } else {

                try {

                    System.out.println(path.getFileName() + "  " + Files.getLastModifiedTime(path) + "   "
                            + Files.size(path) + " bytes.");
                            return "OK";


                } catch (IOException e) {

                    return "Fallo al leer la informacion del archivo";

                }
            }
        }

        return "Algun fallo inesperado.";

    }
}
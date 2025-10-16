package com.gestor.repositorio;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoManager {

    public List<String> leerArchivo(String ruta) {
        List<String> lineas = new ArrayList<>();
        File file = new File(ruta);

        if (!file.exists()) return lineas;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo: " + e.getMessage());
        }

        return lineas;
    }

    public void escribirArchivo(String ruta, List<String> lineas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al escribir archivo: " + e.getMessage());
        }
    }
}

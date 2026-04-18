package com.unah.clases;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ScoreManager {

    private ArrayList<RegistroPuntaje> puntajes;
    private String rutaArchivo;

    public ScoreManager(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.puntajes = new ArrayList<>();
        cargarPuntajes();
    }

    public void cargarPuntajes() {
        puntajes.clear();

        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            return;
        }

        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] partes = linea.split(",");

                if (partes.length == 2) {
                    String nombre = partes[0].trim();
                    int puntos = Integer.parseInt(partes[1].trim());
                    puntajes.add(new RegistroPuntaje(nombre, puntos));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar puntajes: " + e.getMessage());
        }

        ordenarPuntajes();
        limitarTop10();
    }

    public void guardarPuntajes() {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (RegistroPuntaje r : puntajes) {
                escritor.write(r.getNombre() + "," + r.getPuntos());
                escritor.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar puntajes: " + e.getMessage());
        }
    }

    public void agregarPuntaje(String nombre, int puntos) {
        puntajes.add(new RegistroPuntaje(nombre, puntos));
        ordenarPuntajes();
        limitarTop10();
        guardarPuntajes();
    }

    public boolean entraAlTop10(int puntos) {
        if (puntajes.size() < 10) {
            return true;
        }

        ordenarPuntajes();
        return puntos > puntajes.get(puntajes.size() - 1).getPuntos();
    }

    private void ordenarPuntajes() {
        Collections.sort(puntajes, new Comparator<RegistroPuntaje>() {
            @Override
            public int compare(RegistroPuntaje a, RegistroPuntaje b) {
                return Integer.compare(b.getPuntos(), a.getPuntos());
            }
        });
    }

    private void limitarTop10() {
        while (puntajes.size() > 10) {
            puntajes.remove(puntajes.size() - 1);
        }
    }
    public String obtenerTop10ComoTexto() {
    StringBuilder texto = new StringBuilder();

    for (int i = 0; i < puntajes.size(); i++) {
        RegistroPuntaje r = puntajes.get(i);
        texto.append(i + 1)
             .append(". ")
             .append(r.getNombre())
             .append(" - ")
             .append(r.getPuntos())
             .append("\n");
    }

    return texto.toString();
   }
}
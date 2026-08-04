package com.alkemy;

import org.apache.commons.lang3.StringUtils;

import javax.imageio.IIOException;
import java.io.*;
import java.util.*;

public class ArchivoCSV {
    private String nombreArchivoReporte = "reporte.txt";
    private String delimiter = ",";

    public Map<String, DatosCsv> leerArchivo(String a) {
        Map<String, DatosCsv> mapData = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(a))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] valores = linea.split(delimiter);
                if (valores.length == 4) {
                    try {
                        int idTest = Integer.parseInt(valores[0].trim());
                        double tiempoEjecucion = Double.parseDouble(valores[3].trim());
                        String nombreTest = valores[1].trim();
                        String estado = valores[2].trim();
                        DatosCsv data = new DatosCsv(idTest, nombreTest, estado, tiempoEjecucion);
                        mapData.put(String.valueOf(idTest), data);
                    } catch (NumberFormatException e) {
                        System.out.println("Error, datos inválidos en archivo csv: " + e.getMessage());
                    }

                } else throw new NullPointerException("Verificar datos de csv: tiene que tener 4 campos");

            }
        } catch (FileNotFoundException e) {
            System.out.println("Error archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        }
        return mapData;
    }

    public void crearReporte(Map<String, DatosCsv> map) {
        if (map == null) throw new NullPointerException("Sin datos");
        if (map.isEmpty()) {
                System.out.println("No hay datos para generar el reporte");
                return;
            }

        int totalTests = map.size();
        int aprobados = 0;
        int fallidos = 0;
        double tiempoTotal = 0;

        List<DatosCsv> testsFallidos = new ArrayList<>();

        for (DatosCsv t : map.values()) {
            tiempoTotal += t.getTiempoEjecucion();

            if (t.getEstado().equalsIgnoreCase("Passed") || t.getEstado().equalsIgnoreCase("OK")) {
                aprobados++;
            } else if (t.getEstado().equalsIgnoreCase("Failed") || t.getEstado().equalsIgnoreCase("Error")) {
                fallidos++;
                testsFallidos.add(t);
            }
        }

        double tiempoPromedio = tiempoTotal / totalTests;

        // Escritura del archivo de texto usando BufferedWriter
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivoReporte))) {
            writer.write("==================================================\n");
            writer.write("          REPORTE DE EJECUCIÓN DE TESTS           \n");
            writer.write("==================================================\n");
            writer.write(String.format("Total de Tests Ejecutados : %d\n", totalTests));
            writer.write(String.format("Tests Aprobados           : %d\n", aprobados));
            writer.write(String.format("Tests Fallidos            : %d\n", fallidos));
            writer.write(String.format("Tiempo Total Acumulado    : %.2f segundos\n", tiempoTotal));
            writer.write(String.format("Tiempo Promedio por Test  : %.2f segundos\n", tiempoPromedio));
            writer.write("==================================================\n\n");

            // Sección detallada de errores si es que existen
            if (!testsFallidos.isEmpty()) {
                writer.write(">>> DETALLE DE TESTS FALLIDOS:\n");
                writer.write("--------------------------------------------------\n");
                writer.write(String.format("%-10s | %-25s | %-10s\n", "ID", "Nombre del Test", "Tiempo"));
                writer.write("--------------------------------------------------\n");
                for (DatosCsv tf : testsFallidos) {
                    writer.write(String.format("%-10s | %-25s | %.2fs\n",
                            tf.getIdTest(), tf.getNombreTest(), tf.getTiempoEjecucion()));
                }
                writer.write("--------------------------------------------------\n");
            } else {
                writer.write("¡Felicidades! Todos los tests se ejecutaron con éxito.\n");
            }

            System.out.println("Reporte generado con éxito en: " + nombreArchivoReporte);

        } catch (IOException e) {
            System.err.println("Error al escribir el archivo de reporte: " + e.getMessage());
        }

        }

    }


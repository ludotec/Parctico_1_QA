package com.alkemy;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ArchivoCSV reportDataTest = new ArchivoCSV();
        reportDataTest.crearReporte(reportDataTest.leerArchivo("dataTest.csv"));
    }
}

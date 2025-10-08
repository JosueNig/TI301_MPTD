package unidad1.proglineal;

import java.text.DecimalFormat;

public class GaussRTest {

    public static void main(String[] args) {
        System.out.println("--- Prueba para GaussR ---");

        // Datos de entrada del ejemplo del manual
        int R_pivote = 3;
        int C_pivote = 1;

        double[][] matrizEntrada = {
            { 1.0, -60.0, -30.0, -20.0, 0.0, 0.0, 0.0, 0.0,    0.0 },
            { 0.0,   8.0,   6.0,   1.0, 1.0, 0.0, 0.0, 0.0,   48.0 },
            { 0.0,   4.0,   2.0,   1.5, 0.0, 1.0, 0.0, 0.0,   20.0 },
            { 0.0,   2.0,   1.5,   0.5, 0.0, 0.0, 1.0, 0.0,    8.0 },
            { 0.0,   0.0,   1.0,   0.0, 0.0, 0.0, 0.0, 1.0,    5.0 }
        };

        System.out.println("\n--- Matriz de Entrada ---");
        printMatrix(matrizEntrada);

        // 1. Crear la instancia de GaussR
        GaussR gauss = new GaussR(R_pivote, C_pivote, matrizEntrada);

        // 2. Ejecutar el método de pivoteo
        gauss.pivote();
        
        // 3. Imprimir el resultado
        System.out.println("\n--- Matriz de Salida (después del pivoteo) ---");
        printMatrix(matrizEntrada);
    }

    /**
     * Método auxiliar para imprimir la matriz de forma ordenada.
     */
    public static void printMatrix(double[][] matrix) {
        DecimalFormat df = new DecimalFormat("0.0000");
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.print(String.format("%11s", df.format(value)));
            }
            System.out.println();
        }
    }
}
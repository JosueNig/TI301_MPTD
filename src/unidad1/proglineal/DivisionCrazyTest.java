/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad1.proglineal;
import java.util.Arrays;

/**
 *
 * @author josue
 */
public class DivisionCrazyTest {

    public static void main(String[] args) {
        System.out.println("--- Prueba para DivisionCrazy ---");

        double[] colSolucion = {48.0, 20.0, 8.0, 5.0};
        
        double[] colPivote = {8.0, 4.0, 2.0, 0.0};
        
        double[] div = new double[colSolucion.length];

        System.out.println("Columna Solución: " + Arrays.toString(colSolucion));
        System.out.println("Columna Pivote:   " + Arrays.toString(colPivote));

        DivisionCrazy dc = new DivisionCrazy(colSolucion, colPivote, div);
        
        int filaPivote = dc.resolver();

        System.out.println("Cocientes calculados: " + Arrays.toString(div));
        System.out.println("\nSalida esperada (índice de la fila pivote): 2");
        System.out.println("Salida obtenida: " + filaPivote);
        
        if (filaPivote == 2) {
            System.out.println(">> ¡Prueba Exitosa!");
        } else {
            System.out.println(">> ¡Prueba Fallida!");
        }
    }
}

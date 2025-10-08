/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad1.proglineal;

/**
 *
 * @author josue
 */
public class SimplexTest {
     public static void main(String[] args) {
        double[][] tablaInicial = 
           {{ 1.0, -60.0, -30.0, -20.0, 0.0, 0.0, 0.0, 0.0, 0.0  },
                  { 0.0, 8.0, 6.0, 1.0, 1.0, 0.0, 0.0, 0.0, 48.0 },
                  { 0.0, 4.0, 2.0, 1.5, 0.0, 1.0, 0.0, 0.0, 20.0 },
                  { 0.0, 2.0, 1.5, 0.5, 0.0, 0.0, 1.0, 0.0, 8.0  },
                  { 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 5.0  }};
        Simplex simplex = new Simplex(tablaInicial);
        simplex.resolver();
    }
}

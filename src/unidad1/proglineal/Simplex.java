package unidad1.proglineal;

import java.text.DecimalFormat;

public class Simplex {
    private double[][] pl;

    public Simplex(double[][] tablaInicial) {
        this.pl = tablaInicial;
    }

   public void resolver() {
    int iteracion = 1;
    while (true) {
        System.out.println("Iteración #" + (iteracion++));
        print();
        System.out.println();

        // CAMBIO 1: Se toma la primera fila como función objetivo
        double[] funcionObjetivo = pl[0];
        numeroOpt opt = new numeroOpt(funcionObjetivo);
        int cPivote = opt.Resolver();

        if (cPivote == -1) {
            System.out.println("Finocidad");
            break;
        }

        int Restricciones = pl.length - 1;
        double[] colPivote = new double[Restricciones];
        double[] colSolucion = new double[Restricciones];

        for (int i = 0; i < Restricciones; i++) {
            colPivote[i] = pl[i + 1][cPivote];
            colSolucion[i] = pl[i + 1][pl[0].length - 1];
        }
        
        double[] div = new double[Restricciones];
        DivisionCrazy dc = new DivisionCrazy(colSolucion, colPivote, div);
        int filaPivoteRelativa = dc.resolver();

        if (filaPivoteRelativa == -1) {
            System.out.println("Se acabo chavos");
            return;
        }
        int filaPivote = filaPivoteRelativa + 1;
        GaussR gauss = new GaussR(filaPivote, cPivote, pl);
        gauss.pivote();
        System.out.println();
    }

    print();
}
    
    public void print() {
        DecimalFormat df = new DecimalFormat("0.0000");
        for (double[] fila : pl) {
            for (double valor : fila) {
                System.out.print(String.format("%11s", df.format(valor)));
            }
            System.out.println();
        }
    }
}
 
package unidad1.proglineal;
 /*
*ITESS-TICS 20225 Estructura y Organización de Datos
*Agosto Dicimebre 2025
*Docente:Francisco Javier Montecillo Puente
*Descripción:Numero 
*Programador: Josué Trinidad Nigoa Nieto
*Fecha:05/10/2025
*compile and run
*javac arreglos02_ContainsDuplicate.java
*java Arreglos02_ContainsDuplicate.java
 */
public class numeroOpt {
    private double []arreglo;

    public numeroOpt(double[] arreglo){
        this.arreglo= arreglo;
    }
    public int Resolver (){
        //inicializar el valor minimo al elemento 0
        double min=arreglo[0];
        int idx=0;
        //recorrer el arreglo
        for (int i = 1; i < arreglo.length; i++) {
 //comparar con el valor mas pequeño e intercambiar
 if(arreglo[i]< min){
     min=arreglo[i];
     idx=i;
            }
}
 if(min<0){
     return idx;
 } else {
 return -1;
 }
        }
     
        public void print(){
            for (int i = 0; i < arreglo.length; i++) {
                System.out.println(arreglo[i]+"");
                
            }
        }
            //si el valor es negativo regresarlo
            
            //si el valor es positivo regresar -1
       
    } 
    


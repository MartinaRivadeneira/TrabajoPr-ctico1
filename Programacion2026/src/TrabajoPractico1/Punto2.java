
package TrabajoPractico1;

import java.util.Scanner;
public class Punto2 {
    public static void main(String[]args){
        Scanner teclado = new Scanner(System.in);
        //Ingresar notas
        System.out.println("Ingrese la primera nota:  ");
        double nota1= teclado.nextDouble();
        System.out.println("Ingrese la segunda nota:  ");
        double nota2= teclado.nextDouble();
        System.out.println("Ingrese la tercera nota:  ");
        double nota3= teclado.nextDouble();
        
        //Calcular promedio
        double promedio = (nota1 + nota2 + nota3) / 3;
        System.out.println("El promedio final es:  " + promedio);
        
        if (promedio>=8){
            System.out.println("El alumno promociona.");
           
        }
        else{
            System.out.println("El alumno no promociona");
        }
        teclado.close();
    }
    
}


package TrabajoPractico1;
import java.util.Scanner;

public class Punto3 {
     public static void main(String[]args){
        Scanner teclado = new Scanner(System.in);
        //Se le pide al usuario ingresar un número dentro de un rango entre 1 y 99
        System.out.println("Ingrese un número entre 1 y 99:  ");
        int numero = teclado.nextInt();
        
        if (numero >=1 && numero <=9){
            System.out.println("El número ingresado tiene un solo dígito.");
            
        }
        else if (numero >=10 && numero <=99){
            System.out.println("El número ingresado tiene dos digitos");
            
        }
        else{
            System.out.println("El número ingresado está fuera del rango.");
        }
        teclado.close();
     }
        
    
}

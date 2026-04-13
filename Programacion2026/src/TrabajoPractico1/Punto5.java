
package TrabajoPractico1;

import java.util.Scanner;

public class Punto5 {
    public static void main(String[]args){
       Scanner teclado = new Scanner(System.in);
        //Pedir las coordenadas tanto en x como en y
        System.out.println("Ingrese el valor de x: ");
        int x = teclado.nextInt();
        System.out.println("Ingrese el valor de y: ");
        int y = teclado.nextInt();
        
        if(x > 0 && y > 0){
            System.out.println("El punto está en el primer cuadrante");
        
        }
        else if (x < 0 && y > 0){
            System.out.println("El punto está en el segundo cuadrante");
            
        }
        else if (x < 0 && y < 0){
            System.out.println("El punto está en el tercer cuadrante");
            
        }
        else if (x > 0 && y < 0){
            System.out.println("El punto está en el cuarto cuadrante");
            
        }
        else{
            System.out.println("El punto no se encuentra en ningún cuadrante");
            
        }
        teclado.close();
    }
}

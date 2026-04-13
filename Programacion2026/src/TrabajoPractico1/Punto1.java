
package TrabajoPractico1;
import java.util.Scanner;
public class Punto1 {
    public static void main(String[]args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese la nota: ");
        int nota = teclado.nextInt();
        
        if (nota<4){
            System.out.println("Desaprobado");
            
        }
        else if (nota==10){
            System.out.println("Sobresaliente");
        }
        else{
            System.out.println("Aprobado");
        }
        teclado.close();
        }
    }
    


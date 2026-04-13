
package TrabajoPractico1;
import java.util.Scanner;
public class Punto4 {
    public static void main(String[]args){
        Scanner teclado = new Scanner(System.in);
        //Se solicita una fecha 
        System.out.println("Ingrese el día: ");
        int dia = teclado.nextInt();
        System.out.println("Ingrese el mes: ");
        int mes = teclado.nextInt();
        System.out.println("Ingrese el año: ");
        int año = teclado.nextInt();
        
        //Determinar el trimestre anual al que pertenece la fecha
        
        if (mes>= 1 && mes<= 3){
            System.out.println("La fecha ingresada pertenece al primer trimestre anual");
        }
        else if (mes>=4 && mes<=6){
            System.out.println("La fecha ingresada pertenece al segundo trimestre anual");
        }
        else if (mes>=7 && mes<=9){
            System.out.println("La fecha ingresada pertenece al tercer trimestre anual");
        }
        else if (mes>=10 && mes<=12){
            System.out.println("La fecha ingresada pertenece al cuarto trimestre anual");
        }
        else{
            System.out.println("El mes ingresado es inválido");

        }
        teclado.close();
    }
        
    
}


package TrabajoPractico1;
import java.util.Scanner;
public class Punto6 {
    public static void main(String[]args){
    Scanner teclado = new Scanner(System.in);
    
    int cantidadTriangulos;
    int contadorEquilateros = 0;
    int contadorIsosceles = 0;
    int contadorEscalenos = 0;
    
    System.out.println("Ingrese la cantidad de triangulos: ");
    cantidadTriangulos = teclado.nextInt();
    
    for (int contador = 1; contador <= cantidadTriangulos; contador++){
        System.out.println("\nTriangulo " + contador);
        System.out.println("Ingrese lado1: ");
        int lado1 = teclado.nextInt();
        System.out.println("Ingrese lado2: ");
        int lado2 = teclado.nextInt();
        System.out.println("Ingrese lado3: ");
        int lado3 = teclado.nextInt();
        
        
        if (lado1 == lado2 && lado2 == lado3){
            System.out.println("El triangulo es equilatero.");
            contadorEquilateros++;
            
        }
        else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3){
            System.out.println("El triangulo es Isósceles");
            contadorIsosceles++;
           
        }
        else{
            System.out.println("Es escaleno");
            contadorEscalenos++;
        }
        
        System.out.println("\nCantidad de equilateros: " + contadorEquilateros);
        System.out.println("\nCantidad de isósceles: " + contadorIsosceles);
        System.out.println("\nCantidad de escalenos: " + contadorEscalenos);
        
        
        if (contadorEquilateros <= contadorIsosceles && contadorEquilateros <= contadorEscalenos){
            System.out.println("El tipo con menor cantidad el equilatero");
            
        }
        else if (contadorIsosceles <= contadorEquilateros && contadorIsosceles <= contadorEscalenos){
            System.out.println("El tipo con menor cantidad el isosceles");
        
    }
        else{
            System.out.println("El tipo con menor cantidad el escaleno");
        }
    teclado.close();
    }  
}}

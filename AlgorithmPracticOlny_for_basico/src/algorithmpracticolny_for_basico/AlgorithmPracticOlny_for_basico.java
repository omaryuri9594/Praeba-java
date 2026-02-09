
package algorithmpracticolny_for_basico;

import java.util.Scanner;

public class AlgorithmPracticOlny_for_basico {

   
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
    /*    int cont; 
        for(cont = 0; cont <=10; cont ++ ){
            System.out.println("Bucle for controlado por contador "+ cont);

        }
*/
    
    // Dado un programa que dado por teclado un limite numerico por teclado (por ejempo 100)
    // muestre por pantalla todos los numeros hasta ese limite (empezando por 1)
    
    int num;
    int i;
        System.out.println("Ingrese un numero");
        num = teclado.nextInt();
        
        for (i = 0; i <= num; i ++  ){
            System.out.println("loading "+ i);
            
        }
        
        
    }
    
}

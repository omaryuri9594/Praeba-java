
package algoritmopractic_while_finsh_key_word;

import java.util.ArrayList;
import java.util.Scanner;

public class AlgoritmoPractic_While_Finsh_Key_Word {

   /*Realizar un programa que muestre en pantalla palabras que sean ingresadas por teclado hasta que se
    ingrese la palabra 'exit'
    */
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();
       String palabra = "";
        //System.out.println("Ingrese: nombres");
       //palabra = teclado.nextLine();
       while (!palabra.equalsIgnoreCase("Exit")  ){
           System.out.println("Ingrese  nombres\n");
           System.out.println("para funalizar programa escribra (Exit)");
 palabra = teclado.nextLine();
 if(palabra.equalsIgnoreCase("exit")){
 break;
 }
 
   nombres.add(palabra);// Esto guara los valores De entrada de  datos en la tecla
       }
        System.out.println("Estos son los nombre ingresado "+ nombres);
        
        
    }
    
}

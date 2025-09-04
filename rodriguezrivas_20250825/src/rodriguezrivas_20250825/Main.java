/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rodriguezrivas_20250825;

/**
 *
 * @author sarar
 */

import java.util.Scanner; //paquete, subpaquete, clase

public class Main {

    /**
     * @param args the command line arguments
     */
    
    
    public static void main(String[] args) {
        // TODO code application logic here
        
           //invocar void
    ingresar_datos();
    
    }
    
    public static void ingresar_datos(){ // void = escritura no devolvera datos, puede hacer print dentro del metodo
        //inicializacion del scanner
        Scanner scanner = new Scanner(System.in);
                //Declaracion var a utilizar
        int[] edades = new int[10]; //asigna memoria ram, valor por defecto en int es 0, double, decimal, float 0.0, string null{} para valores definidos
        int suma = 0;
        int total_pares = 0;
        int total_impares = 0;
        
        //mensaje al usuario
        System.out.println("Ingrese "+edades.length+" edades");
        //se recorre arreglo
        for(int i = 0; i < edades.length; i++){ // para en 10 porque empieza desde 0
            System.out.println("Edad "+i+": "); //solicita ingreso de valor
            edades[i] = scanner.nextInt(); // lee y asigna valor y var de posicion
            suma+= edades[i]; // para calcular la edad promedio y sumar las edades
            
            //establecer si es par o impar
           if((edades[i] % 2) == 0){
               //es par
               total_pares++;
           }
           else{
               //es impar
               total_impares++;
           }
       }
        // promedio de las edades
       double promedio = (double)suma/edades.length;
        
       
       //se imprime la salida
       System.out.println("Usted ha ingresado: "+edades.length+" edades");
       System.out.println("El promedio de las edades ingresadas es: "+promedio);
       System.out.println("Ingreso: "+total_pares+ " edades pares y " +total_impares+ " edades impares");
       
       //se cierra el scanner ya que no habra mas lecturas
       scanner.close();
        
    }
   
    
}

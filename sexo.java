import java.util.Scanner;

public class sexo {
    
    // Autor: mateo lander bustamante rosales
    // Este codigo sirve para identificar si una persona debe hacer servicio militar
    public static void main (String[]args) {

         Scanner Sc = new Scanner(System.in);
        System.out.println("ingresa tu sexo como H O M");
        char g = Sc.next().charAt(0);
        System.out.println("ingresa tu edad");
        int edad = Sc.nextInt();
        char h, m ;


        // aqui definimos las condiciones que nos ayudan a saber si una persona debe hacer servicio militar o no debe
// agregamos equals para comparar cadenas de texto
       if (g == 'h' && edad >= 18) 
        { System.out.println("debes hacer servicio "); }

        else  { 
            System.out.println("no debes hacer servicio militar");
        }

  
        }
    }
    

    
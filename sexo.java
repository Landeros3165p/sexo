import java.util.Scanner;

public class sexo {
    
    // Autor: mateo lander bustamante rosales
    // Este codigo sirve para identificar si una persona debe hacer servicio militar
    public static void main (String[]args) {

         Scanner Sc = new Scanner(System.in);
        System.out.println("ingresa tu sexo");
        String Gn = Sc.nextLine();
        System.out.println("ingresa tu edad");
        int edad = Sc.nextInt();

        // aqui definimos las condiciones que nos ayudan a saber si una persona debe hacer servicio militar o no debe
// agregamos equals para comparar cadenas de texto
       if (Gn .equals("hombre") && edad >= 18) 
        { System.out.println("debes hacer servicio "); }

        else  { 
            System.out.println("no debes hacer servicio militar");
        }

  
        }
    }
    

    
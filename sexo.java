import java.util.Scanner;

public class sexo {
    
    public static void main (String[]args) {

         Scanner Sc = new Scanner(System.in);
        System.out.println("ingresa tu sexo");
        String Gn = Sc.nextLine();
        System.out.println("ingresa tu edad");
        int edad = Sc.nextInt();


       if (Gn .equals("hombre") && edad >= 18) 
        { System.out.println("debes hacer servicio "); }

        else  { 
            System.out.println("no debes hacer servicio militar");
        }


     

       
        }
    }
    

    
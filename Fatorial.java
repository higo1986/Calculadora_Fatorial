import java.util.Scanner;

public class Fatorial {
    
    public static void main(String[] args) {

       System.out.println(fatorial(3));
    }   

    public static double fatorial(int numero){
         //uso de recursão

        if(numero == 0  || numero == 1){
            return 1;
        } else {
            return numero * fatorial(numero - 1);
        
        }


        }

    }







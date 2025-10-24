
import java.util.Random;
public class Ej4_random {
    
    public static void main(String[] args) {
        
        Random randomNum = new Random();

        System.out.println("20 numeros aleatorios del 0 al 10");
        
        
        for(int i = 0; i<20; i++){

        i = randomNum.nextInt();
        System.out.print(i+", ");

        }



    }
}

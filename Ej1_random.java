
import java.util.Random;

public class Ej1_random {
    

    public static void main(String[] args) {

        Random randomNum = new Random();

        int suma_dados = 0;




        int dado1 = randomNum.nextInt(3);
        int dado2 = randomNum.nextInt(3);
        int dado3 = randomNum.nextInt(3);

        suma_dados = dado1 +dado2 + dado3;

        System.out.println("Han salido el "+(dado1+1)+", el "+(dado2+1)+" y el "+(dado3+1));
        System.out.println("La suma de los tres es "+(suma_dados+3));


    }

}

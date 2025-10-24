
import java.util.Random;

public class ejemplo_aleatorio4 {
	
	public static void main (String[] args) {
		
		Random randomNum = new Random();
		
		
		boolean verdaderoFalso = randomNum.nextBoolean();
		
		System.out.println("el valor del boolean es: "+verdaderoFalso);
		
		
		int dado = randomNum.nextInt(6);
		
		System.out.println("el valor del entero es: "+(dado+1));
		
	}
}


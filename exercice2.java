package tp1;
import java.util.Scanner ;

public class exercice2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Entrez le premier nombre : ");
		double a = input.nextDouble();

		System.out.print("Entrez le deuxième nombre : ");
		double b = input.nextDouble();

	
		double somme = a + b;

		   
		System.out.println("La somme de " + a + " et " + b + " est : " + somme);


		 input.close();
		    
		

	}

}

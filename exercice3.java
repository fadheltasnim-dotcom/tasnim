package tp1;
import java.util.Scanner;

public class exercice3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Entrez votre nom : ");
        String name = input.nextLine();

        System.out.print("Entrez le premier nombre entier : ");
        int a = input.nextInt();

        System.out.print("Entrez le deuxième nombre entier : ");
        int b = input.nextInt();

        System.out.print("Entrez le troisième nombre entier : ");
        int c = input.nextInt();

        int somme = a + b + c;
        int produit = a * b * c;
        double moyenne = (a + b + c) / 3.0;

        System.out.println(name + " : La somme des trois nombres est " + somme);
        System.out.println(name + " : Le produit des trois nombres est " + produit);
        System.out.println(name + " : La moyenne des trois nombres est " + moyenne);

        input.close();
    }
}

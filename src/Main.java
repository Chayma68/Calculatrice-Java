//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice=0;
        Calculator calculator = new Calculator();
        while(choice != 5) {
            System.out.println("choisir quelle opération vous voulez exécuter: Entrer le nombre correspondant !");
            System.out.println("1- Addition");
            System.out.println("2- Soustraction");
            System.out.println("3- Multiplication");
            System.out.println("4- Division");
            System.out.println("5- Quitter");

            System.out.println("Votre choix");
            choice = readIntInRange(sc, 1, 5);
            switch (choice) {
                case 1: {
                    double[] nombres = readNumbers(sc);
                    System.out.println("le resultat est : " + calculator.somme(nombres));
                    break;
                }
                case 2: {
                    double[] nombres = readNumbers(sc);
                    System.out.println("le resultat est : " + calculator.soustraction(nombres));
                    break;
                }
                case 3: {
                    double[] nombres = readNumbers(sc);
                    System.out.println("le resultat est : " + calculator.multiplication(nombres));
                    break;
                }
                case 4: {
                    double a, b;
                    System.out.println("Entrer le premier nombre : ");
                     a =  sc.nextDouble();
                    System.out.println("Entrer le deuxième nombre : ");
                     b =  sc.nextDouble();
                    System.out.println("le resultat est : " + calculator.division(a,b));
                    break;
                }
                case 5:
                    break;

            }
        }

    }
    public static double[] readNumbers(Scanner sc) {
        System.out.print("Combien de nombres voulez-vous entrer ? ");
        int n = sc.nextInt();
        double[] numbers = new double[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = readDouble(sc, "Entrer le nombre " + (i + 1) + " : ");
        }

        return numbers;
    }
    public static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            try {
                System.out.print("> ");
                int v = sc.nextInt();
                if (v < min || v > max) {
                    System.out.println("⚠️ Entrez un entier entre " + min + " et " + max + ".");
                    continue;
                }
                return v;
            } catch (java.util.InputMismatchException e) {
                System.out.println("⚠️ Entrez un entier valide.");
                sc.nextLine(); // vider le buffer
            }
        }
    }

    public static double readDouble(Scanner sc, String label) {
        while (true) {
            try {
                System.out.print(label);
                return sc.nextDouble();
            } catch (java.util.InputMismatchException e) {
                System.out.println("⚠️ Entrez un nombre valide.");
                sc.nextLine(); // vider le buffer
            }
        }
    }
}
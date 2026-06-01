import java.util.Scanner;

public class Es3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci il lato 1 del rettangolo:");
        double lato1 = Double.parseDouble(scanner.nextLine());
        System.out.println("Inserisci il lato 2 del rettangolo:");
        double lato2 = Double.parseDouble(scanner.nextLine());
        System.out.println("Perimetro rettangolo: " + perimetroRettangolo(lato1, lato2));

        System.out.println("Inserisci un numero intero:");
        int numero = Integer.parseInt(scanner.nextLine());
        System.out.println("Risultato pariDispari: " + pariDispari(numero));

        System.out.println("Inserisci la base del triangolo:");
        double base = Double.parseDouble(scanner.nextLine());
        System.out.println("Inserisci l'altezza del triangolo:");
        double altezza = Double.parseDouble(scanner.nextLine());
        System.out.println("Area triangolo: " + areaTriangolo(base, altezza));

        scanner.close();
    }

    public static double perimetroRettangolo(double lato1, double lato2) {
        return 2 * (lato1 + lato2);
    }

    public static int pariDispari(int numero) {
        return (numero % 2 == 0) ? 0 : 1;
    }

    public static double areaTriangolo(double base, double altezza) {
        return (base * altezza) / 2;
    }
}

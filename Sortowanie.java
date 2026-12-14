import java.util.Scanner;
public class Sortowanie {
    private int[] liczby = new int[10];
    public void wczytajLiczby() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj 10 liczb calkowitych:");
        for (int i = 0; i < liczby.length; i++) {
            System.out.print("Liczba " + (i + 1) + ": ");
            liczby[i] = scanner.nextInt();
        }
    }
    public void sortuj() {
        for (int i = 0; i < liczby.length - 1; i++) {
            for (int j = 0; j < liczby.length - 1 - i; j++) {

                if (liczby[j] < liczby[j + 1]) {
                    int pomocnicza = liczby[j];
                    liczby[j] = liczby[j + 1];
                    liczby[j + 1] = pomocnicza;
                }
            }
        }
    }
    public void wyswietlLiczby() {
        System.out.println("Posortowane liczby malejaco:");

        for (int i = 0; i < liczby.length; i++) {
            System.out.print(liczby[i] + " ");
        }

        System.out.println();
    }
    public static void main(String[] args) {
        Sortowanie program = new Sortowanie();

        program.wczytajLiczby();
        program.sortuj();
        program.wyswietlLiczby();
    }
}

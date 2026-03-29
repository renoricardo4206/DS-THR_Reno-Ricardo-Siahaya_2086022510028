import java.util.Scanner;

public class Main_card {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== GIBEKKK'S MESSY CARD PILE ===");
        System.out.println("Masukkan Tumpukan Kartu Anda: ");
        String input = sc.nextLine();

        CardPile pile = new CardPile();
        pile.processInput(input);

        System.out.println("Hasil Kartu Yang Telah Tersortir:");
        pile.printResult();

        sc.close();
    }
}
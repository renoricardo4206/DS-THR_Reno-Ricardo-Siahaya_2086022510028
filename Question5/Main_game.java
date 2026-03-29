import java.util.Scanner;

public class Main_game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] lines = new String[5];

        System.out.println("=== GIBEKKK'S CARD GAME ===");
        System.out.println();

        System.out.print("Masukkan kartu Player 1: ");
        lines[0] = sc.nextLine().trim();

        System.out.print("Masukkan kartu Player 2: ");
        lines[1] = sc.nextLine().trim();

        System.out.print("Masukkan kartu Player 3: ");
        lines[2] = sc.nextLine().trim();

        System.out.print("Masukkan kartu Player 4: ");
        lines[3] = sc.nextLine().trim();

        System.out.print("Masukkan pemain pertama (1-4): ");
        lines[4] = sc.nextLine().trim();

        System.out.println();

        CardGame game = new CardGame();
        game.loadHands(lines);
        game.play();

        System.out.println("=== HASIL PERTANDINGAN ===");
        System.out.println("Pemenang: Player " + game.winner);
        System.out.println();
        System.out.println("Kartu di stack (terakhir ke pertama):");
        while (!game.gameStack.isEmpty()) {
            System.out.println(game.gameStack.pop());
        }

        sc.close();
    }
}
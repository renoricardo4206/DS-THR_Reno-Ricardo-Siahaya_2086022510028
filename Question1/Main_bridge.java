import java.util.Scanner;

public class Main_bridge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah Auror dan batas waktu (n T): ");
        int n = sc.nextInt();
        int T = sc.nextInt();

        int[] time = new int[n];
        int[] id = new int[n];

        System.out.print("Masukkan waktu tiap Auror: ");
        for (int i = 0; i < n; i++) {
            time[i] = sc.nextInt();
            id[i] = i + 1;
        }

        Bridge b = new Bridge();
        b.solve(n, T, time, id);
    }
}
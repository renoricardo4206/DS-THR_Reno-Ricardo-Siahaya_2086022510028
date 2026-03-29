import java.util.Scanner;

public class Main_roomkey {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah kunci (n)   : ");
        int n = Integer.parseInt(sc.nextLine().trim());

        RoomKeyPrayer rkp = new RoomKeyPrayer(n * 10 + 10);

        System.out.print("Kunci tersedia     : ");
        String[] kunciArr = sc.nextLine().trim().split("\\s+");
        for (String k : kunciArr) rkp.enqueue(Integer.parseInt(k));

        System.out.print("Peminjam & kunci   : ");
        String[] peminjam = sc.nextLine().trim().split("\\s+");

        System.out.print("Prioritas          : ");
        String[] pri = sc.nextLine().trim().split("\\s+");

        String[] nama    = new String[n];
        int[] kunciMinta = new int[n];
        int[] prioritas  = new int[n];

        for (int i = 0; i < n; i++) {
            nama[i]       = peminjam[i * 2];
            kunciMinta[i] = Integer.parseInt(peminjam[i * 2 + 1]);
            prioritas[i]  = Integer.parseInt(pri[i]);
        }

        rkp.urutkan(nama, kunciMinta, prioritas, n);

        System.out.println("\nOutput:");
        rkp.proses();

        sc.close();
    }
}
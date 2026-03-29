// Referensi kode dari Bryant
public class RoomKeyPrayer {

    private int[] kunci;
    private int tail;

    private String[] nama;
    private int[] kunciMinta;
    private int[] prioritas;
    private int top;

    public RoomKeyPrayer(int n) {
        kunci      = new int[n];
        tail       = 0;
        nama       = new String[n];
        kunciMinta = new int[n];
        prioritas  = new int[n];
        top        = -1;
    }

    public void enqueue(int k) {
        kunci[tail++] = k;
    }

    public boolean adaKunci(int k) {
        for (int i = 0; i < tail; i++) {
            if (kunci[i] == k) return true;
        }
        return false;
    }

    public void push(String n, int k, int p) {
        nama[++top]      = n;
        kunciMinta[top]  = k;
        prioritas[top]   = p;
    }

    public boolean stackKosong() {
        return top == -1;
    }

    public void urutkan(String[] arrNama, int[] arrKunci, int[] arrPrioritas, int n) {
        for (int i = 1; i < n; i++) {
            int tp    = arrPrioritas[i];
            int tk    = arrKunci[i];
            String tn = arrNama[i];
            int j = i - 1;
            while (j >= 0 && arrPrioritas[j] > tp) {
                arrPrioritas[j + 1] = arrPrioritas[j];
                arrKunci[j + 1]     = arrKunci[j];
                arrNama[j + 1]      = arrNama[j];
                j--;
            }
            arrPrioritas[j + 1] = tp;
            arrKunci[j + 1]     = tk;
            arrNama[j + 1]      = tn;
        }
        for (int i = n - 1; i >= 0; i--) {
            push(arrNama[i], arrKunci[i], arrPrioritas[i]);
        }
    }

    public void proses() {
        String[] hasilNama  = new String[top + 1];
        int[] hasilKunci    = new int[top + 1];
        int count = 0;

        while (!stackKosong()) {
            String n = nama[top];
            int k    = kunciMinta[top];
            top--;
            if (adaKunci(k)) {
                hasilNama[count]  = n;
                hasilKunci[count] = k;
                count++;
            }
        }

        for (int i = 1; i < count; i++) {
            String tn = hasilNama[i];
            int tk    = hasilKunci[i];
            int j = i - 1;
            while (j >= 0 && hasilKunci[j] < tk) {
                hasilNama[j + 1]  = hasilNama[j];
                hasilKunci[j + 1] = hasilKunci[j];
                j--;
            }
            hasilNama[j + 1]  = tn;
            hasilKunci[j + 1] = tk;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(hasilNama[i] + " | " + hasilKunci[i]);
        }
    }
}
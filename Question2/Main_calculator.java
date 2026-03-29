import java.util.Scanner;

public class Main_calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen (n): ");
        int n = Integer.parseInt(sc.nextLine().trim());

        ConfusingCalculator calc = new ConfusingCalculator(n * 10 + 10);

        System.out.print("Masukkan grup Stack  : ");
        String[] group1 = sc.nextLine().trim().split("\\s+");
        for (String token : group1) calc.stackPush(token);

        System.out.print("Masukkan grup Queue  : ");
        String[] group2 = sc.nextLine().trim().split("\\s+");
        for (String token : group2) calc.queueEnqueue(token);

        int result = calc.calculate();
        System.out.println("\nOutput: " + result);

        sc.close();
    }
}
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

//Referensi kode dari Bryant
public class Bridge {
    public void solve(int n, int T, int[] time, int[] id) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (time[i] > time[j]) {
                    int t = time[i]; time[i] = time[j]; time[j] = t;
                    int temp = id[i]; id[i] = id[j]; id[j] = temp;
                }
            }
        }

        int totalTime = 0;
        Queue<String> actions = new ArrayDeque<>();
        boolean[] onRight = new boolean[n];
        int left = n;
        boolean timeUp = false;

        while (left > 3 && !timeUp) {
            int costA = time[0] + time[0] + time[left - 2] + time[left - 1];
            int costB = time[1] + time[0] + time[left - 1] + time[1];

            if (costB <= costA) {
                actions.add(id[0] + " " + id[1] + " ->");
                totalTime += time[1];
                onRight[0] = true; onRight[1] = true;

                if (totalTime >= T) { timeUp = true; break; }
                actions.add(id[0] + " <-");
                totalTime += time[0];
                onRight[0] = false;

                actions.add(id[left - 2] + " " + id[left - 1] + " ->");
                totalTime += time[left - 1];
                onRight[left - 2] = true; onRight[left - 1] = true;

                if (totalTime >= T) { timeUp = true; break; }
                actions.add(id[1] + " <-");
                totalTime += time[1];
                onRight[1] = false;

            } else {
                actions.add(id[0] + " " + id[left - 1] + " ->");
                totalTime += time[left - 1];
                onRight[0] = true; onRight[left - 1] = true;

                if (totalTime >= T) { timeUp = true; break; }
                actions.add(id[0] + " <-");
                totalTime += time[0];
                onRight[0] = false;

                actions.add(id[0] + " " + id[left - 2] + " ->");
                totalTime += time[left - 2];
                onRight[0] = true; onRight[left - 2] = true;

                if (totalTime >= T) { timeUp = true; break; }
                actions.add(id[0] + " <-");
                totalTime += time[0];
                onRight[0] = false;
            }
            left -= 2;
        }

        if (!timeUp) {
            if (left == 3) {
                actions.add(id[0] + " " + id[1] + " ->");
                totalTime += time[1];
                onRight[0] = true; onRight[1] = true;

                if (totalTime < T) {
                    actions.add(id[0] + " <-");
                    totalTime += time[0];
                    onRight[0] = false;

                    actions.add(id[0] + " " + id[2] + " ->");
                    totalTime += time[2];
                    onRight[0] = true; onRight[2] = true;
                } else {
                    timeUp = true;
                }
            } else if (left == 2) {
                actions.add(id[0] + " " + id[1] + " ->");
                totalTime += time[1];
                onRight[0] = true; onRight[1] = true;
                if (totalTime >= T) timeUp = true;
            } else if (left == 1) {
                actions.add(id[0] + " ->");
                totalTime += time[0];
                onRight[0] = true;
                if (totalTime >= T) timeUp = true;
            }
        }

        System.out.println("\n=== Hasil Penyeberangan ===");
        while (!actions.isEmpty()) {
            System.out.println(actions.poll());
        }

        Stack<Integer> nonSurvivors = new Stack<>();
        for (int i = n - 1; i >= 0; i--) {
            if (!onRight[i]) {
                nonSurvivors.push(id[i]);
            }
        }

        if (!nonSurvivors.isEmpty()) {
            System.out.print("Non-survivors: [");
            boolean first = true;
            while (!nonSurvivors.isEmpty()) {
                if (!first) System.out.print(",");
                System.out.print(nonSurvivors.pop());
                first = false;
            }
            System.out.println("]");
        }
    }

    private void print(Queue<String> actions) {
        while (!actions.isEmpty()) {
            System.out.println(actions.poll());
        }
    }

    private void printNonSurvivors(int[] id, int count) {
        System.out.print("Non-survivors: [");
        for (int i = 0; i < count; i++) {
            System.out.print(id[i]);
            if (i != count - 1) System.out.print(",");
        }
        System.out.println("]");
    }
}


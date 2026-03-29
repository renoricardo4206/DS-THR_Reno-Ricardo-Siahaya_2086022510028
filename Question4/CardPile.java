// Referensi kode dari Bryant
import java.util.Stack;

public class CardPile {
    private Stack<Stack<String>> allStacks;

    public CardPile() {
        allStacks = new Stack<>();
    }

    private boolean stackContains(Stack<String> stack, String card) {
        Stack<String> temp = new Stack<>();
        boolean found = false;
        while (!stack.isEmpty()) {
            String top = stack.pop();
            temp.push(top);
            if (top.equals(card)) found = true;
        }
        while (!temp.isEmpty()) stack.push(temp.pop());
        return found;
    }

    private Stack<String> findOldestStackWithout(String card) {
        Stack<Stack<String>> temp = new Stack<>();
        Stack<String> result = null;

        while (!allStacks.isEmpty()) temp.push(allStacks.pop());

        while (!temp.isEmpty()) {
            Stack<String> s = temp.pop();
            allStacks.push(s);
            if (!stackContains(s, card) && result == null) result = s;
        }

        return result;
    }

    public void processInput(String input) {
        String[] tokens = input.trim().split("\\s+");

        for (String card : tokens) {
            Stack<String> target = findOldestStackWithout(card);
            if (target == null) {
                Stack<String> newStack = new Stack<>();
                newStack.push(card);
                allStacks.push(newStack);
            } else {
                target.push(card);
            }
        }
    }

    public void printResult() {
        Stack<Stack<String>> temp = new Stack<>();
        while (!allStacks.isEmpty()) temp.push(allStacks.pop());

        while (!temp.isEmpty()) {
            Stack<String> s = temp.pop();
            allStacks.push(s);

            Stack<String> rev = new Stack<>();
            while (!s.isEmpty()) rev.push(s.pop());

            boolean first = true;
            while (!rev.isEmpty()) {
                String card = rev.pop();
                s.push(card);
                if (!first) System.out.print(" ");
                System.out.print(card);
                first = false;
            }
            System.out.println();
        }
    }
}
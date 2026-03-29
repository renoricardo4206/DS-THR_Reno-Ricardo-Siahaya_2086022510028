// Referensi kode dari Bryant
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class CardGame {
    Queue<String> player1 = new ArrayDeque<>();
    Queue<String> player2 = new ArrayDeque<>();
    Queue<String> player3 = new ArrayDeque<>();
    Queue<String> player4 = new ArrayDeque<>();
    Stack<String> gameStack = new Stack<>();
    int firstPlayer;
    int winner = -1;

    private int getValue(String card) {
        return Integer.parseInt(card.split(",")[0]);
    }

    private int getCategory(String card) {
        return Integer.parseInt(card.split(",")[1]);
    }

    private Queue<String> getHand(int player) {
        if (player == 0) return player1;
        if (player == 1) return player2;
        if (player == 2) return player3;
        return player4;
    }

    public void loadHands(String[] lines) {
        for (String c : lines[0].split(" ")) player1.add(c.trim());
        for (String c : lines[1].split(" ")) player2.add(c.trim());
        for (String c : lines[2].split(" ")) player3.add(c.trim());
        for (String c : lines[3].split(" ")) player4.add(c.trim());
        firstPlayer = Integer.parseInt(lines[4].trim()) - 1;
    }

    private String findSmallestCard(int player) {
        String best = null;
        for (String card : getHand(player)) {
            if (best == null) {
                best = card;
            } else if (getCategory(card) < getCategory(best)) {
                best = card;
            } else if (getCategory(card) == getCategory(best) 
                && getValue(card) < getValue(best)) {
                best = card;
            }
        }
        return best;
    }

    private String findPlayableCard(int player) {
        if (gameStack.isEmpty()) return null;
        String top = gameStack.peek();
        int topCat = getCategory(top);
        int topVal = getValue(top);
        String best = null;
        for (String card : getHand(player)) {
            if (getCategory(card) == topCat && getValue(card) > topVal) {
                if (best == null || getValue(card) < getValue(best)) {
                    best = card;
                }
            }
        }
        return best;
    }

    private void removeCard(int player, String card) {
        Queue<String> hand = getHand(player);
        Queue<String> temp = new ArrayDeque<>();
        boolean removed = false;
        while (!hand.isEmpty()) {
            String c = hand.poll();
            if (!removed && c.equals(card)) {
                removed = true;
            } else {
                temp.add(c);
            }
        }
        while (!temp.isEmpty()) hand.add(temp.poll());
    }

    public void play() {
        int lastPlayed = firstPlayer;

        String firstCard = findSmallestCard(lastPlayed);
        gameStack.push(firstCard);
        removeCard(lastPlayed, firstCard);

        if (getHand(lastPlayed).isEmpty()) {
            winner = lastPlayed + 1;
            return;
        }

        while (winner == -1) {
            boolean anyonePlayed = false;

            for (int i = 1; i <= 3; i++) {
                int current = (lastPlayed + i) % 4;
                String playable = findPlayableCard(current);

                if (playable != null) {
                    gameStack.push(playable);
                    removeCard(current, playable);
                    lastPlayed = current;
                    anyonePlayed = true;

                    if (getHand(current).isEmpty()) {
                        winner = current + 1;
                        return;
                    }
                    break; 
                }
            }

            if (!anyonePlayed) {
                String newCard = findSmallestCard(lastPlayed);
                gameStack.push(newCard);
                removeCard(lastPlayed, newCard);

                if (getHand(lastPlayed).isEmpty()) {
                    winner = lastPlayed + 1;
                    return;
                }
            }
        }
    }

    public void printResult() {
        System.out.println(winner);
        while (!gameStack.isEmpty()) {
            System.out.println(gameStack.pop());
        }
    }
}
package craps;
import java.util.*;
public class Baccarat {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LinkedList<String> deck = new LinkedList<>();

    public static int play(int chips) {
        if (chips < 10) {
            System.out.println("Not enough chips to play Baccarat.");
            return chips;
        }

        System.out.print("Bet on: (player / banker / tie): ");
        String bet = scanner.nextLine().toLowerCase();

        initializeDeck();
        Collections.shuffle(deck);

        List<String> playerHand = new ArrayList<>();
        List<String> bankerHand = new ArrayList<>();

        playerHand.add(deck.removeFirst());
        bankerHand.add(deck.removeFirst());
        playerHand.add(deck.removeFirst());
        bankerHand.add(deck.removeFirst());

        int playerScore = score(playerHand);
        int bankerScore = score(bankerHand);

        System.out.println("Player: " + playerHand + " = " + playerScore);
        System.out.println("Banker: " + bankerHand + " = " + bankerScore);

        String winner = (playerScore > bankerScore) ? "player"
                       : (bankerScore > playerScore) ? "banker" : "tie";

        if (bet.equals(winner)) {
            int payout = switch (winner) {
                case "player" -> 10;
                case "banker" -> 9;
                case "tie" -> 80;
                default -> 0;
            };
            System.out.println("✅ You won! Payout: " + payout + " chips.");
            return chips + payout;
        } else {
            System.out.println("❌ You lost. -10 chips.");
            return chips - 10;
        }
    }

    private static int score(List<String> hand) {
        Map<String, Integer> values = Map.ofEntries(
            Map.entry("A", 1), Map.entry("2", 2), Map.entry("3", 3),
            Map.entry("4", 4), Map.entry("5", 5), Map.entry("6", 6),
            Map.entry("7", 7), Map.entry("8", 8), Map.entry("9", 9),
            Map.entry("10", 0), Map.entry("J", 0), Map.entry("Q", 0), Map.entry("K", 0)
        );
        int total = 0;
        for (String card : hand) {
            String rank = card.replaceAll("[^A-Z0-9]", "");
            total += values.getOrDefault(rank, 0);
        }
        return total % 10;
    }

    private static void initializeDeck() {
        deck.clear();
        String[] suits = {"♠", "♥", "♦", "♣"};
        String[] ranks = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};
        for (String suit : suits)
            for (String rank : ranks)
                deck.add(rank + suit);
    }
}

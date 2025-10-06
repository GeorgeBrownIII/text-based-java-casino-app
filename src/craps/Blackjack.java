package craps;
import java.util.*;

public class Blackjack {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LinkedList<String> deck = new LinkedList<>();

    public static int play(int chips) {
        if (chips < 10) {
            System.out.println("Not enough chips to play Blackjack.");
            return chips;
        }

        initializeDeck();
        Collections.shuffle(deck);

        List<String> playerHand = new ArrayList<>();
        List<String> dealerHand = new ArrayList<>();

        playerHand.add(deck.removeFirst());
        dealerHand.add(deck.removeFirst());
        playerHand.add(deck.removeFirst());
        dealerHand.add(deck.removeFirst());

        System.out.println("Your hand: " + playerHand);
        System.out.println("Dealer shows: " + dealerHand.get(0));

        while (true) {
            int total = total(playerHand);
            System.out.println("Your total: " + total);

            if (total > 21) {
                System.out.println("💥 Busted! You lose 10 chips.");
                return chips - 10;
            }

            System.out.print("Hit or Stand? (h/s): ");
            String action = scanner.nextLine();
            if (action.equalsIgnoreCase("h")) {
            	String card = deck.removeFirst();
                playerHand.add(card);
                System.out.println("You drew: "+card);
            } else {
                break;
            }
        }

        while (total(dealerHand) < 17) {
            dealerHand.add(deck.removeFirst());
        }

        int playerTotal = total(playerHand);
        int dealerTotal = total(dealerHand);
        System.out.println("Dealer's hand: " + dealerHand + " = " + dealerTotal);

        if (dealerTotal > 21 || playerTotal > dealerTotal) {
            System.out.println("✅ You win 10 chips!");
            return chips + 10;
        }
        
        else if (dealerTotal == playerTotal) {
            System.out.println("🤝 Push. Chips unchanged.");
            return chips;
        } else {
            System.out.println("❌ Dealer wins. You lose 10 chips.");
            return chips - 10;
        }
    }

    private static int total(List<String> hand) {
        int total = 0;
        int aces = 0;
        for (String card : hand) {
            String rank = card.replaceAll("[^A-Z0-9]", ""); // remove suit
            switch (rank) {
                case "A" -> { total += 11; aces++; }
                case "K", "Q", "J" -> total += 10;
                default -> total += Integer.parseInt(rank);
            }
        }
        while (total > 21 && aces-- > 0) total -= 10;
        return total;
    }

    private static void initializeDeck() {
        deck.clear();
        String[] suits = {"♠", "♥", "♦", "♣"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        for (String suit : suits)
            for (String rank : ranks)
                deck.add(rank + suit);
    }
}

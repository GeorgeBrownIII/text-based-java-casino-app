package craps;
import java.util.*;

public class Casinogame {
	static Scanner scanner = new Scanner(System.in);
	static int playerChips =500;
	static List<HistoryEntry> balanceHistory = new ArrayList<>();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		balanceHistory.add(new HistoryEntry(playerChips));
		
		
		
		while(true) {
			System.out.println("Welcome to the java casino.");
			System.out.println("Chips "+ playerChips);
			System.out.println("1. Blackjack");
			System.out.println("2. Craps");
			System.out.println("3. Slot Machine");
			System.out.println("4.Baccarat");
			System.out.println("5. exit");
			System.out.print("Choose a game: ");
			int choice = Integer.parseInt(scanner.nextLine());
			
			
			
			switch (choice) {
			case 1-> playerChips = playAndTrack(Blackjack::play, playerChips);
			case 2-> playerChips = playAndTrack(Craps::play,playerChips);
			case 3-> playerChips = playAndTrack(Slotmachine::play,playerChips);
			case 4-> playerChips = playAndTrack(Baccarat::play,playerChips);
			case 5-> printHistory();
			case 6-> {
				System.out.println("Thanks for playing!");
				printHistory();
				return;
				
				}
			default -> System.out.println("Invalid choice!");
			}	
		}

	}

	private static int playAndTrack(IntUnaryOperator game, int chips) {
        int newChips = game.applyAsInt(chips);
        balanceHistory.add(new HistoryEntry(newChips));
        return newChips;
    }

    private static void printHistory() {
        System.out.println("\n📜 Balance History with Timestamps:");
        for (int i = 0; i < balanceHistory.size(); i++) {
            String label = (i == 0) ? "Start" : "After Game " + i;
            System.out.printf("%-15s: %s\n", label, balanceHistory.get(i));
        }
    }

    interface IntUnaryOperator {
        int applyAsInt(int value);
    }
}

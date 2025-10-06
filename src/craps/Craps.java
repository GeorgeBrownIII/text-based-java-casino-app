package craps;
import java.util.*;


public class Craps {
    private static final Random rand = new Random();
    private static final Scanner scanner = new Scanner(System.in);
    private static final Stack<Integer> rollHistory = new Stack<>();

    public static int play(int chips) {
        if (chips < 10) {
            System.out.println("Not enough chips to play Craps.");
            return chips;
        }

        System.out.println("Press ENTER to roll...");
        scanner.nextLine();
        int roll = rollDice();
        rollHistory.push(roll);

        if (roll == 7 || roll == 11) {
            System.out.println("Natural! You win 10 chips!");
            return chips + 10;
        } else if (roll == 2 || roll == 3 || roll == 12) {
            System.out.println("Craps! You lose 10 chips.");
            return chips - 10;
        } else {
            int point = roll;
            System.out.println("Point is set to " + point);
            while (true) {
                System.out.println("Press ENTER to roll again...");
                scanner.nextLine();
                roll = rollDice();
                rollHistory.push(roll);
                if (roll == point) {
                    System.out.println("You hit the point! You win 10 chips!");
                    return chips + 10;
                } else if (roll == 7) {
                    System.out.println("Rolled a 7. You lose 10 chips.");
                    return chips - 10;
                }
            }
        }
    }


	private static int rollDice() {
int die1= rand.nextInt(6)+1;
int die2= rand.nextInt(6)+1;
int sum = die1+die2;
System.out.println("Die 1: "+die1 +",Die2: " +die2 + " = "+ sum);
return sum;

}
}
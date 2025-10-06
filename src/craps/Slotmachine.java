package craps;
import java.util.*;

public class Slotmachine {
	 private static final Random rand = new Random();
	    private static final String[] symbols = {"🍒", "🍋", "🔔", "💎", "7️77"};
	    
	    public static  int play(int chips) {
	    	if(chips<5) {
	    		System.out.println("Not enough chips to play the slot machine.");
	    		return chips;
	    	}
	    	
	    	System.out.println("Spinning...");
	    	List<String> result = new ArrayList<>();
	    	for (int i =0; i<3; i++) {
	    		result.add(symbols[rand.nextInt(symbols.length)]);
	    		
	    	}
	    	
	    	System.out.println("Result: " + result);
	    	
	    	Map<String, Integer> countMap = new HashMap<>();
	    	for (String sym: result) {
	    		countMap.put(sym, countMap.getOrDefault(sym, 0)+1);
	    	}
	    	
	    	if(countMap.containsValue(3)) {
	    		System.out.println("JACKPOT! You win 50 chips");
	    		return chips +50;
	    	} else if (countMap.containsValue(2)) {
	    		System.out.println("Nice you win 10 chips");
	    		return chips+10;
	    	} else {
	    		System.out.println("No match you lose 5 chips.");
	    		return chips-5;
	    		
	    	}	
	    }
}

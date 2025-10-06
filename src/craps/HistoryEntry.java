package craps;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistoryEntry {
	private final int balance;
	private final LocalDateTime timestamp;
	
	public HistoryEntry(int balance){
		this.balance = balance;
		this.timestamp = LocalDateTime.now();
	}
	
	public int getBalance() {
return balance;
	}
	 public String getFormattedTimestamp() {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	        return timestamp.format(formatter);
	    }

	    @Override
	    public String toString() {
	        return String.format("%s → %d chips", getFormattedTimestamp(), balance);
	    }

}

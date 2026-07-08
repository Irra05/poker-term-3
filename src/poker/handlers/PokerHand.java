package poker.handlers;

public record PokerHand(PokerHandName handName, int primaryCardNumber, int[] kickerNumbers) {

	// TODO
	public static PokerHand ofHandCode(int handCode) {
		return null;
	}
	
	// TODO
	public int getHandCode() {
		return 0;
	}
}

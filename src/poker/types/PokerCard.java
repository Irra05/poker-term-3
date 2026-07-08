package poker.types;

import common.types.Card;
import common.types.Suit;

public record PokerCard(int number, Suit suit) implements Card {

	public PokerCard {
		if(number < 1 || number > 13)
			throw new IllegalArgumentException("number field must be in the range [1, 13]. "
					+ "Found: " + number);
	}
	
	@Override
	public int getNumber() {
		return number;
	}

	@Override
	public Suit getSuit() {
		return suit;
	}

	/**
	 * <p>Returns 12 if number = 1 (ace).</p>
	 * <p>Returns number - 2 otherways (not ace): 2 to 13 -> 0 to 11.</p>
	 */
	@Override
	public int getValue() {
		return (number + 11) % 13;
	}
	
	public String toString() {
		String suitEmoji;
		switch(suit) {
		case SPADES: 
			suitEmoji = "♠️";
			break;
		case CLUBS:
			suitEmoji = "♣️";
			break;
		case DIAMONDS:
			suitEmoji = "♦️";
			break;
		case HEARTS:
			suitEmoji = "♥️";
		
		default: throw new RuntimeException("How did you reach here???");
		}
		return "" + number + " " + suitEmoji;
	}

}

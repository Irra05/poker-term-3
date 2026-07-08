package poker.types;

import java.util.Objects;

import common.types.Card;
import common.types.Suit;

public record PokerCard(int number, Suit suit) implements Card, Comparable<PokerCard> {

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
	
	@Override
	public int hashCode() {
		return Objects.hash(number, suit);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PokerCard other = (PokerCard) obj;
		return number == other.number && suit == other.suit;
	}

	@Override
	public int compareTo(PokerCard other) {
		if(this.number != other.number)
			return this.number - other.number;
		else
			return this.suit.compareTo(other.suit);
	}

}

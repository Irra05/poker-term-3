package poker.handlers;

import java.util.Arrays;
import java.util.SortedSet;
import java.util.TreeSet;

import poker.types.PokerCard;

public class CardsHandler {
	
	private SortedSet<PokerCard> cards = new TreeSet<PokerCard>();
	
	public CardsHandler(PokerCard[] hand) {
		if(hand.length != 2)
			throw new IllegalArgumentException("Expected 2 cards. Found: " + hand.length);
		
		cards.addAll(Arrays.asList(hand));
	}
	
	public void addTableCard(PokerCard newCard) {
		cards.add(newCard);
	}
	
	public void addTableCards(PokerCard[] newCards) {
		cards.addAll(Arrays.asList(newCards));
	}
	
	// TODO
	public int getHandCode() {
		return 0;
	}
	
	// TODO
	public PokerHand getHand() {
		return null;
	}
}

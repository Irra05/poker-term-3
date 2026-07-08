package poker.handlers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import poker.types.PokerCard;

public class CardsHandler {
	
	private List<PokerCard> cards = new ArrayList<PokerCard>();
	
	public CardsHandler(PokerCard[] hand) {
		if(hand.length != 2)
			throw new IllegalArgumentException("Expected 2 cards. Found: " + hand.length);
		
		cards.add(hand[0]);
		cards.add(hand[1]);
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

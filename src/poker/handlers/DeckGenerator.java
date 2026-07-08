package poker.handlers;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import common.types.Suit;
import poker.types.PokerCard;

public class DeckGenerator {
	
	public static List<PokerCard> generateDeck(int numberOfDecks) {
		if(numberOfDecks < 1) 
			throw new IllegalArgumentException("numberOfDecks field must contain a value greater or equal to 1. "
					+ "Found: " + numberOfDecks);
		
		List<PokerCard> deck = new LinkedList<PokerCard>();
		
		for(; numberOfDecks > 0; numberOfDecks--) {
			// Spades suit:
			for(int cardNumber = 1; cardNumber <= 13; cardNumber++) 
				deck.addLast(new PokerCard(cardNumber, Suit.SPADES));
			
			// Clubs suit:
			for(int cardNumber = 1; cardNumber <= 13; cardNumber++) 
				deck.addLast(new PokerCard(cardNumber, Suit.CLUBS));
						
			// Diamonds suit:
			for(int cardNumber = 1; cardNumber <= 13; cardNumber++) 
				deck.addLast(new PokerCard(cardNumber, Suit.DIAMONDS));
			
			// Hearts suit:
			for(int cardNumber = 1; cardNumber <= 13; cardNumber++) 
				deck.addLast(new PokerCard(cardNumber, Suit.HEARTS));
		}
		
		Collections.shuffle(deck);
		return deck;
	}
}

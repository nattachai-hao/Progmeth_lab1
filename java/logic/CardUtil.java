package logic;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
public class CardUtil {
	
	public static boolean isExistsInList(UnitCard card, ArrayList<UnitCard> list) {
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i).equals(card)) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean isExistsInList(UnitDeck deck, ArrayList<UnitDeck> list) {
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i).equals(deck)) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean cardExistsInDeckList(ArrayList<UnitDeck> deckList, UnitCard cardToTest) {
		for(int i = 0; i < deckList.size(); i++) {
			if(deckList.get(i).existsInDeck(cardToTest)) return true;
		}
		return false;
	}
	
	public static ArrayList<UnitCard> getCardsFromFile(String filename){
		try {
			ArrayList<UnitCard> cardsFromFile = new ArrayList<UnitCard>();
			InputStream inputStream = CardUtil.class.getClassLoader().getResourceAsStream(filename);
			if (inputStream == null) {
				System.out.println("Cannot find file!");
				return null;
			}

			Scanner myReader = new Scanner(inputStream);

			while (myReader.hasNextLine()) {
				String line = myReader.nextLine();
				ArrayList<String> keep = new ArrayList<>();
				String word = "";
				for(int i = 0; i < line.length(); i++) {
					if(line.charAt(i) == ',') {
						keep.add(word);
						word = "";
						continue;
					}
					word = word + line.charAt(i);
					if(i == line.length()-1) {
						keep.add(word);
					}
				}
				String cardName = keep.get(0), flavorText = keep.get(4);
				int bloodCost = Integer.parseInt(keep.get(1)), power = Integer.parseInt(keep.get(2)), health = Integer.parseInt(keep.get(3));
				UnitCard newCard = new UnitCard(cardName,bloodCost,power,health,flavorText);
				cardsFromFile.add(newCard);
			}

		} catch (NumberFormatException e) {
			System.out.println("File contains string with incorrect format!");
		}
		return null;
	}

	public static void printCardList(ArrayList<UnitCard> cardList, boolean verbose) {
		
		for(int i = 0; i < cardList.size(); i++) {
			System.out.println(i + ") " + cardList.get(i));
			if(verbose) {
				System.out.println("Blood Cost: " + cardList.get(i).getBloodCost());
				System.out.println(cardList.get(i).getFlavorText());
				if(i < cardList.size()-1) System.out.println("-----");
			}
		}
	}
	
	public static void printDeck(UnitDeck ud) {
		
		if(ud.getCardsInDeck().size() == 0) {
			System.out.println("EMPTY DECK");
		}else {
			for(CardCounter cc : ud.getCardsInDeck()) {
				System.out.println(cc);
			}
		}
		
		System.out.println("Total Cards: " + ud.cardCount());
	}
	
	public static void printDeckList(ArrayList<UnitDeck> deckList) {
		
		
		for(int i = 0; i < deckList.size(); i++) {
			System.out.println(i + ") " + deckList.get(i).getDeckName());
			printDeck(deckList.get(i));
			if(i < deckList.size()-1) System.out.println("-----");
		}
	}
}

package persistence;

import domain.Card;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DataContainer implements Serializable
{
  private static final long serialVersionUID = 1L;

  List<Card> cards = new ArrayList<>();

  public DataContainer() {}

  public void addCard(Card card) {cards.add(card);}

  public List<Card> getCards() {return new ArrayList<>(cards);}

  public void deleteCard(Card card) {cards.remove(card);}
}

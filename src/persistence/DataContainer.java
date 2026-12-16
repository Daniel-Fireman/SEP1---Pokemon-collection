package persistence;

import domain.Card;
import domain.Filter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DataContainer implements Serializable
{
  List<Card> cards = new ArrayList<>();
  Filter filter;

  public DataContainer() {}

  public void setFilter(Filter filter) {
    this.filter = filter;
  }

  public void addCard(Card card) {cards.add(card);}

  public List<Card> getCards() {return cards;}

  public void deleteCard(Card card) {cards.remove(card);}
}

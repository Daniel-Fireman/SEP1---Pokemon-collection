package persistence;

import domain.Card;
import domain.Filter;

import java.util.List;

public interface DataManager
{
  void addCard(Card card);
  Card getCard(int id);
  void deleteCard(int id);
  List<Card> getAllCards();
  void setFilter(Filter filter);
  Filter getFilter();
}

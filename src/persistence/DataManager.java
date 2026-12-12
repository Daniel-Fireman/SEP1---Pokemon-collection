package persistence;

import domain.Card;

import java.util.List;

public interface DataManager
{
  void addCard(Card card);
  Card getCard(int id);
  List<Card> getAllCards();
}

package domain;

import java.util.ArrayList;
import java.util.List;

public class Collection
{
  private int collectionId;
  private String name;
  private final List<Card> cards;

  public Collection(int collectionId, String name)
  {
    this.collectionId = collectionId;
    this.name = name;
    this.cards = new ArrayList<>();
  }

  public int getCollectionId() {return collectionId;}
  public String getName() {return name;}

  public void addCard(Card card)
  {
    if (card == null)
    {
      throw new IllegalArgumentException("Card cannot be null");
    }
    if (card.getCardId() > 0)
    {
      for (Card existingCard : cards)
      {
        if (existingCard.getCardId() == card.getCardId())
        {
          throw new IllegalArgumentException("A card with this ID already exists");
        }
      }
    }

    cards.add(card);
  }

  public void removeCard(Card card)
  {
    cards.remove(card);
  }

  public List<Card> getCardList()
  {
    return new ArrayList<>(cards);
  }

  public int getCardCount()
  {
    return cards.size();
  }

  public List<Card> filterCards(Filter filter)
  {
    if (filter == null)
    {
      throw new IllegalArgumentException("Filter cannot be null");
    }

    List<Card> matchingCards = new ArrayList<>();
    for (Card card : cards)
    {
      if (filter.matches(card))
      {
        matchingCards.add(card);
      }
    }
    return matchingCards;
  }
}

package domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CollectionTest
{
  @Test
  void addsRemovesAndCountsCards()
  {
    Collection collection = new Collection(1, "My cards");
    Card card = new Card(1, "Pikachu", "001", "Base Set", "Electric", "Common");

    collection.addCard(card);
    assertEquals(1, collection.getCardCount());
    assertEquals(List.of(card), collection.getCardList());

    collection.removeCard(card);
    assertEquals(0, collection.getCardCount());
  }

  @Test
  void rejectsDuplicatePositiveCardIds()
  {
    Collection collection = new Collection(1, "My cards");
    collection.addCard(new Card(1, "Pikachu", "001", "Base Set", "Electric", "Common"));

    assertThrows(IllegalArgumentException.class, () -> collection.addCard(
        new Card(1, "Raichu", "002", "Base Set", "Electric", "Rare")));
  }

  @Test
  void filtersCaseInsensitivePartialValues()
  {
    Collection collection = new Collection(1, "My cards");
    Card pikachu = new Card(1, "Pikachu", "001", "Base Set", "Electric", "Common");
    collection.addCard(pikachu);
    collection.addCard(new Card(2, "Charizard", "002", "Base Set", "Fire", "Rare"));

    Filter filter = new Filter();
    filter.setName("CHU");

    assertEquals(List.of(pikachu), collection.filterCards(filter));
  }
}

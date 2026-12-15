package persistence;

import domain.Card;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileDataManagerTest
{
  @TempDir
  Path temporaryDirectory;

  @Test
  void startsEmptyAndPersistsCards()
  {
    Path dataFile = temporaryDirectory.resolve("cards.bin");
    FileDataManager manager = new FileDataManager(dataFile);

    assertTrue(manager.getAllCards().isEmpty());

    Card card = new Card("Pikachu", "001", "Base Set", "Electric", "Common");
    manager.addCard(card);

    assertEquals(1, card.getCardId());
    assertEquals("Pikachu", manager.getCard(1).getName());
  }

  @Test
  void deletesCards()
  {
    FileDataManager manager = new FileDataManager(temporaryDirectory.resolve("cards.bin"));
    manager.addCard(new Card("Pikachu", "001", "Base Set", "Electric", "Common"));

    manager.deleteCard(1);

    assertTrue(manager.getAllCards().isEmpty());
  }
}

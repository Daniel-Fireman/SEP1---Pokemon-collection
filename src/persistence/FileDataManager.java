package persistence;

import domain.Card;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileDataManager implements DataManager
{
  private final Path dataFile;

  public FileDataManager()
  {
    this(Path.of("data.bin"));
  }

  public FileDataManager(Path dataFile)
  {
    if (dataFile == null)
    {
      throw new IllegalArgumentException("Data file cannot be null");
    }
    this.dataFile = dataFile;
  }

  private void saveData(DataContainer data)
  {
    try
    {
      Path parent = dataFile.toAbsolutePath().getParent();
      if (parent != null)
      {
        Files.createDirectories(parent);
      }
      try (ObjectOutputStream outputStream = new ObjectOutputStream(
          Files.newOutputStream(dataFile)))
      {
        outputStream.writeObject(data);
      }
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Could not save card data", e);
    }
  }

  private DataContainer readData()
  {
    if (!Files.exists(dataFile))
    {
      return new DataContainer();
    }

    try (ObjectInputStream inputStream = new ObjectInputStream(
        Files.newInputStream(dataFile)))
    {
      return (DataContainer) inputStream.readObject();
    }
    catch (IOException e)
    {
      throw new IllegalStateException("Could not read card data", e);
    }
    catch (ClassNotFoundException e)
    {
      throw new RuntimeException(e);
    }
  }

  @Override public void addCard(Card card)
  {
    if (card == null)
    {
      throw new IllegalArgumentException("Card cannot be null");
    }

    DataContainer data = readData();
    int highestId = 0;
    List<Card> cards = data.getCards();
    for (Card existingCard : cards)
    {
      if (existingCard.getCardId() > highestId)
      {
        highestId = existingCard.getCardId();
      }
    }
    card.setCardId(highestId + 1);
    data.addCard(card);
    saveData(data);
  }

  @Override public Card getCard(int id)
  {
    for (Card c : readData().getCards())
    {
      if (c.getCardId() == id)
      {
        return c;
      }
    }
    throw new IllegalArgumentException("Card with id " + id + " not found");
  }

  @Override public void deleteCard(int id)
  {
    DataContainer returnObject = readData();

    for (Card c : returnObject.getCards())
    {
      if (c.getCardId() == id)
      {
        returnObject.deleteCard(c);
        saveData(returnObject);
        return;
      }
    }
    throw new IllegalArgumentException("Card with given ID was not found");
  }

  @Override public List<Card> getAllCards()
  {
    return readData().getCards();
  }
}

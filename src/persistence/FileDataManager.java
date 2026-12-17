package persistence;

import domain.Card;
import domain.Filter;

import java.io.*;
import java.util.List;

public class FileDataManager implements DataManager
{
  public FileDataManager() {
    if (readData() == null) {
      saveData(new DataContainer());
    }
  }

  private void saveData(DataContainer data)
  {
    try (ObjectOutputStream outputStream = new ObjectOutputStream(
        new FileOutputStream("data.bin")))
    {
      outputStream.writeObject(data);
    }
    catch (IOException e)
    {
      System.out.println("Error: " + e.getMessage());
    }
  }

  private DataContainer readData()
  {
    try (ObjectInputStream inputStream = new ObjectInputStream(
        new FileInputStream("data.bin")))
    {
      return (DataContainer) inputStream.readObject();
    }
    catch (IOException e)
    {
      System.out.println("Error: " + e.getMessage());
    }
    catch (ClassNotFoundException e)
    {
      throw new RuntimeException(e);
    }
    return null;
  }

  @Override public void addCard(Card card)
  {
    int highestId = 0;
    DataContainer returnObject;
    if (readData() == null)
    {
      returnObject = new DataContainer();
    }
    else
    {
      returnObject = readData();
      for (Card c : this.getAllCards())
      {
        if (c.getCardId() > highestId)
        {
          highestId = c.getCardId();
        }
      }
    }
    card.setCardId(highestId + 1);
    returnObject.addCard(card);
    saveData(returnObject);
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

  public void setFilter(Filter filter) {
    DataContainer dataContainer = readData();
    if (dataContainer != null) {
      dataContainer.setFilter(filter);
      saveData(dataContainer);
    }
  }

  public Filter getFilter() {
    DataContainer dataContainer = readData();
    if (dataContainer != null) {
      return dataContainer.filter;
    }
    return null;
  }
}

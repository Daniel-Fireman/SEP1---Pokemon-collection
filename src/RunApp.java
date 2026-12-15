import domain.Card;
import domain.Filter;

import java.util.List;
import java.util.Scanner;

public class RunApp
{
  public static void main(String[] args)
  {
    domain.Collection collection = new domain.Collection(1, "My Pokémon Collection");

    Scanner scanner = new Scanner(System.in);
    int nextCardId = 1;

    System.out.println("Welcome to " + collection.getName() + "!");

    boolean running = true;
    while (running)
    {
      printMenu();
      String choice = scanner.nextLine().trim();

      switch (choice)
      {
        case "1":
          Card card = readCard(scanner, nextCardId++);
          collection.addCard(card);
          System.out.println("Card added.");
          break;
        case "2":
          printCards(collection.getCardList());
          break;
        case "3":
          Filter filter = readFilter(scanner);
          printCards(collection.filterCards(filter));
          break;
        case "4":
          System.out.println("Total cards: " + collection.getCardCount());
          break;
        case "0":
          running = false;
          break;
        default:
          System.out.println("Please choose one of the listed options.");
      }
    }

    scanner.close();
    System.out.println("Goodbye!");
  }

  private static void printMenu()
  {
    System.out.println();
    System.out.println("1. Add card");
    System.out.println("2. Show all cards");
    System.out.println("3. Filter cards");
    System.out.println("4. Show card count");
    System.out.println("0. Exit");
    System.out.print("Choose an option: ");
  }

  private static Card readCard(Scanner scanner, int cardId)
  {
    System.out.println();
    System.out.println("Enter card details:");
    System.out.print("Name: ");
    String name = scanner.nextLine();
    System.out.print("Number: ");
    String number = scanner.nextLine();
    System.out.print("Series: ");
    String series = scanner.nextLine();
    System.out.print("Type: ");
    String type = scanner.nextLine();
    System.out.print("Rarity: ");
    String rarity = scanner.nextLine();

    Card card = new Card(name, number, series, type, rarity);
    card.setCardId(cardId);
    return card;
  }

  private static Filter readFilter(Scanner scanner)
  {
    Filter filter = new Filter();
    System.out.println();
    System.out.println("Leave a field empty to ignore it.");
    System.out.print("Name: ");
    filter.setName(scanner.nextLine());
    System.out.print("Series: ");
    filter.setSeries(scanner.nextLine());
    System.out.print("Type: ");
    filter.setType(scanner.nextLine());
    System.out.print("Rarity: ");
    filter.setRarity(scanner.nextLine());
    return filter;
  }

  private static void printCards(List<Card> cards)
  {
    if (cards.isEmpty())
    {
      System.out.println("No cards found.");
      return;
    }

    System.out.println();
    for (Card card : cards)
    {
      System.out.println(card.getCardId() + ": " + card.getName()
          + " (#" + card.getNumber() + ") - " + card.getSeries()
          + ", " + card.getType() + ", " + card.getRarity());
    }
  }
}

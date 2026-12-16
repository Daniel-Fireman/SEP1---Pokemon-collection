package domain;

import java.io.Serializable;
import java.util.List;

public class Card implements Serializable
{
  private static final long serialVersionUID = 1L;

  public static final List<String> TYPES = List.of(
      "Grass",
      "Fire",
      "Water",
      "Electric",
      "Normal",
      "Fighting",
      "Psychic",
      "Darkness",
      "Metal",
      "Fairy",
      "Dragon",
      "Colorless"
  );

  public static final List<String> RARITIES = List.of(
      "Common",
      "Uncommon",
      "Rare",
      "Double Rare",
      "Ultra Rare",
      "Illustration Rare",
      "Special Illustration Rare",
      "Hyper Rare",
      "Shiny Rare",
      "Shiny Ultra Rare",
      "Mega Hyper Rare");

  private int cardId;
  private final String name;
  private final String number;
  private final String series;
  private final String type;
  private final String rarity;

  public Card(String name, String number, String series, String type, String rarity)
  {
    this.name = name;
    this.number = number;
    this.series = series;
    this.type = type;
    this.rarity = rarity;
  }

  public int getCardId() {return cardId;}
  public String getName() {return name;}
  public String getNumber() {return number;}
  public String getSeries() {return series;}
  public String getType() {return type;}
  public String getRarity() {return rarity;}

  public void setCardId(int cardId) {this.cardId = cardId;}
}

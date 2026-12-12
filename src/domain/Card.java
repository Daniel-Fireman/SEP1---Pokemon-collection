package domain;

public class Card
{
  private int cardId;
  private String name;
  private int quantity;
  private String number;
  private String series;
  private String type;
  private String rarity;

  public Card(String name, String number, String series, String type, String rarity)
  {
    this.name = name;
    this.number = number;
    this.series = series;
    this.type = type;
    this.rarity = rarity;
  }

  public int getCardId() {return cardId;}
  public void setCardId(int cardId) {this.cardId = cardId;}
}

package domain;

import java.io.Serializable;
import java.util.Locale;

public class Filter implements Serializable
{
  private String name = "";
  private String type = "";
  private String series = "";
  private String rarity = "";

  public void setName(String name) {this.name = normalize(name);}
  public void setType(String type) {this.type = normalize(type);}
  public void setSeries(String series) {this.series = normalize(series);}
  public void setRarity(String rarity) {this.rarity = normalize(rarity);}

  public boolean matches(Card card)
  {
    if (card == null)
    {
      return false;
    }

    return matchesName(name, card.getName())
        && matchesName(series, card.getSeries())
        && matchesValue(type, card.getType())
        && matchesValue(rarity, card.getRarity());
  }

  private boolean matchesValue(String filterValue, String cardValue)
  {
    return filterValue.isEmpty()
        || (cardValue != null && cardValue.equalsIgnoreCase(filterValue));
  }

  private boolean matchesName(String filterValue, String cardValue)
  {
    return filterValue.isEmpty()
        || (cardValue != null
        && cardValue.toLowerCase(Locale.ROOT)
        .contains(filterValue.toLowerCase(Locale.ROOT)));
  }

  private String normalize(String value)
  {
    return value == null ? "" : value.trim();
  }
}

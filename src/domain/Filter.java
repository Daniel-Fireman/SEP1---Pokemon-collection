package domain;

public class Filter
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

    return matchesValue(name, card.getName())
        && matchesValue(type, card.getType())
        && matchesValue(series, card.getSeries())
        && matchesValue(rarity, card.getRarity());
  }

  public void clearFilters()
  {
    name = "";
    type = "";
    series = "";
    rarity = "";
  }

  private boolean matchesValue(String filterValue, String cardValue)
  {
    return filterValue.isEmpty()
        || (cardValue != null
            && cardValue.toLowerCase().contains(filterValue.toLowerCase()));
  }

  private String normalize(String value)
  {
    return value == null ? "" : value.trim();
  }
}

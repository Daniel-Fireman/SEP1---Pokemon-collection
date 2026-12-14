package presentation;

import domain.Card;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.util.function.Consumer;

public class CardItemController
{
  @FXML private Label nameLabel;
  @FXML private Label numberLabel;
  @FXML private Label seriesLabel;
  @FXML private Label typeLabel;
  @FXML private Label rarityLabel;

  private Card card;
  private Consumer<Card> onSelect = selected -> {
  };



  public void setCard(Card card)
  {
    this.card = card;
    nameLabel.setText(card.getName());
    numberLabel.setText("Number: " + card.getNumber());
    seriesLabel.setText("Series: " + card.getSeries());
    typeLabel.setText("Type: " + card.getType());
    rarityLabel.setText("Rarity: " + card.getRarity());
  }

  @FXML private void selectCard(MouseEvent event)
  {
    onSelect.accept(card);
  }

  public void setOnSelect(Consumer<Card> onSelect)
  {
    this.onSelect = onSelect;
  }
}

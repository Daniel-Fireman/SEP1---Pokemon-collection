package presentation;

import domain.Card;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

public class CardItemController
{
  @FXML private Label nameLabel;
  @FXML private Label numberLabel;
  @FXML private Label seriesLabel;
  @FXML private Label typeLabel;
  @FXML private Label rarityLabel;


    public void setCard(Card card)
    {
      nameLabel.setText(card.getName());
      numberLabel.setText("Number: " + card.getNumber());
      seriesLabel.setText("Series: " + card.getSeries());
      typeLabel.setText("Type: " + card.getType());
      rarityLabel.setText("Rarity: " + card.getRarity());
    }

  public void selectCard(MouseEvent mouseEvent)
  {

  }
}

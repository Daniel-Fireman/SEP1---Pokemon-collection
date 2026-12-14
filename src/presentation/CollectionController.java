package presentation;

import domain.Card;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;

public class CollectionController {

    @FXML private Label duplicateCount;
    @FXML private Label seriesCount;
    @FXML private Label totalCount;

    @FXML private Label detailName;
    @FXML private Label detailQuantity;
    @FXML private Label detailNumber;
    @FXML private Label detailSeries;
    @FXML private Label detailType;
    @FXML private Label detailRarity;

    @FXML private FlowPane cardGrid;

    public void addCards(List<Card> cards) throws IOException
    {
        cardGrid.getChildren().clear();

        for (Card card : cards)
        {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("CardItem.fxml"));
            VBox cardBox = loader.load();

            CardItemController itemController = loader.getController();
            itemController.setCard(card);

            cardGrid.getChildren().add(cardBox);
        }
    }

    public void selectCard(Card card) {
        detailName.setText(card.getName());
        detailNumber.setText("Number: " + card.getNumber());
        detailSeries.setText("Series: " + card.getSeries());
        detailType.setText("Type: " + card.getType());
        detailRarity.setText("Rarity: " + card.getRarity());
    }

    public void onAddCard(ActionEvent actionEvent) {
    }

    public void onDeleteCard(ActionEvent actionEvent) {
    }
}

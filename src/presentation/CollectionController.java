package presentation;

import domain.Card;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import persistence.DataManager;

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

    private Card selectedCard;

    private DataManager dataManager;

    public void setDataManager(DataManager dataManager) {
        this.dataManager = dataManager;
    }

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
            itemController.setOnSelect(this::selectCard);

            cardGrid.getChildren().add(cardBox);
        }
    }

    public void selectCard(Card card) {
        if (card == null) {
            this.selectedCard = null;
            detailName.setText("Vælg et kort");
            detailNumber.setText("Number: ");
            detailSeries.setText("Series: ");
            detailType.setText("Type: ");
            detailRarity.setText("Rarity: ");
            return;
        }
        this.selectedCard = card;
        detailName.setText(card.getName());
        detailNumber.setText("Number: " + card.getNumber());
        detailSeries.setText("Series: " + card.getSeries());
        detailType.setText("Type: " + card.getType());
        detailRarity.setText("Rarity: " + card.getRarity());
    }

    @FXML
    public void onAddCard(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("AddCardMenu.fxml")
            );
            Parent root = loader.load();

            AddCardController dialogController = loader.getController();
            dialogController.setOnSave(card -> {
                dataManager.addCard(card);
                try {
                    addCards(dataManager.getAllCards());
                } catch (IOException e) {
                    throw new RuntimeException("Could not refresh the card list", e);
                }
            });

            Stage dialog = new Stage();
            dialog.initOwner(((Node) event.getSource()).getScene().getWindow());
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.setTitle("Add card");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException("Could not open the add-card window", e);
        }
    }

    public void onDeleteCard(ActionEvent actionEvent) {
        dataManager.deleteCard(selectedCard.getCardId());
        try {
            addCards(dataManager.getAllCards());
            selectCard(null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

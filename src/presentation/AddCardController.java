package presentation;

import domain.Card;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import javafx.scene.control.TextField;
import java.util.function.Consumer;

public class AddCardController {
  @FXML private TextField nameInputField;
  @FXML private TextField numberInputField;
  @FXML private TextField seriesInputField;
  @FXML private ComboBox<String> typeInputField;
  @FXML private ComboBox<String> rarityInputField;

  private Consumer<Card> onSave;

  @FXML
  private void initialize() {
    rarityInputField.getItems().setAll(Card.RARITIES);
    typeInputField.getItems().setAll(Card.TYPES);
  }

  public void setOnSave(Consumer<Card> onSave) {
    this.onSave = onSave;
  }

  @FXML
  private void onConfirm() {
    if (nameInputField.getText().trim().isEmpty()) {
      Alert alert = new Alert(Alert.AlertType.ERROR);
      alert.setTitle("Missing name");
      alert.setHeaderText("Enter a name");
      alert.setContentText("Please provide the name for the card.");
      alert.showAndWait();
      return;
    }

    String number = numberInputField.getText().trim();
    if (!isValidCardNumber(number)) {
      Alert alert = new Alert(Alert.AlertType.ERROR);
      alert.setTitle("Invalid card number");
      alert.setHeaderText("Enter a whole number");
      alert.setContentText("Card number must contain digits only and fit within the supported integer range.");
      alert.showAndWait();
      return;
    }

    if (seriesInputField.getText().trim().isEmpty()) {
      Alert alert = new Alert(Alert.AlertType.ERROR);
      alert.setTitle("Missing series");
      alert.setHeaderText("Enter a series");
      alert.setContentText("Please provide the series for the card.");
      alert.showAndWait();
      return;
    }

    if (typeInputField.getValue() == null) {
      Alert alert = new Alert(Alert.AlertType.ERROR);
      alert.setTitle("Missing type");
      alert.setHeaderText("Select a type");
      alert.setContentText("Choose a type from the list.");
      alert.showAndWait();
      return;
    }

    if (rarityInputField.getValue() == null) {
      Alert alert = new Alert(Alert.AlertType.ERROR);
      alert.setTitle("Missing rarity");
      alert.setHeaderText("Select a rarity");
      alert.setContentText("Choose a rarity from the list.");
      alert.showAndWait();
      return;
    }

    Card card = new Card(
        nameInputField.getText().trim(),
        number,
        seriesInputField.getText().trim(),
        typeInputField.getSelectionModel().getSelectedItem(),
        rarityInputField.getValue()
    );
    onSave.accept(card);
    closeWindow();
  }

  private boolean isValidCardNumber(String number) {
    if (!number.matches("[0-9]+")) {
      return false;
    }
    try {
      Integer.parseInt(number);
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }

  @FXML
  private void onCancel() {
    closeWindow();
  }

  private void closeWindow() {
    ((Stage) nameInputField.getScene().getWindow()).close();
  }
}

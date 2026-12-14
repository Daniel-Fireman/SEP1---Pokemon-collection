package presentation;

import domain.Card;
import javafx.fxml.FXML;
import javafx.stage.Stage;

import javafx.scene.control.TextField;
import java.util.function.Consumer;

public class AddCardController {
  @FXML private TextField nameInputField;
  @FXML private TextField numberInputField;
  @FXML private TextField seriesInputField;
  @FXML private TextField typeInputField;
  @FXML private TextField rarityInputField;

  private Consumer<Card> onSave;

  public void setOnSave(Consumer<Card> onSave) {
    this.onSave = onSave;
  }

  @FXML
  private void onConfirm() {
    Card card = new Card(
        nameInputField.getText().trim(),
        numberInputField.getText().trim(),
        seriesInputField.getText().trim(),
        typeInputField.getText().trim(),
        rarityInputField.getText().trim()
    );
    onSave.accept(card);
    closeWindow();
  }

  @FXML
  private void onCancel() {
    closeWindow();
  }

  private void closeWindow() {
    ((Stage) nameInputField.getScene().getWindow()).close();
  }
}

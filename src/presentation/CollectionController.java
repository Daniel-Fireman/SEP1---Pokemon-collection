package presentation;

import domain.Card;
import domain.Filter;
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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CollectionController
{
  @FXML private Label duplicateCount;
  @FXML private Label seriesCount;
  @FXML private Label totalCount;
  @FXML private Label uniqueCount;

  @FXML private Label detailName;
  @FXML private Label detailNumber;
  @FXML private Label detailSeries;
  @FXML private Label detailType;
  @FXML private Label detailRarity;

  @FXML private TextField nameFilter;
  @FXML private TextField seriesFilter;
  @FXML private ComboBox<String> typeFilter;
  @FXML private ComboBox<String> rarityFilter;

  @FXML private ComboBox<String> sortBox;

  @FXML private FlowPane cardGrid;

  private Card selectedCard;

  private DataManager dataManager;

  public void setDataManager(DataManager dataManager)
  {
    this.dataManager = dataManager;
  }

  @FXML
  private void initialize()
  {
    sortBox.getItems().setAll("Name", "Number", "Series", "Type", "Rarity");
    sortBox.setValue("Name");

    typeFilter.getItems().setAll(" ", "Grass", "Fire", "Water", "Electric", "Normal", "Fighting", "Psychic", "Darkness", "Metal", "Fairy", "Dragon", "Colorless");
    rarityFilter.getItems().setAll(" ", "Common", "Uncommon", "Rare", "Double Rare", "Ultra Rare", "Illustration Rare", "Special Illustration Rare", "Hyper Rare", "Shiny Rare", "Shiny Ultra Rare", "Mega Hyper Rare");
  }

  public void updateData() throws IOException
  {
    updateCards();
    updateStats();
  }

  public void selectCard(Card card)
  {
    if (card == null)
    {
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

  @FXML public void onAddCard(ActionEvent event)
  {
    try
    {
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("AddCardMenu.fxml"));
      Parent root = loader.load();

      AddCardController dialogController = loader.getController();
      dialogController.setOnSave(card -> {
        dataManager.addCard(card);
        try
        {
          updateData();
        }
        catch (IOException e)
        {
          throw new RuntimeException("Could not refresh the card list", e);
        }
      });

      Stage dialog = new Stage();
      dialog.initOwner(((Node) event.getSource()).getScene().getWindow());
      dialog.initModality(Modality.WINDOW_MODAL);
      dialog.setTitle("Add card");
      dialog.setScene(new Scene(root));
      dialog.showAndWait();
    }
    catch (IOException e)
    {
      throw new RuntimeException("Could not open the add-card window", e);
    }
  }

  public void onDeleteCard()
  {

    try
    {
      if (selectedCard == null)
      {
        return;
      }

      dataManager.deleteCard(selectedCard.getCardId());
      updateData();
      selectCard(null);
    }
    catch (IOException e)
    {
      IO.println("Could not refresh the card list after deletion: " + e.getMessage());
    }
  }

  public void updateCards() throws IOException
  {
    List<Card> cards;
    List<Card> filteredCards;

    cards = dataManager.getAllCards();

    if (dataManager.getFilter() != null)
    {
      Filter filter = dataManager.getFilter();

      filteredCards = new ArrayList<>();

      for (Card card : cards)
      {
        if (filter.matches(card))
        {
          filteredCards.add(card);
        }
      }
    }
    else {
      filteredCards = cards;
      updateFilter();
    }

    switch (sortBox.getValue())
    {
      case "Name" -> filteredCards = filteredCards.stream().sorted(
              Comparator.comparing(Card::getName, String.CASE_INSENSITIVE_ORDER))
          .toList();
      case "Number" -> filteredCards = filteredCards.stream().sorted(
              Comparator.comparing(
                  (Card card) -> parseCardNumber(card.getNumber()),
                  Comparator.nullsLast(Comparator.naturalOrder())))
          .toList();
      case "Series" -> filteredCards = filteredCards.stream().sorted(
              Comparator.comparing(Card::getSeries))
          .toList();
      case "Type" -> filteredCards = filteredCards.stream().sorted(
              Comparator.comparing(Card::getType))
          .toList();
      case "Rarity" -> filteredCards = filteredCards.stream().sorted(
              Comparator.comparingInt((Card card) -> rarityOrder(card.getRarity()))
                  .thenComparing(Card::getName, String.CASE_INSENSITIVE_ORDER))
          .toList();
    }

    cardGrid.getChildren().clear();

    for (Card card : filteredCards)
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

  private static int rarityOrder(String rarity)
  {
    if (rarity != null)
    {
      for (int i = 0; i < Card.RARITIES.size(); i++)
      {
        if (Card.RARITIES.get(i).equalsIgnoreCase(rarity.trim()))
        {
          return i;
        }
      }
    }
    return Card.RARITIES.size();
  }

  private static Integer parseCardNumber(String number)
  {
    try
    {
      return Integer.valueOf(number);
    }
    catch (NumberFormatException e)
    {
      return null;
    }
  }

  public void updateStats()
  {
    List<Card> cards = dataManager.getAllCards();
    int total = cards.size();
    int unique = (int) cards.stream().map(Card::getName).distinct().count();
    int duplicates = cards.size() - unique;
    int series = (int) cards.stream().map(Card::getSeries).distinct().count();

    totalCount.setText(String.valueOf(total));
    duplicateCount.setText(String.valueOf(duplicates));
    uniqueCount.setText(String.valueOf(unique));
    seriesCount.setText(String.valueOf(series));
  }

  public void sortUpdate () {
    try
    {
      updateData();
    }
    catch (IOException e)
    {
      throw new RuntimeException("Could not refresh the card list", e);
    }
  }

  public void updateFilter () throws IOException
  {
    Filter filter = new Filter();

    if (nameFilter.getText().isEmpty()) {
      filter.setName("");
    } else {
      filter.setName(nameFilter.getText());
    }

    if (rarityFilter.getSelectionModel().getSelectedItem() == null || rarityFilter.getSelectionModel().getSelectedItem().isEmpty()) {
      filter.setRarity("");
    } else {
      filter.setRarity(rarityFilter.getSelectionModel().getSelectedItem());
    }

    if (seriesFilter.getText().isEmpty()) {
      filter.setSeries("");
    } else {
      filter.setSeries(seriesFilter.getText());
    }

    if (typeFilter.getSelectionModel().getSelectedItem() == null || typeFilter.getSelectionModel().getSelectedItem().isEmpty()) {
      filter.setType("");
    } else {
      filter.setType(typeFilter.getSelectionModel().getSelectedItem());
    }

    dataManager.setFilter(filter);
    updateData();
  }
}

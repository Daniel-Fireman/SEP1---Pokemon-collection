import domain.Card;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import persistence.FileDataManager;
import presentation.CollectionController;

import java.util.Arrays;
import java.util.List;

public class RunApp extends Application
{
  @Override
  public void start(Stage primaryStage) throws Exception
  {
    FileDataManager dataManager = new FileDataManager();


    /*Card sampleCard = new Card("Pikachu", "001", "Base Set", "Electric", "Common");
    Card sampleCard2 = new Card("Charizard", "002", "Base Set", "Fire", "Rare");
    Card sampleCard3 = new Card("Bulbasaur", "003", "Base Set", "Grass", "Common");
    Card sampleCard4 = new Card("Squirtle", "004", "Base Set", "Water", "Common");
    Card sampleCard5 = new Card("Jigglypuff", "005", "Base Set", "Normal", "Common");

    dataManager.addCard(sampleCard);
    dataManager.addCard(sampleCard2);
    dataManager.addCard(sampleCard3);
    dataManager.addCard(sampleCard4);
    dataManager.addCard(sampleCard5);*/


    FXMLLoader loader = new FXMLLoader(
        getClass().getResource("presentation/CollectionView.fxml")
    );
    Parent root = loader.load();

    CollectionController controller = loader.getController();
    controller.setDataManager(dataManager);
    controller.addCards(dataManager.getAllCards());

    Scene scene = new Scene(root);
    primaryStage.setScene(scene);
    primaryStage.show();
  }
}
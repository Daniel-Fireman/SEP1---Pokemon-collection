import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import persistence.FileDataManager;
import presentation.CollectionController;

public class RunApp extends Application
{
  @Override public void start(Stage primaryStage) throws Exception
  {
    FileDataManager dataManager = new FileDataManager();


    //dataManager.addCard(new domain.Card("Pikachu", "25", "Generation 1", "Electric", "Common"));

    //dataManager.addCard(new domain.Card("Bayleef", "153", "Generation 2", "Grass", "Uncommon"));

    //dataManager.addCard(new domain.Card("Charizard", "6", "Generation 1", "Fire", "Rare"));

    FXMLLoader loader = new FXMLLoader(
        getClass().getResource("presentation/CollectionView.fxml"));

    Parent root = loader.load();

    CollectionController controller = loader.getController();
    controller.setDataManager(dataManager);
    controller.updateData();

    Scene scene = new Scene(root);
    primaryStage.setScene(scene);
    primaryStage.show();
  }
}

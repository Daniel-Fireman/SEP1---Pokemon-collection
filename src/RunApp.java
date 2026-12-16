import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import persistence.FileDataManager;
import presentation.CollectionController;

public class RunApp extends Application
{
  @Override
  public void start(Stage primaryStage) throws Exception
  {
    // Cards are saved in data.bin in the folder where the program is started.
    FileDataManager dataManager = new FileDataManager();

    // FXML describes the screen. The controller connects the screen to the data manager.
    FXMLLoader loader = new FXMLLoader(
        getClass().getResource("presentation/CollectionView.fxml")
    );
    Parent root = loader.load();

    CollectionController controller = loader.getController();
    controller.setDataManager(dataManager);
    controller.updateData();

    Scene scene = new Scene(root);
    primaryStage.setScene(scene);
    primaryStage.show();
  }
}

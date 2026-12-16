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
    FileDataManager dataManager = new FileDataManager();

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

package user_interface_menu;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MainWindow extends Application {

	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("GUI Menu");

		BorderPane root = new BorderPane();

		MenuBar menuBar = new MenuBar();

		Menu menuOptions = new Menu("Options");

		// Menu items
		MenuItem dateTimeItem = new MenuItem("Show Date & Time");
		MenuItem saveFileItem = new MenuItem("Save to File");
		MenuItem colorChangeItem = new MenuItem("Change Background to Green");
		MenuItem exitItem = new MenuItem("Exit");
		
		Scene scene = new Scene(root, 400, 300);
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	
}

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.*;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			Scene scene = new Scene(root,800,800);
			for (int row = 0; row < 8; row ++){
			    for (int column = 0; column < 4; column ++) {
			    	Rectangle square = new Rectangle();
					square.setHeight(100);
					square.setWidth(100);
					square.setFill(Color.BLACK);
					square.setX(column * 100 * 2 + (100 * ((row+1) %2)));
					square.setY(row * 100);
					root.getChildren().add(square);
			    }
			}
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		
		Board board = new Board();
		board.drawBoard();
		
		launch(args);
	}
}



package mvctextview;

import javafx.application.Application;
import javafx.stage.Stage;

import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;

public class Driver extends Application{
    //Create an observer of RightTriangle rt.
    
    @Override
    public void start(Stage primaryStage) {
        RightTriangle tri = new RightTriangle(3.0,4.0);
        TextView textView = new TextView(tri);
        GraphicView graphicView = new GraphicView(tri);
        HBox root = new HBox(20, textView, graphicView);
        root.setStyle("-fx-padding: 20;");
        Scene scene = new Scene(root);
        primaryStage.setTitle("Right Triangle MVC");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

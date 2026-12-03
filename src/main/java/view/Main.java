package main.java.view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/login_form.fxml"));
        stage.setTitle("Suk Iyotak | Kasir Minuman");
        stage.setScene(new Scene(loader.load(), 440, 360));
        stage.setMinWidth(440);
        stage.setMinHeight(360);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}

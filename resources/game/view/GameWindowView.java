package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * ゲームウィンドウの表示
 */
public class GameWindowView extends Application {

    private static final int WIDTH = 1280;
    private static final int HEIGHT = 720;

    @Override
    public void start(Stage stage) {
        GamePanelView gamePanel = new GamePanelView(WIDTH, HEIGHT);
        Scene scene = new Scene(gamePanel.getRoot(), WIDTH, HEIGHT);

        scene.setOnKeyPressed(e -> gamePanel.onKeyPressed(e.getCode()));
        scene.setOnKeyReleased(e -> gamePanel.onKeyReleased(e.getCode()));

        stage.setTitle("TOKYONINE");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setOnCloseRequest(e -> gamePanel.stop());
        stage.show();

        gamePanel.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

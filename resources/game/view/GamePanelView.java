package view;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class GamePanelView {

    private final Canvas canvas;
    private final Pane root;
    private final UIRendererView uiRenderer;
    private AnimationTimer gameLoop;

    public GamePanelView(int width, int height) {
        canvas = new Canvas(width, height);
        root = new Pane(canvas);
        uiRenderer = new UIRendererView(canvas.getGraphicsContext2D(), width, height);
    }

    public Pane getRoot() {
        return root;
    }

    public void start() {
        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
                render();
            }
        };
        gameLoop.start();
    }

    public void stop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }

    public void onKeyPressed(KeyCode key) {
        // PlayerControllerに委譲予定
    }

    public void onKeyReleased(KeyCode key) {
        // PlayerControllerに委譲予定
    }

    private void update() {
        // GameEngineControllerに委譲予定
    }

    private void render() {
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // 背景（空）
        gc.setFill(Color.web("#87CEEB"));
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // 地面
        gc.setFill(Color.web("#5C4033"));
        gc.fillRect(0, canvas.getHeight() - 80, canvas.getWidth(), 80);

        // UI描画
        uiRenderer.render();
    }
}

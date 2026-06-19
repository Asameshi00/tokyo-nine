package view;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class UIRendererView {

    private final GraphicsContext gc;
    private final int screenWidth;
    private final int screenHeight;

    // ゲーム状態（後でModelから受け取る想定）
    private int stamina = 100;
    private int mental = 100;
    private int currentTimeSeconds = 8 * 3600 + 45 * 60; // 8:45:00スタート

    public UIRendererView(GraphicsContext gc, int screenWidth, int screenHeight) {
        this.gc = gc;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
    }

    public void update(int stamina, int mental, int currentTimeSeconds) {
        this.stamina = stamina;
        this.mental = mental;
        this.currentTimeSeconds = currentTimeSeconds;
    }

    public void render() {
        renderTimeDisplay();
        renderStaminaBar();
        renderMentalBar();
    }

    /* 現在時刻を画面中央上に表示 */
    private void renderTimeDisplay() {
        int hours = currentTimeSeconds / 3600;
        int minutes = (currentTimeSeconds % 3600) / 60;
        int seconds = currentTimeSeconds % 60;
        String timeText = String.format("%02d:%02d:%02d", hours, minutes, seconds);

        // タイムリミット（9:00）まで1分を切ったら赤くなる
        int limitSeconds = 9 * 3600;
        boolean isNearLimit = (limitSeconds - currentTimeSeconds) < 60;

        gc.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        gc.setFill(isNearLimit ? Color.RED : Color.WHITE);
        gc.fillText(timeText, screenWidth / 2.0 - 80, 55);
    }

    /* スタミナバー（左上） */
    private void renderStaminaBar() {
        double barWidth = 200;
        double barHeight = 18;
        double x = 20;
        double y = 30;

        gc.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        gc.setFill(Color.WHITE);
        gc.fillText("スタミナ", x, y - 4);

        gc.setFill(Color.DARKGRAY);
        gc.fillRect(x, y, barWidth, barHeight);

        gc.setFill(Color.LIMEGREEN);
        gc.fillRect(x, y, barWidth * stamina / 100.0, barHeight);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(1);
        gc.strokeRect(x, y, barWidth, barHeight);
    }

    /* メンタルバー（スタミナバーの下） */
    private void renderMentalBar() {
        double barWidth = 200;
        double barHeight = 18;
        double x = 20;
        double y = 70;

        gc.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        gc.setFill(Color.WHITE);
        gc.fillText("メンタル", x, y - 4);

        gc.setFill(Color.DARKGRAY);
        gc.fillRect(x, y, barWidth, barHeight);

        gc.setFill(Color.DEEPSKYBLUE);
        gc.fillRect(x, y, barWidth * mental / 100.0, barHeight);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(1);
        gc.strokeRect(x, y, barWidth, barHeight);
    }
}

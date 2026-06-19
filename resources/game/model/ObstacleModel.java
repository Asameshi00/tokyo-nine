package model;

/**
 * 障害物データ
 * 部長・お近所さん・キャッチ、自転車、水たまりと泥はね、改札のエラー
 */
public class ObstacleModel {

    public enum Type {
        BOSS,        // 部長
        NEIGHBOR,    // お近所さん
        CATCHER,     // キャッチ（勧誘）
        BICYCLE,     // 自転車
        PUDDLE,      // 水たまりと泥はね
        GATE_ERROR   // 改札のエラー
    }

    private final Type type;
    /* 座標 */
    private double x, y;
    /* 当たり判定 */
    private final int width;
    private final int height;
    /* 衝突時のメンタルダメージ */
    private final int damage;
    /* 移動速度（右→左方向） */
    private final double speed;

    /**
     * コンストラクタ
     * @param type
     * @param x
     * @param y
     */
    public ObstacleModel(Type type, double x, double y) {
        this.type = type;
        this.x = x;
        this.y = y;

        // 障害物の種類ごとにサイズ・ダメージ・速度を設定
        switch (type) {
            case BOSS -> {
                width = 50; height = 90; damage = 30; speed = 1.5;
            }
            case NEIGHBOR -> {
                width = 40; height = 80; damage = 15; speed = 2.0;
            }
            case CATCHER -> {
                width = 40; height = 80; damage = 10; speed = 2.5;
            }
            case BICYCLE -> {
                width = 60; height = 50; damage = 25; speed = 4.0;
            }
            case PUDDLE -> {
                width = 80; height = 20; damage = 10; speed = 0.0;
            }
            case GATE_ERROR -> {
                width = 60; height = 100; damage = 20; speed = 0.0;
            }
            default -> {
                width = 40; height = 80; damage = 10; speed = 2.0;
            }
        }
    }

    /**
     * フレームごとに左方向へ移動する
     */
    public void move() {
        this.x -= speed;
    }

    /**
     * 画面外に出たか判定する
     */
    public boolean isOutOfScreen() {
        return x + width < 0;
    }

    /**
     * 当たり判定用の四角形データ [x, y, width, height] を返す
     */
    public double[] getHitBox() {
        return new double[]{ x, y, width, height };
    }

    public Type getType() { return type; }
    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getDamage() { return damage; }
    public double getSpeed() { return speed; }

    public void setX(double x) { this.x = x; }
}

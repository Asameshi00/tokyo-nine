package model;

/**
 * アイテムデータ
 * 缶コーヒー（スタミナ回復）、チョコレート（メンタル回復）
 */
public class ItemModel {

    public enum Type {
        CAN_COFFEE,   // スタミナ回復
        CHOCOLATE     // メンタル回復
    }

    private final Type type;
    /* 座標 */
    private double x, y;
    /* 当たり判定 */
    private final int width = 30;
    private final int height = 30;
    /* 回復量 */
    private final int recoveryAmount;
    /* 取得済みフラグ */
    private boolean collected;

    public ItemModel(Type type, double x, double y) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.collected = false;
        this.recoveryAmount = switch (type) {
            case CAN_COFFEE -> 30;
            case CHOCOLATE  -> 25;
        };
    }

    /**
     * プレイヤーがアイテムを取得し、回復量を返す
     * すでに取得済みの場合は 0 を返す
     */
    public int collect() {
        if (collected) return 0;
        collected = true;
        return recoveryAmount;
    }

    public Type getType() { return type; }
    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean isCollected() { return collected; }

    /**
     * 当たり判定用の四角形データ [x, y, width, height] を返す
     */
    public double[] getHitBox() {
        return new double[]{ x, y, width, height };
    }

    public void setX(double x) { this.x = x; }
}

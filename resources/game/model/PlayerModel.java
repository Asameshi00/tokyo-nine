package model;

/**
 * Playerデータ
 */
public class PlayerModel {
    /* 座標 */
    private double x, y;
    /* スタミナ */
    private int stamina;
    /* メンタル */
    private int mental;
    /* 当たり判定 */
    private int width, height;
    /* スライディング土下座状態 */
    private boolean isSliding;

    /**
     * コンストラクタ
     * @param stamina
     * @param mental
     */
    public PlayerModel(int stamina, int mental) {
        this.stamina = stamina;
        this.mental = mental;
        this.isSliding = false;
    }


    /**
     * Y座標を変更し、ジャンプする
     */
    public void Jump()
    {
        this.y = this.y + 100;
    }

    /**
     * スライディング土下座をして高さを半分にする
     */
    public void slideDogeza()
    {
        this.isSliding = true;
        this.height /= 2;
    }


    /**
     * ダメージを喰らってメンタルが減る
     * @param damage
     */
    public void takeDamage(int damage)
    {
        this.mental -= damage;
    }


    /**
     * スタミナを減らす
     * @param stamina
     */
    public void decreaseStamina(int stamina)
    {
        this.stamina -= stamina;
    }


    /**
     * 現在のX, Y, 幅, 高さから、当たり判定用の四角形データを返す
     */
    public double[] getHitBox()
    {
        double[] hitBox = new double[4];
        hitBox[0] = this.x;
        hitBox[1] = this.y;
        hitBox[2] = this.width;
        hitBox[3] = this.height;
        return hitBox;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getStamina() { return stamina; }
    public int getMental() { return mental; }
    public boolean getIsSliding() { return isSliding; }
}

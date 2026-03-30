package PaooGame;

import PaooGame.Entity.Entity;
import PaooGame.GameWindow.GameWindow;

public class Camera {
    public int x;
    public int y;

    public Camera(int x,int y)
    {
        this.x=x;
        this.y=y;
    }
    public void center(Entity player)
    {
        setX(-player.getX()- Game.wnd.GetWndWidth()/2);
        setY(-player.getY()-Game.wnd.GetWndHeight()/2);
    }
    public void move(int x_amount, int y_amount)
    {
        x += x_amount;
        y += y_amount;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }
}

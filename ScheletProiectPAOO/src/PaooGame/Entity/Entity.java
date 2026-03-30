package PaooGame.Entity;

import PaooGame.Tiles.Coord;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Entity
{

    public int x,y;
    public int speed;
    public float velX,velY;
    public boolean falling=true;
    public boolean jumping=false;
    public int jumpStrength , weight;
    public int p_width;
    public int p_height;
    public int lives;
    public Coord pos=new Coord(1,1);
    public int max_jump;

    //public BufferedImage right1, right2, right3, right4, jump1,jump2,jump3,jump4;
    public String direction;
    public int spriteCounter = 0;
    public int spriteNumber = 1;
    public Rectangle hitbox;

    public void updateHitbox()
    {
        hitbox.x=x;
        hitbox.y=y;
    }
    public void drawHitbox(Graphics g)
    {
        g.setColor(Color.BLACK);
        g.drawRect(hitbox.x,hitbox.y, hitbox.width,hitbox.height);
    }
    public Rectangle getHitbox()
    {
        return hitbox;
    }


    public int getX() { return x;}
    public int getY(){return y;}
}

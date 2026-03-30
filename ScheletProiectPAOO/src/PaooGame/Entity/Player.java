package PaooGame.Entity;

import PaooGame.*;
import PaooGame.GameWindow.GameWindow;
import PaooGame.Graphics.Assets;

import PaooGame.Tiles.Coord;
import PaooGame.Tiles.Tile;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

import static PaooGame.Graphics.Assets.*;
import static PaooGame.Graphics.Assets.playerRight4;

/*! \class public class Tile
    \brief Retine toate dalele intr-un vector si ofera posibilitatea regasirii dupa un id.
 */
public class Player extends Entity {
    public static float  gravity=0.5f;
    public final int  max_speed=10;
    public int width = 1500;
    public int height = 550;
    public int jump=0;
    public int floorHeight=height-185 ;
    private boolean ok=true;
    private boolean fall=true;
    private boolean CKP=false;
    public static int cnt_potiuni=0;
    public static int cnt_potiuni2=0;
    public static int cnt_potiuni3=0;
    public static int cnt_potiuni3p=0;
    public static int cnt_potiuni5p=0;
    public static int cnt_potiunilv2=0;
    public static int cnt_potiunilv2_3p=0;
    public static int cnt_potiunilv2_5p=0;
    private int cnt1=0;
    public static int cnt_ckp=0;
    public static int cnt_sc=0;
    public static int cnt_lives=0;
    public static int k=0;
    public static int klv2_1=0;
    public static int klv2_3p=0;
    public static int klv2_5p=0;
    public static int k2=0;
    public static int k3=0;
    public static int k3p=0;
    public static int k5p=0;
    public static boolean once=true;

    public static KeyHandler keyH = new KeyHandler();

    /// De remarcat ca urmatoarele dale sunt statice si publice. Acest lucru imi permite sa le am incarcate
    /// o singura data in memorie

    public Player(KeyHandler keyH)
    {
        /// Apel al constructorului clasei de baza

        this.keyH = keyH;
        hitbox=new Rectangle(12,10,55,55);
        setDefaultValues();
        InitPlayer();

    }

    public void setDefaultValues()
    {
        x= 4*Tile.TILE_WIDTH;
        y=floorHeight;
        speed = 2;
        direction ="right";
        p_width=55;
        p_height=55;
        weight = 1;
        lives=3;
        pos.setX(x);
        pos.setY(y);
        max_jump=2;
        jumpStrength = 5;
    }

    public void update() {

        updateHitbox();
        int tmpx=x,tmpy=y;

        if(keyH.spacePressed==false && keyH.downPressed==false && keyH.leftPressed==false && keyH.rightPressed==false && keyH.upPressed==false)
        {
            direction= "standing";
        }
        if (keyH.upPressed == true)
        {
            direction = "up";
            tmpy = tmpy - speed;
        }
        if (keyH.downPressed == true)
        {
            direction = "down";
            tmpy = tmpy + speed;
        }

        if (keyH.leftPressed == true)
        {
            direction = "left";
            tmpx = tmpx - speed;
        }

        if (keyH.rightPressed == true)
        {
            direction = "right";
            tmpx = tmpx + speed;
        }

        if(jump<max_jump && ok) {
            tmpy=y+KeyHandler.sp.getY()*speed*jumpStrength;

            if ((keyH.spacePressed == true)) {
                direction = "jump";
                jump++;
                fall=false;
            }
        }
        else
        {
            tmpy=y;
            jump=0;
            ok=false;
        }
        if(!ok)
        {
            tmpy=y+1;
            if(Collisions.checkAllWallCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog))
            {
                ok=true;
                fall=true;
            }
        }

        if(!Collisions.checkAllWallCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog))
        {
            x=tmpx;
            y=tmpy;
        }

        if(true) {
            tmpy=y+1;
            if (!Collisions.checkAllWallCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog)) {
                x=tmpx;
                y=tmpy;
            }
        }

        spriteCounter++;

        if(spriteCounter>16)
        {
            switch(spriteNumber)
            {
                case 1:
                    spriteNumber =2;
                    break;
                case 2:
                    spriteNumber =3;
                    break;
                case 3:
                    spriteNumber =4;
                    break;
                case 4:
                    spriteNumber =1;
                    break;
            }
            spriteCounter = 0;
        }

            if (Collisions.checkAllCollectablesCollisions(tmpx, tmpy, p_width - 25, p_height - 25, Game.catalog_clt)) {
                if (Game.st == State.GAME) {
                    cnt_potiuni = k + 1;
                    Game.paint[k] = false;
                    Game.catalog_clt.replace(new CoordsCollision(0, 600, 2, 2), k);
                    k = k + 1;
                    System.out.println(k);
                } else if (Game.st == State.GAME2) {
                    Game.catalog_clt.replace(new CoordsCollision(0, 800, 2, 2), k2);
                    cnt_potiuni2 = k2 + 1;
                    Game.paint2[k2] = false;
                } else if (Game.st == State.GAME3) {
                    cnt_potiuni3 = k3 + 1;
                    Game.paint3[k3] = false;
                    Game.catalog_clt.replace(new CoordsCollision(0, 600, 2, 2), k3);
                }
                else if(Game.st==State.GAME2_1)
                {
                    cnt_potiunilv2 = klv2_1 + 1;
                    Game.paint_lv2 = false;
                    Game.catalog_clt.replace(new CoordsCollision(0, 900, 2, 2), klv2_1);
                }
            }
        if(Collisions.checkAllCollectables3pCollisions(tmpx, tmpy, p_width - 25, p_height - 25, Game.catalog_clt3p))
        {
            if(Game.st==State.GAME3) {
                cnt_potiuni3p = k3p + 3;
                Game.paintP3P = false;
                Game.catalog_clt3p.replace(new CoordsCollision(0, 600, 2, 2), k3p);
            }
            else
                if(Game.st==State.GAME2_1)
                {
                    cnt_potiunilv2_3p = klv2_3p + 3;
                    Game.paintP3P_2 = false;
                    Game.catalog_clt3p.replace(new CoordsCollision(0, 600, 2, 2), klv2_3p);
                }
        }
        if(Collisions.checkAllCollectables5pCollisions(tmpx, tmpy, p_width - 25, p_height - 25, Game.catalog_clt5p))
        {
            if(Game.st==State.GAME3) {
                cnt_potiuni5p = k5p + 5;
                Game.paintP5P = false;
                Game.catalog_clt5p.replace(new CoordsCollision(0, 600, 2, 2), k5p);
            }
            else
                if(Game.st==State.GAME2_1)
                {
                    cnt_potiunilv2_5p = klv2_5p + 5;
                    Game.paintP5P_2 = false;
                    Game.catalog_clt5p.replace(new CoordsCollision(0, 600, 2, 2), klv2_5p);
                }
        }
        if(Collisions.checkAllPosionCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog_ps))
        {
            Game.catalog_ps.replace(new CoordsCollision(0, 600, 2, 2),0);
            Game.paint_ps[0]=false;
            lives=lives-1;
            if(Game.st==State.GAME) {
                x= 4*Tile.TILE_WIDTH;
                y=floorHeight;
            }
            else
            if(Game.st==State.GAME2)
            {
                x = 0;
                y = 200;
            }
            else
                if(Game.st==State.GAME3)
                {
                    x = 0;
                    y = 300;
                }

        }
        if(Collisions.checkAllSpikesCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog_sp))
        {
            lives=lives-1;
            System.out.println(lives);
            if(Game.st==State.GAME) {
                x= 4*Tile.TILE_WIDTH;
                y=floorHeight;
            }
            else
            if(Game.st==State.GAME2)
            {
                x = 0;
                y = 200;
            }
            else
            if(Game.st==State.GAME3)
            {
                x = 0;
                y = 300;
            }
            else
                if(Game.st==State.GAME2_1)
                {
                    x = Tile.TILE_WIDTH-20;
                    y = 348;
                }

        }
        if(Collisions.checkAllBLOPCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog_BLOP))
        {
            lives=lives-1;
            System.out.println(lives);
            x = Tile.TILE_WIDTH-20;
            y = 348;

        }
        if(Collisions.checkPointCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catCKP))
        {
            if(Game.st==State.GAME) {
                cnt_ckp = 1;
                x = 0;
                y = 200;
            }
            else
                if(Game.st==State.GAME2)
                {
                    cnt_ckp = 2;
                    x = 0;
                    y = 300;
                }
                else
                    if(Game.st==State.GAME3)
                    {
                    cnt_ckp = 3;
                    x = Tile.TILE_WIDTH-20;
                    y = 348;
                    }
        }
        if(Collisions.checkAllSceptreCollisions(tmpx,tmpy,p_width-25,p_height-25, Game.catalog_Sceptre))
        {
            Game.catalog_Sceptre.replace(new CoordsCollision(0, 600, 2, 2),0);
            cnt_sc=1;
        }
        if(y>550)
        {
            lives=lives-1;
            if(Game.st==State.GAME) {
                x= 4*Tile.TILE_WIDTH;
                y=floorHeight;
            }
            else
                if(Game.st==State.GAME2)
                {
                    x = 0;
                    y = 200;
                }
                else
                    if(Game.st==State.GAME3)
                    {
                        x = 0;
                        y = 300;
                    }
                    else
                    if(Game.st==State.GAME2_1)
                    {
                        x = Tile.TILE_WIDTH-20;
                        y = 348;
                    }
        }
        if(lives==2)
        {
            Game.paint_lives[0]=false;
        }
        else
            if(lives==1) {
                Game.paint_lives[0] = false;
                Game.paint_lives[1] = false;
            }
            else
                if(lives==0)
                {
                    Game.paint_lives[0] = false;
                    Game.paint_lives[1] = false;
                    Game.paint_lives[2] = false;
                }
        if(lives<=0)
        {
            cnt_lives=1;
        }
    }

    public void paintComponent(Graphics g) {
        Font font = new Font("Monaco", Font.BOLD, 20);
        Font font2 = new Font("Monaco", Font.BOLD, 10);
        g.setFont(font);
        g.setColor(Color.white);
        g.drawString("Potiuni:", 0, 20);
        g.drawString(String.valueOf(cnt_potiuni+cnt_potiuni2+cnt_potiuni3+cnt_potiuni5p+cnt_potiuni3p+cnt_potiunilv2_3p+cnt_potiunilv2+cnt_potiunilv2_5p),80,20);
        g.setFont(font2);
        g.drawString("Folositi tastele ASD pentru a misca personajul si tasta W pentru a sari.", 240, 470);
    }
    public void paintNextKey(Graphics g)
    {
        Font font = new Font("Monaco", Font.BOLD, 25);
        g.setFont(font);
        g.setColor(Color.white);
        g.drawString("Tineti apasata tasta P pentru a continua dialogul...", 300, 530);
    }
    public void paintEnd(Graphics g)
    {
        Font font = new Font("Monaco", Font.BOLD, 25);
        g.setFont(font);
        g.setColor(Color.white);
        g.drawString("Apasati X pentru a iesi din joc...", 300, 530);
    }
    public void points(Graphics g)
    {
        Font font = new Font("Monaco", Font.BOLD, 40);
        g.setFont(font);
        g.setColor(Color.white);
        g.drawString("Potiuni:", 250, 500);
        g.drawString(String.valueOf(cnt_potiuni+cnt_potiuni2+cnt_potiuni3+cnt_potiuni5p+cnt_potiuni3p+cnt_potiunilv2_3p+cnt_potiunilv2+cnt_potiunilv2_5p),400,500);
    }
    public void instructions(Graphics g)
    {
        Font font = new Font("Monaco", Font.BOLD, 15);
        g.setFont(font);
        g.setColor(Color.pink);
        g.drawString("Pentru inceperea jocului apasati T!", 0, 50);
        g.drawString("Pentru instructiuni apasati I!", 0, 100);
        g.drawString("Pentru optiuni apasati O!", 0, 150);
        g.drawString("Pentru continuare(resume) apasati C!", 0, 200);
        g.drawString("Pentru revenirea la meniu apasati ESC!", 0, 250);
    }
    public void draw(Graphics g)
    {
        BufferedImage image =null;

        switch(direction)
        {
            case "standing":
                image=playerStandingRight;
                break;
            case "jump":
                if(spriteNumber == 1)
                    image = playerJump1;
                if(spriteNumber == 2)
                    image = playerJump2;
                if(spriteNumber == 3)
                    image = playerJump3;
                if(spriteNumber == 4)
                    image = playerJump4;
                break;

            case "right":
                if(spriteNumber == 1)
                    image = playerRight1;
                if(spriteNumber == 2)
                    image = playerRight2;
                if(spriteNumber == 3)
                    image = playerRight3;
                if(spriteNumber == 4)
                    image = playerRight4;
                break;

            case "left":
                if(spriteNumber == 1)
                    image = playerLeft1;
                if(spriteNumber == 2)
                    image = playerLeft2;
                if(spriteNumber == 3)
                    image = playerLeft3;
                if(spriteNumber == 4)
                    image = playerLeft4;
                break;

            case "up":
                if(spriteNumber == 1)
                    image = playerUp;
                if(spriteNumber == 2)
                    image = playerUp1;
                if(spriteNumber == 3)
                    image = playerUp;
                if(spriteNumber == 4)
                    image = playerUp1;
                break;

            case "down":
                if(spriteNumber == 1)
                    image = playerDown;
                if(spriteNumber == 2)
                    image = playerDown1;
                if(spriteNumber == 3)
                    image = playerDown;
                if(spriteNumber == 4)
                    image = playerDown1;
                break;

        }
        // g.fillRect(x,y,100,100);
        g.drawImage(image, x, y, p_width, p_height, null);
        //drawHitbox(g);
    }

}
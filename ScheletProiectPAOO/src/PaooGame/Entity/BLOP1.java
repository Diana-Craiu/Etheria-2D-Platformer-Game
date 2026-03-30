package PaooGame.Entity;

import PaooGame.Collisions;
import PaooGame.Game;
import PaooGame.KeyHandler;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;

import static PaooGame.Graphics.Assets.*;

public class BLOP1 extends Entity{

    public BLOP1()
    {
        /// Apel al constructorului clasei de baza

        setDefaultValues();
        InitBLOP();

    }
    public void setDefaultValues()
    {
        p_height=55;
        p_width=55;
        x= 0* Tile.TILE_WIDTH+15;
        y=100;
    }
    public void update() {

        spriteCounter++;

        if (spriteCounter > 16) {
            switch (spriteNumber) {
                case 1:
                    spriteNumber = 2;
                    break;
                case 2:
                    spriteNumber = 3;
                    break;
                case 3:
                    spriteNumber = 4;
                    break;
                case 4:
                    spriteNumber = 1;
                    break;
            }
            spriteCounter = 0;
        }
    }
    public void draw(Graphics g)
    {
        BufferedImage image =null;

        if(spriteNumber == 1)
            image = BLOP1_1;
        if(spriteNumber == 2)
            image = BLOP1_2;
        if(spriteNumber == 3)
            image = BLOP1_3;
        if(spriteNumber == 4)
            image = BLOP1_4;

        g.drawImage(image, x, y, p_width, p_height, null);

        }
}

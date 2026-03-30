package PaooGame.Entity;

import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;

import static PaooGame.Graphics.Assets.*;

public class BLOP2 extends Entity{
    public BLOP2()
    {
        /// Apel al constructorului clasei de baza

        setDefaultValues();
        InitBLOP();

    }
    public void setDefaultValues()
    {
        p_height=55;
        p_width=55;
        x= 21* Tile.TILE_WIDTH;
        y=440;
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
            image = BLOP2_1;
        if(spriteNumber == 2)
            image = BLOP2_2;
        if(spriteNumber == 3)
            image = BLOP2_3;
        if(spriteNumber == 4)
            image = BLOP2_4;

        g.drawImage(image, x, y, p_width, p_height, null);

    }
}

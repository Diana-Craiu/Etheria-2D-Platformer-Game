package PaooGame.Entity;

import PaooGame.Collisions;
import PaooGame.Game;
import PaooGame.KeyHandler;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.awt.image.BufferedImage;

import static PaooGame.Graphics.Assets.*;

public class Acid2 extends Entity{

    public Acid2()
    {
        /// Apel al constructorului clasei de baza

        setDefaultValues();
        InitBLOP();

    }
    public void setDefaultValues()
    {
        p_height=55;
        p_width=55;
        x= 20* Tile.TILE_WIDTH-15;
        y=450;
    }
    public void update() {

        spriteCounter++;

        if (spriteCounter > 16) {
            switch (spriteNumber) {
                case 1:
                    spriteNumber = 2;
                    x=19*Tile.TILE_WIDTH-20;
                    break;
                case 2:
                    spriteNumber = 3;
                    x=18*Tile.TILE_WIDTH-25;
                    break;
                case 3:
                    spriteNumber = 1;
                    x=20*Tile.TILE_WIDTH-15;
                    break;
            }
            spriteCounter = 0;
        }
    }
    public void draw(Graphics g)
    {
        BufferedImage image =null;

        if(spriteNumber == 1)
            image = acidBubble;
        if(spriteNumber == 2)
            image = acidBubble;
        if(spriteNumber == 3)
            image = acidBubble;

        g.drawImage(image, x, y, p_width, p_height, null);

    }
}

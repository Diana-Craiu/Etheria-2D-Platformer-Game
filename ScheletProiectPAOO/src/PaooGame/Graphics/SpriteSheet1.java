package PaooGame.Graphics;

import java.awt.image.BufferedImage;

public class SpriteSheet1 {
    private BufferedImage spriteSheet1;              /*!< Referinta catre obiectul BufferedImage ce contine sprite sheet-ul.*/
    private static final int tileWidth1 = 100;   /*!< Latimea unei dale din sprite sheet.*/
    private static final int tileHeight1 = 350;   /*!< Inaltime unei dale din sprite sheet.*/

    /*! \fn public SpriteSheet(BufferedImage sheet)
        \brief Constructor, initializeaza spriteSheet.

        \param img Un obiect BufferedImage valid.
     */
    public SpriteSheet1(BufferedImage buffImg) {
        /// Retine referinta catre BufferedImage object.
        spriteSheet1 = buffImg;
    }

    /*! \fn public BufferedImage crop(int x, int y)
        \brief Returneaza un obiect BufferedImage ce contine o subimage (dala).

        Subimaginea este localizata avand ca referinta punctul din stanga sus.

        \param x numarul dalei din sprite sheet pe axa x.
        \param y numarul dalei din sprite sheet pe axa y.
     */
    public BufferedImage crop(int x, int y) {
        /// Subimaginea (dala) este regasita in sprite sheet specificad coltul stanga sus
        /// al imaginii si apoi latimea si inaltimea (totul in pixeli). Coltul din stanga sus al imaginii
        /// se obtine inmultind numarul de ordine al dalei cu dimensiunea in pixeli a unei dale.
        return spriteSheet1.getSubimage(x * tileWidth1, y * tileHeight1, tileWidth1, tileHeight1);
    }
}

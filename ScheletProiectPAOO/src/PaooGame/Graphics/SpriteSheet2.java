package PaooGame.Graphics;

import java.awt.image.BufferedImage;

public class SpriteSheet2 {
    private BufferedImage spriteSheet2;              /*!< Referinta catre obiectul BufferedImage ce contine sprite sheet-ul.*/
    private static final int tileWidth2 = 400;   /*!< Latimea unei dale din sprite sheet.*/
    private static final int tileHeight2 = 200;   /*!< Inaltime unei dale din sprite sheet.*/

    /*! \fn public SpriteSheet(BufferedImage sheet)
        \brief Constructor, initializeaza spriteSheet.

        \param img Un obiect BufferedImage valid.
     */
    public SpriteSheet2(BufferedImage buffImg) {
        /// Retine referinta catre BufferedImage object.
        spriteSheet2 = buffImg;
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
        return spriteSheet2.getSubimage(x * tileWidth2, y * tileHeight2, tileWidth2, tileHeight2);
    }
}
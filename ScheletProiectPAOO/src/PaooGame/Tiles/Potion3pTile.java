package PaooGame.Tiles;

import PaooGame.Graphics.Assets;
public class Potion3pTile extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public Potion3pTile(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.potion3p, id);
    }
}
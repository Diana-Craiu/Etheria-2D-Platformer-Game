package PaooGame.Tiles;

import PaooGame.Graphics.Assets;
public class Potion1Tile extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public Potion1Tile(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.potion1, id);
    }
}
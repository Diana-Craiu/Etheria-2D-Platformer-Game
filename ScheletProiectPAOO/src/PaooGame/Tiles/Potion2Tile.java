package PaooGame.Tiles;

import PaooGame.Graphics.Assets;
public class Potion2Tile extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public Potion2Tile(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.potion2, id);
    }
}

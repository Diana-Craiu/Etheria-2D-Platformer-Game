package PaooGame.Tiles;

import PaooGame.Graphics.Assets;
public class PortalTile extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public PortalTile(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.portal, id);
    }
}
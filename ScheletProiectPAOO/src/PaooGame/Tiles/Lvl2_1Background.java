package PaooGame.Tiles;
import PaooGame.Graphics.Assets;

public class Lvl2_1Background extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public  Lvl2_1Background(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.lvl2_1Back, id);
    }
}

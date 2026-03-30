package PaooGame.Tiles;
import PaooGame.Graphics.Assets;

public class Dialog1 extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public Dialog1(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.dialog1, id);
    }
}

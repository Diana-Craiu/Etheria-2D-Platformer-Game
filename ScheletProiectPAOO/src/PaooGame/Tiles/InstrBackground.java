package PaooGame.Tiles;
import PaooGame.Graphics.Assets;

public class  InstrBackground extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public  InstrBackground(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.backgroundInstructions, id);
    }
}

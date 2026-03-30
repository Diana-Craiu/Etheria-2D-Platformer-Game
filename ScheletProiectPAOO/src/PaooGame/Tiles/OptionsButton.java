package PaooGame.Tiles;
import PaooGame.Graphics.Assets;

public class OptionsButton extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public OptionsButton(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.optionsB, id);
    }
}

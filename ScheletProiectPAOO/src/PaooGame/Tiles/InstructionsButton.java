package PaooGame.Tiles;
import PaooGame.Graphics.Assets;

public class InstructionsButton extends Tile
{
    /*! \fn public GrassTile(int id)
        \brief Constructorul de initializare al clasei

        \param id Id-ul dalei util in desenarea hartii.
     */
    public InstructionsButton(int id)
    {
        /// Apel al constructorului clasei de baza
        super(Assets.instructionsB, id);
    }
}

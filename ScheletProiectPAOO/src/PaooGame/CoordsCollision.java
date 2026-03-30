package PaooGame;

public class CoordsCollision {
    public int x;
    public int y;

    public int width;
    public int height;

    public CoordsCollision(int _x, int _y, int _width, int _height)
    {
        x=_x;
        y=_y;
        width=_width;
        height=_height;
    }

    public void update(int x_offset)
    {
        x= x + x_offset;
    }
    public int getX()
    {
        return x;
    }
    public int getY()
    {
        return y;
    }

}

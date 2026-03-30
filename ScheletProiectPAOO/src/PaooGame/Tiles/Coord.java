package PaooGame.Tiles;

public class Coord {
    int x;
    int y;
    public Coord(int x, int y)
    {
        this.x=x;
        this.y=y;
    }
    public void setX(int x1)
    {
        x=x1;
    }
    public void setY(int y1)
    {
        y=y1;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    public void setCoords(int x1,int y1)
    {
        x=x1;
        y=y1;
    }
}

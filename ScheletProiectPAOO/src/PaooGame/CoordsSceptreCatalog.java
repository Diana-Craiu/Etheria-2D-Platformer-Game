package PaooGame;

public class CoordsSceptreCatalog {
    public static CoordsCollision[] s=new CoordsCollision[100];
    int index1;

    CoordsSceptreCatalog(){index1=0;};

    void add(CoordsCollision tmp)
    {
        s[index1++]=tmp;
    }
    public int get_index()
    {
        return index1;
    }
    public void replace(CoordsCollision tmp,int ind)
    {
        s[ind] = tmp;
    }
}

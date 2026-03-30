package PaooGame;

public class CoordsPoisonCatalog {
    public static CoordsCollision[] p=new CoordsCollision[100];
    int index1;

    CoordsPoisonCatalog(){index1=0;};

    void add(CoordsCollision tmp)
    {
        p[index1++]=tmp;
    }
    public int get_index()
    {
        return index1;
    }
    public void replace(CoordsCollision tmp,int ind)
    {
        p[ind] = tmp;
    }
}


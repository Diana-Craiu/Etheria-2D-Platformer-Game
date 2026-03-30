package PaooGame;

public class CoordsBLOPCatalog {
    public static CoordsCollision[] b=new CoordsCollision[100];
    int index1;

    CoordsBLOPCatalog(){index1=0;};

    void add(CoordsCollision tmp)
    {
       b[index1++]=tmp;
    }
    public int get_index()
    {
        return index1;
    }
    public void replace(CoordsCollision tmp,int ind)
    {
        b[ind] = tmp;
    }
}

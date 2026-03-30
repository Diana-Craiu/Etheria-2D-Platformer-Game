package PaooGame;

public class CheckPointCatalog {
    public static CoordsCollision[] c=new CoordsCollision[100];
    int index1;

    CheckPointCatalog() {index1=0;};

    void add(CoordsCollision tmp)
    {
        c[index1++]=tmp;
    }
    public int get_index()
    {
        return index1;
    }
    void replace(CoordsCollision tmp,int ind)
    {
        c[ind] = tmp;
    }
}

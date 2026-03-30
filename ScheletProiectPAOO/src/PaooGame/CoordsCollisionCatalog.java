package PaooGame;

public class CoordsCollisionCatalog {

    public static CoordsCollision[] c=new CoordsCollision[5000];
    int index;
    int cnt=0;

    CoordsCollisionCatalog(){index=0;};

    void add(CoordsCollision tmp)
    {
        c[index++]=tmp;
    }
    void replace(CoordsCollision tmp,int ind)
    {
            c[ind] = tmp;
    }

//    void update_cat(int x_offset,int i)
//    {
//        //c[i].x= c[i].x - x_offset;
//
//        c[i].update(x_offset);
//
//    }
    public int get_index()
    {
       return index;
    }
    public int get_Y()
    {
        return c[get_index()].getY();
    }
}

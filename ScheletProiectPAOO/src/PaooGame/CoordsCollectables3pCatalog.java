package PaooGame;

import java.util.ArrayList;

public class CoordsCollectables3pCatalog {
    public static ArrayList<CoordsCollision> p=new ArrayList<CoordsCollision>();
    //public static CoordsCollision[] p=new CoordsCollision[100];
    int index1;

    CoordsCollectables3pCatalog(){index1=0;};

    CoordsCollectables3pCatalog(CoordsCollectablesCatalog P) throws CloneNotSupportedException {
        p= (ArrayList<CoordsCollision>) P.p.clone();
        index1=P.index1;
    }
    void add(CoordsCollision tmp)
    {
        p.add(tmp);
        index1++;
    }
    public int get_index()
    {
        return index1;
    }
    public void replace(CoordsCollision tmp,int ind)
    {
        p.set(ind,tmp);
//        p[ind] = tmp;
    }
    public void delete(int ind)
    {
        p.remove(ind);
    }
}

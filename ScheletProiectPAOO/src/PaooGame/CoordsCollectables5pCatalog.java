package PaooGame;

import java.util.ArrayList;

public class CoordsCollectables5pCatalog {
    public static ArrayList<CoordsCollision> p=new ArrayList<CoordsCollision>();
    //public static CoordsCollision[] p=new CoordsCollision[100];
    int index1;

    CoordsCollectables5pCatalog(){index1=0;};

    CoordsCollectables5pCatalog(CoordsCollectablesCatalog P) throws CloneNotSupportedException {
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

package PaooGame;

import PaooGame.Tiles.Tile;

public class Collisions {
    public static boolean checkCollision(int xA,int yA, int widthA, int heightA, int xB,int yB, int widthB, int heightB)
    {
        if(xA+widthA >= xB && xB+widthB >= xA && yA+heightA >= yB && yB+heightB >= yA)
        {
            return true;
        }
        return false;
    }
    public static boolean checkCollisionFloor(int xA,int yA, int widthA, int heightA, int xB,int yB, int widthB, int heightB)
    {
        if(xA >=xB+widthB && yA+heightA >= yB)
        {
            return true;
        }
        return false;
    }

    public static boolean checkAllWallCollisions(int xA,int yA,int widthA,int heightA,CoordsCollisionCatalog aux)
    {
        for(int i=0;i<aux.index;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.c[i].x,aux.c[i].y,aux.c[i].width,aux.c[i].height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkFloorCollisions(int xA,int yA,int widthA,int heightA,CoordsCollisionCatalog aux)
    {
        for(int i=0;i<aux.index;i++)
        {
            if(checkCollisionFloor(xA,yA,widthA,heightA,aux.c[i].x,aux.c[i].y,aux.c[i].width,aux.c[i].height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllCollectablesCollisions(int xA,int yA,int widthA,int heightA,CoordsCollectablesCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.p.get(i).x,aux.p.get(i).y,aux.p.get(i).width,aux.p.get(i).height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllCollectables5pCollisions(int xA,int yA,int widthA,int heightA,CoordsCollectables5pCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.p.get(i).x,aux.p.get(i).y,aux.p.get(i).width,aux.p.get(i).height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllCollectables3pCollisions(int xA, int yA, int widthA, int heightA, CoordsCollectables3pCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.p.get(i).x,aux.p.get(i).y,aux.p.get(i).width,aux.p.get(i).height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllSpikesCollisions(int xA,int yA,int widthA,int heightA,CoordsSpikesCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.s[i].x,aux.s[i].y,aux.s[i].width,aux.s[i].height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllBLOPCollisions(int xA,int yA,int widthA,int heightA,CoordsBLOPCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.b[i].x,aux.b[i].y,aux.b[i].width,aux.b[i].height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllSceptreCollisions(int xA,int yA,int widthA,int heightA,CoordsSceptreCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.s[i].x,aux.s[i].y,aux.s[i].width,aux.s[i].height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkAllPosionCollisions(int xA,int yA,int widthA,int heightA,CoordsPoisonCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.p[i].x,aux.p[i].y,aux.p[i].width,aux.p[i].height))
            {
                return true;
            }
        }

        return false;
    }
    public static boolean checkPointCollisions(int xA,int yA,int widthA,int heightA,CheckPointCatalog aux)
    {
        for(int i=0;i<aux.index1;i++)
        {
            if(checkCollision(xA,yA,widthA,heightA,aux.c[i].x,aux.c[i].y,aux.c[i].width,aux.c[i].height))
            {
                return true;
            }
        }

        return false;
    }

}

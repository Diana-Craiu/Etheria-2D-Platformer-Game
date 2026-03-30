package PaooGame;

import PaooGame.Entity.Entity;

import java.awt.*;
import java.util.LinkedList;

public class Handler {
    public LinkedList<Entity> entity = new LinkedList<Entity>();
    public void Render(Graphics g)
    {
//        for(Entity e:entity)
//        {
////            e.Render(g);
//        }
    }
    public void Tick()
    {

    }
    public void addEntity(Entity e)
    {
        entity.add(e);
    }
    public void removeEntity(Entity e)
    {
        entity.remove(e);
    }
}

package PaooGame;


import PaooGame.Tiles.Coord;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener
{
    public boolean upPressed;
    public boolean downPressed;
    public boolean leftPressed;
    public boolean rightPressed;
    public static boolean spacePressed;
    public boolean ESCPressed;
    public boolean TPressed;
    public boolean IPressed;
    public boolean CPressed;
    public boolean OPressed;
    public boolean Lv2;
    public static Coord sp=new Coord(0,0);

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e)
    {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) {
                sp.setY(-1);
                upPressed = true;
            }
        if (code == KeyEvent.VK_S) {
                sp.setY(1);
                downPressed = true;
            }
        if (code == KeyEvent.VK_A) {
                sp.setX(-1);
                leftPressed = true;
            }
        if (code == KeyEvent.VK_D) {
                sp.setX(1);
                rightPressed = true;
            }
        if (code == KeyEvent.VK_SPACE) {
                //sp.setY(-1);
                spacePressed = true;
//            new Thread(new thr()).start();
            }
        if(code == KeyEvent.VK_T)
        {
            TPressed=true;
        }
        if(code == KeyEvent.VK_I)
        {
            IPressed=true;
        }
        if(code == KeyEvent.VK_C)
        {
            CPressed=true;
        }
        if(code == KeyEvent.VK_O)
        {
            OPressed=true;
        }
        if(code == KeyEvent.VK_ESCAPE)
        {
            ESCPressed=true;
        }
        if(code==KeyEvent.VK_P)
        {
            Lv2=true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e)
    {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W)
        {
            sp.setY(0);
            upPressed = false;
        }
        if(code == KeyEvent.VK_S)
        {
            sp.setY(0);
            downPressed = false;
        }
        if(code == KeyEvent.VK_A)
        {
            sp.setX(0);
            leftPressed = false;
        }
        if(code == KeyEvent.VK_D)
        {
            sp.setX(0);
            rightPressed = false;
        }
        if(code == KeyEvent.VK_SPACE)
        {
            spacePressed = false;
        }
        if(code == KeyEvent.VK_T)
        {
            TPressed=false;
        }
        if(code == KeyEvent.VK_I)
        {
            IPressed=false;
        }
        if(code == KeyEvent.VK_C)
        {
            CPressed=false;
        }
        if(code == KeyEvent.VK_O)
        {
            OPressed=false;
        }
        if(code == KeyEvent.VK_ESCAPE)
        {
            ESCPressed=false;
        }
        if(code==KeyEvent.VK_P)
        {
            Lv2=false;
        }
    }
}


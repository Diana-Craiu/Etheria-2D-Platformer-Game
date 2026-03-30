package PaooGame;

import PaooGame.Entity.Player;
import PaooGame.GameWindow.GameWindow;
import PaooGame.Graphics.Assets;
import PaooGame.Tiles.Tile;


import java.awt.*;
import java.awt.image.BufferStrategy;
import java.sql.SQLException;
import java.util.Collections;
import java.util.LinkedList;

import static PaooGame.Main.ADDScoreDataBASE;

/*! \class Game
    \brief Clasa principala a intregului proiect. Implementeaza Game - Loop (Update -> Draw)

                ------------
                |           |
                |     ------------
    60 times/s  |     |  Update  |  -->{ actualizeaza variabile, stari, pozitii ale elementelor grafice etc.
        =       |     ------------
     16.7 ms    |           |
                |     ------------
                |     |   Draw   |  -->{ deseneaza totul pe ecran
                |     ------------
                |           |
                -------------
    Implementeaza interfata Runnable:

        public interface Runnable {
            public void run();
        }

    Interfata este utilizata pentru a crea un nou fir de executie avand ca argument clasa Game.
    Clasa Game trebuie sa aiba definita metoda "public void run()", metoda ce va fi apelata
    in noul thread(fir de executie). Mai multe explicatii veti primi la curs.

    In mod obisnuit aceasta clasa trebuie sa contina urmatoarele:
        - public Game();            //constructor
        - private void init();      //metoda privata de initializare
        - private void update();    //metoda privata de actualizare a elementelor jocului
        - private void draw();      //metoda privata de desenare a tablei de joc
        - public run();             //metoda publica ce va fi apelata de noul fir de executie
        - public synchronized void start(); //metoda publica de pornire a jocului
        - public synchronized void stop()   //metoda publica de oprire a jocului
 */
public class Game implements Runnable
{
    public static GameWindow      wnd;        /*!< Fereastra in care se va desena tabla jocului*/
    private boolean         runState;   /*!< Flag ce starea firului de executie.*/
    private Thread          gameThread; /*!< Referinta catre thread-ul de update si draw al ferestrei*/
    private BufferStrategy  bs;         /*!< Referinta catre un mecanism cu care se organizeaza memoria complexa pentru un canvas.*/
    /// Sunt cateva tipuri de "complex buffer strategies", scopul fiind acela de a elimina fenomenul de
    /// flickering (palpaire) a ferestrei.
    /// Modul in care va fi implementata aceasta strategie in cadrul proiectului curent va fi triplu buffer-at

    ///                         |------------------------------------------------>|
    ///                         |                                                 |
    ///                 ****************          *****************        ***************
    ///                 *              *   Show   *               *        *             *
    /// [ Ecran ] <---- * Front Buffer *  <------ * Middle Buffer * <----- * Back Buffer * <---- Draw()
    ///                 *              *          *               *        *             *
    ///                 ****************          *****************        ***************

    private Graphics        g;          /*!< Referinta catre un context grafic.*/

    KeyHandler keyH = new KeyHandler();
    MouseHandler mouseH=new MouseHandler();
    public static CoordsCollisionCatalog catalog=new CoordsCollisionCatalog();
    public static CheckPointCatalog catCKP=new CheckPointCatalog();
    public static CoordsPoisonCatalog catalog_ps=new CoordsPoisonCatalog();
    public static CoordsSpikesCatalog catalog_sp=new CoordsSpikesCatalog();
    public static CoordsCollectablesCatalog catalog_clt=new CoordsCollectablesCatalog();
    public static CoordsCollectables5pCatalog catalog_clt5p=new CoordsCollectables5pCatalog();
    public static CoordsCollectables3pCatalog catalog_clt3p=new CoordsCollectables3pCatalog();
    public static CoordsBLOPCatalog catalog_BLOP=new CoordsBLOPCatalog();
    public static CoordsSceptreCatalog catalog_Sceptre=new CoordsSceptreCatalog();
    PaooGame.Entity.Player player = new PaooGame.Entity.Player(keyH);
    PaooGame.Entity.BLOP1 blop1 = new PaooGame.Entity.BLOP1();
    PaooGame.Entity.BLOP2 blop2 = new PaooGame.Entity.BLOP2();
    PaooGame.Entity.Acid1 acid =new PaooGame.Entity.Acid1();
    PaooGame.Entity.Acid2 acid2 =new PaooGame.Entity.Acid2();
    public static Camera cam;
    public static final int widthTiles = 50;
    public static final int heightTiles = 25;
    public static State st= State.MENU;
    public static boolean[] paint=new boolean[10];
    public static boolean[] paint2=new boolean[10];
    public static boolean[] paint3=new boolean[10];
    public static boolean[] paint_ps=new boolean[10];
    public static boolean[] paint_ps2=new boolean[10];
    public static boolean[] paint_lives=new boolean[10];
    public static boolean paintP3P=true;
    public static boolean paintP5P=true;
    public static boolean paintP3P_2=true;
    public static boolean paintP5P_2=true;
    public static boolean paint_lv2=true;
    public static int Score=0;
    public static int cnt_db = 0;
    public static int cnt_db2 = 0;
    public static int contorMapa=0;
    //public static LinkedList l = new LinkedList();
    public int cnt_replace=0;


    /*! \fn public Game(String title, int width, int height)
        \brief Constructor de initializare al clasei Game.

        Acest constructor primeste ca parametri titlul ferestrei, latimea si inaltimea
        acesteia avand in vedere ca fereastra va fi construita/creata in cadrul clasei Game.

        \param title Titlul ferestrei.
        \param width Latimea ferestrei in pixeli.
        \param height Inaltimea ferestrei in pixeli.
     */
    public Game(String title, int width, int height)
    {
            /// Obiectul GameWindow este creat insa fereastra nu este construita
            /// Acest lucru va fi realizat in metoda init() prin apelul
            /// functiei BuildGameWindow();
        wnd = new GameWindow(title, width, height);
            /// Resetarea flagului runState ce indica starea firului de executie (started/stoped)
        runState = false;
    }

    /*! \fn private void init()
        \brief  Metoda construieste fereastra jocului, initializeaza aseturile, listenerul de tastatura etc.

        Fereastra jocului va fi construita prin apelul functiei BuildGameWindow();
        Sunt construite elementele grafice (assets): dale, player, elemente active si pasive.

     */


    public void AddPot1()
    {
        catalog_clt.add(new CoordsCollision(5 * Tile.TILE_WIDTH + 20, 365, 40, 50));
        catalog_clt.add(new CoordsCollision(8 * Tile.TILE_WIDTH + 20, 365, 40, 50));
        catalog_clt.add(new CoordsCollision(10 * Tile.TILE_WIDTH + 20, 365, 40, 50));
        catalog_clt.add(new CoordsCollision(15 * Tile.TILE_WIDTH + 20, 365, 40, 50));
        catalog_clt.add(new CoordsCollision(9 * Tile.TILE_WIDTH+5 , 130, 40, 50));
        catalog_clt3p.add(new CoordsCollision(0 , 900, 40, 50));
        catalog_clt5p.add(new CoordsCollision(0 , 900, 40, 50));
        catalog_ps.add(new CoordsCollision(2 * Tile.TILE_WIDTH - 20 , 385, 40, 50));
    }
    private void AddCat1()
    {
            catalog.add(new CoordsCollision(1 * Tile.TILE_WIDTH3, 400, 250, 130));//groundsTile-index 0
            catalog.add(new CoordsCollision(2 * Tile.TILE_WIDTH3, 400, 250, 120));//grounds2Tile-index 1
            catalog.add(new CoordsCollision(4 * Tile.TILE_WIDTH3, 400, 250, 120));//groundsTile-index 2
            catalog.add(new CoordsCollision(5 * Tile.TILE_WIDTH3, 400, 250, 120));//grounds2Tile-index 3
            catalog.add(new CoordsCollision(12 * Tile.TILE_WIDTH, 400, 55, 100));//bridge1Tile-index 4
            catalog.add(new CoordsCollision(13 * Tile.TILE_WIDTH, 400, 55, 100));//bridge2Tile-index 5
            catalog.add(new CoordsCollision(14 * Tile.TILE_WIDTH - 15, 400, 55, 100));//bridge3Tile-index 6
            //...............................................................................................
            catalog.add(new CoordsCollision(2 * Tile.TILE_WIDTH - 20, 420, 55, 55));//rock2Tile-index 7
            catalog.add(new CoordsCollision(13 * Tile.TILE_WIDTH - 5, 250, 55, 55));//rock1Tile-index 8
            catalog.add(new CoordsCollision(26 * Tile.TILE_WIDTH, 250, 55, 55));//rock1Tile-index 9
            catalog.add(new CoordsCollision(18 * Tile.TILE_WIDTH - 15, 285, 55, 30));//rock2Tile-index 10
            catalog.add(new CoordsCollision(11 * Tile.TILE_WIDTH, 225, 55, 55));//rock2Tile-index 11
            catalog.add(new CoordsCollision(15 * Tile.TILE_WIDTH, 270, 50, 50));//fargroundsTile-index 12
            catalog.add(new CoordsCollision(0 * Tile.TILE_WIDTH - 50, 370, 50, 50));//fargroundsTile-index 13
            catalog.add(new CoordsCollision(24 * Tile.TILE_WIDTH - 15, 325, 50, 50));//fargroundsTile-index 14
            catalog.add(new CoordsCollision(9 * Tile.TILE_WIDTH - 15, 165, 50, 50));//fargroundsTile-index 15
            catalog.add(new CoordsCollision(0, 0, 1, 550));//fargroundsTile-index 16
            catalog.add(new CoordsCollision(0, 0, 1500, 1));//fargroundsTile-index 17
            catalog.add(new CoordsCollision(0, 800, 1, 1));//fargroundsTile-index 18
            catalog.add(new CoordsCollision(0, 800, 1, 1));//fargroundsTile-index 19
            catalog.add(new CoordsCollision(0, 800, 1, 2));//fargroundsTile-index 20
            catalog.add(new CoordsCollision(0, 800, 2, 1));//fargroundsTile-index 21
            catalog.add(new CoordsCollision(0, 800, 2, 1));//fargroundsTile-index 22
            catalog.add(new CoordsCollision(0, 800, 3, 2));//fargroundsTile-index 23
            catalog.add(new CoordsCollision(0, 800, 2, 2));//fargroundsTile-index 24
            catalog_sp.add(new CoordsCollision(0, 800, 2, 2));
            catalog_sp.add(new CoordsCollision(0, 800, 2, 2));
            catalog_sp.add(new CoordsCollision(0, 800, 2, 2));
            catalog_sp.add(new CoordsCollision(0, 800, 2, 2));
            catalog_sp.add(new CoordsCollision(0, 800, 2, 2));
            catalog_sp.add(new CoordsCollision(0, 800, 2, 2));
            catalog_BLOP.add(new CoordsCollision(0, 800, 2, 2));
            catalog_BLOP.add(new CoordsCollision(0, 800, 2, 2));
            catalog_Sceptre.add(new CoordsCollision(0, 800, 2, 2));
            AddPot1();
            catCKP.add(new CoordsCollision(26 * Tile.TILE_WIDTH, 220, 55, 55));//CheckPoint


    }
    public static void Replace1()
    {
        catalog.replace(new CoordsCollision(3 * Tile.TILE_WIDTH, 390, 200, 200),0);
        catalog.replace(new CoordsCollision(7 * Tile.TILE_WIDTH-30, 390, 200, 200),1);
        catalog.replace(new CoordsCollision(0 * Tile.TILE_WIDTH, 240, 100, 100),2);
        catalog.replace(new CoordsCollision(2 * Tile.TILE_WIDTH, 270, 55, 60),3);
        catalog.replace(new CoordsCollision(3 * Tile.TILE_WIDTH, 310, 55, 60),4);
        catalog.replace(new CoordsCollision(16 * Tile.TILE_WIDTH, 390, 200, 200),5);
        catalog.replace(new CoordsCollision(20 * Tile.TILE_WIDTH-30, 390, 200, 200),6);
        catalog.replace(new CoordsCollision(23 * Tile.TILE_WIDTH-20, 380, 100, 100),7);
        catalog.replace(new CoordsCollision(26 * Tile.TILE_WIDTH, 240, 100, 100),8);
        catalog.replace(new CoordsCollision(25 * Tile.TILE_WIDTH-30, 305, 55, 55),9);
        catalog.replace(new CoordsCollision(12 * Tile.TILE_WIDTH+20, 250, 100, 100),10);
        catalog.replace(new CoordsCollision(10 * Tile.TILE_WIDTH-20, 320, 55, 55),11);
        catalog.replace(new CoordsCollision(16 * Tile.TILE_WIDTH-20, 320, 55, 55),12);
        catalog.replace(new CoordsCollision(5 * Tile.TILE_WIDTH-20, 400, 45, 45),13);
        catalog.replace(new CoordsCollision(5 * Tile.TILE_WIDTH-20, 410, 55, 45),14);
        catalog.replace(new CoordsCollision(5 * Tile.TILE_WIDTH-20, 410, 55, 45),15);
        catalog.replace(new CoordsCollision(0, 0, 1, 550),16);//fargroundsTile-index 16
        catalog.replace(new CoordsCollision(0, 0, 1500, 1),17);//fargroundsTile-index 17
        catalog_clt.replace(new CoordsCollision(13* Tile.TILE_WIDTH, 220, 40, 50),0);
        catalog_clt.replace(new CoordsCollision(26* Tile.TILE_WIDTH+20, 210, 40, 50),1);
        catalog_clt.replace(new CoordsCollision(0, 600, 40, 50),2);
        catalog_clt.replace(new CoordsCollision(0, 600, 40, 50),3);
        catalog_clt.replace(new CoordsCollision(0, 600,40, 50),4);
        catalog_ps.replace(new CoordsCollision(6 * Tile.TILE_WIDTH  , 365, 25, 40),0);
        catCKP.replace(new CoordsCollision(23* Tile.TILE_WIDTH-20, 360, 55, 55),0);
    }
    private void PaintPotion1(boolean p,int x,int y)
    {
        if(p==true)
        {
            Tile.potion1Tile.Draw(g, x, y);
        }
        else
        {
            Tile.potion1Tile.Draw(g, 0, 600);
        }
    }
    private void PaintPotion3(boolean p,int x,int y)
    {
        if(p==true)
        {
            Tile.potion3Tile.Draw(g, x, y);
        }
        else
        {
            Tile.potion3Tile.Draw(g, 0, 600);
        }
    }
    private void PaintLives(boolean p,int x,int y)
    {
        if(p==true)
        {
            Tile.lifeTile.Draw(g, x, y);
        }
        else
        {
            Tile.lifeTile.Draw(g, 0, 600);
        }
    }
    private void PaintP3P(boolean p,int x,int y)
    {
        if(p==true)
        {
            Tile.potion3pTile.Draw(g, x, y);
        }
        else
        {
            Tile.potion3pTile.Draw(g, 0, 600);
        }
    }
    private void PaintP5P(boolean p,int x,int y)
    {
        if(p==true)
        {
            Tile.potion5pTile.Draw(g, x, y);
        }
        else
        {
            Tile.potion5pTile.Draw(g, 0, 600);
        }
    }
    public static void Replace2()
    {
        catalog.replace(new CoordsCollision(0* Tile.TILE_WIDTH+20, 348, 50, 100),0);
        catalog.replace(new CoordsCollision(2* Tile.TILE_WIDTH+20, 475, 255, 15),1);
        catalog.replace(new CoordsCollision(6* Tile.TILE_WIDTH+20, 475, 255, 15),2);
        catalog.replace(new CoordsCollision(10 * Tile.TILE_WIDTH+30, 485, 55, 55),3);
        catalog.replace(new CoordsCollision(16* Tile.TILE_WIDTH+20, 475, 255, 15),4);
        catalog.replace(new CoordsCollision(20* Tile.TILE_WIDTH+20, 475, 255, 15),5);
        catalog.replace(new CoordsCollision(10 * Tile.TILE_WIDTH+30, 485, 55, 60),6);
        catalog.replace(new CoordsCollision(11 * Tile.TILE_WIDTH, 485, 55, 60),7);
        catalog.replace(new CoordsCollision(12 * Tile.TILE_WIDTH, 485, 55, 60),8);
        catalog.replace(new CoordsCollision(13 * Tile.TILE_WIDTH - 15, 485, 55, 60),9);
        catalog.replace(new CoordsCollision(13 * Tile.TILE_WIDTH +30, 485, 55, 60),10);
        catalog.replace(new CoordsCollision(14 * Tile.TILE_WIDTH, 485, 55, 60),11);
        catalog.replace(new CoordsCollision(15 * Tile.TILE_WIDTH, 485, 55, 60),12);
        catalog.replace(new CoordsCollision(16 * Tile.TILE_WIDTH - 15, 485, 55, 60),13);
        catalog.replace(new CoordsCollision(4* Tile.TILE_WIDTH , 310, 55, 60),14);
        catalog.replace(new CoordsCollision(7* Tile.TILE_WIDTH, 295, 55, 100),15);
        catalog.replace(new CoordsCollision(10 * Tile.TILE_WIDTH , 280, 40, 60),16);
        catalog.replace(new CoordsCollision(12 * Tile.TILE_WIDTH , 280, 40, 60),17);
        catalog.replace(new CoordsCollision(14 * Tile.TILE_WIDTH , 280, 40, 60),18);
        catalog.replace(new CoordsCollision(16 * Tile.TILE_WIDTH , 280, 40, 60),19);
        catalog.replace(new CoordsCollision(19* Tile.TILE_WIDTH-10, 295, 55, 100),20);
        catalog.replace(new CoordsCollision(22 * Tile.TILE_WIDTH , 310, 55, 60),21);
        catalog.replace(new CoordsCollision(25* Tile.TILE_WIDTH, 355, 55, 100),22);
        catalog.replace(new CoordsCollision(0, 0, 1, 550),23);//fargroundsTile-index 16
        catalog.replace(new CoordsCollision(0, 0, 1500, 1),24);//fargroundsTile-index 17
        catalog_clt.replace(new CoordsCollision(12 * Tile.TILE_WIDTH , 240,40,50),0);
        catalog_clt3p.replace(new CoordsCollision(14 * Tile.TILE_WIDTH , 240,40,50),0);
        catalog_clt5p.replace(new CoordsCollision(16 * Tile.TILE_WIDTH , 240,40,50),0);
        catCKP.replace(new CoordsCollision(25* Tile.TILE_WIDTH+20, 310, 50, 80),0);
        catalog_ps.replace(new CoordsCollision(0 * Tile.TILE_WIDTH , 900, 4, 5),0);
        catalog_sp.replace(new CoordsCollision(11 * Tile.TILE_WIDTH, 460, 40, 50),0);
        catalog_sp.replace(new CoordsCollision(12 * Tile.TILE_WIDTH, 460, 40, 50),1);
        catalog_sp.replace(new CoordsCollision(13 * Tile.TILE_WIDTH, 460, 40, 50),2);
        catalog_sp.replace(new CoordsCollision(14 * Tile.TILE_WIDTH, 460, 40, 50),3);
        catalog_sp.replace(new CoordsCollision(15 * Tile.TILE_WIDTH, 460, 40, 50),4);


    }
    public static void Replace3()
    {
        catalog.replace(new CoordsCollision(2* Tile.TILE_WIDTH+20, 475, 255, 15),0);//rockGrnTile
        catalog.replace(new CoordsCollision(6* Tile.TILE_WIDTH+20, 475, 255, 15),1);//rockGrn2Tile

        catalog.replace(new CoordsCollision(-2* Tile.TILE_WIDTH+20, 140, 255, 15),2);//rockGrnTile
        catalog.replace(new CoordsCollision(2* Tile.TILE_WIDTH+20, 140, 255, 15),3);//rockGrn2Tile

        catalog.replace(new CoordsCollision(19* Tile.TILE_WIDTH+20, 240, 255, 15),4);//rockGrnTile
        catalog.replace(new CoordsCollision(23* Tile.TILE_WIDTH+20, 240, 255, 15),5);//rockGrn2Tile

        catalog.replace(new CoordsCollision(4 * Tile.TILE_WIDTH3-55, 470, 250, 130),6);//groundsTile
        catalog.replace(new CoordsCollision(5 * Tile.TILE_WIDTH3-55, 470, 250, 130),7);//grounds2Tile

        catalog.replace(new CoordsCollision(0* Tile.TILE_WIDTH-20, 380, 80, 60),8);//rock3Tile
        catalog.replace(new CoordsCollision(12* Tile.TILE_WIDTH-30, 380, 80, 60),9);//rock3Tile

        catalog.replace(new CoordsCollision(10 * Tile.TILE_WIDTH , 410, 30, 20),10);//rock1Tile
        catalog.replace(new CoordsCollision(14 * Tile.TILE_WIDTH , 410, 30, 20),11);//rock1Tile
        catalog.replace(new CoordsCollision(11 * Tile.TILE_WIDTH-30 , 300, 30, 20),12);//rock1Tile
        catalog.replace(new CoordsCollision(11 * Tile.TILE_WIDTH-30 , 170, 30, 20),13);//rock1Tile

        catalog.replace(new CoordsCollision(8 * Tile.TILE_WIDTH , 170, 85, 75),14);//fargrounds
        catalog.replace(new CoordsCollision(17 * Tile.TILE_WIDTH , 270, 85, 75),15);//fargrounds

        catalog.replace(new CoordsCollision(8 * Tile.TILE_WIDTH+30 , 340, 40, 40),16);//rock2Tile
        catalog.replace(new CoordsCollision(15 * Tile.TILE_WIDTH+30 , 340, 40, 40),17);//rock2Tile
        catalog.replace(new CoordsCollision(12 * Tile.TILE_WIDTH-15 , 230, 40, 40),18);//rock2Tile

        catalog.replace(new CoordsCollision(0 * Tile.TILE_WIDTH , 1000, 4, 6),19);
        catalog.replace(new CoordsCollision(0* Tile.TILE_WIDTH-10, 1000, 5, 100),20);
        catalog.replace(new CoordsCollision(0 * Tile.TILE_WIDTH , 1000, 5, 6),21);
        catalog.replace(new CoordsCollision(0* Tile.TILE_WIDTH, 1000, 5, 1),22);

        catalog.replace(new CoordsCollision(0, 0, 1, 550),23);//Border Lat
        catalog.replace(new CoordsCollision(0, 0, 1500, 1),24);// Border Up

        catalog_clt.replace(new CoordsCollision(12* Tile.TILE_WIDTH, 355,40,50),0);// potiune basic
        catalog_clt3p.replace(new CoordsCollision(15 * Tile.TILE_WIDTH , 435 ,40,50),0);// potiune 3 puncte
        catalog_clt5p.replace(new CoordsCollision(5 * Tile.TILE_WIDTH , 115,40,50),0);// potiune 5 puncte

        catCKP.replace(new CoordsCollision(0* Tile.TILE_WIDTH-20, 1000, 5, 8),0);//CheckPoint

        catalog_ps.replace(new CoordsCollision(0 * Tile.TILE_WIDTH , 900, 4, 5),0);//Poison
        //.....................................................................................................->SPIKES
        catalog_sp.replace(new CoordsCollision(11 * Tile.TILE_WIDTH-20 , 500, 40, 50),0);
        catalog_sp.replace(new CoordsCollision(12 * Tile.TILE_WIDTH-35 , 500, 40, 50),1);
        catalog_sp.replace(new CoordsCollision(12 * Tile.TILE_WIDTH , 500, 40, 50),2);
        catalog_sp.replace(new CoordsCollision(13 * Tile.TILE_WIDTH-35 , 500, 40, 50),3);
        catalog_sp.replace(new CoordsCollision(13 * Tile.TILE_WIDTH , 500, 40, 50),4);

        catalog_BLOP.replace(new CoordsCollision(0* Tile.TILE_WIDTH+15 , 100, 200, 50),0);
        catalog_BLOP.replace(new CoordsCollision(18* Tile.TILE_WIDTH , 440, 200, 50),1);

        catalog_Sceptre.replace(new CoordsCollision(24* Tile.TILE_WIDTH, 170, 50, 90),0);
        //Tile.sceptreTile.DrawRock(g, 24* Tile.TILE_WIDTH, 170);


    }

    private void InitGame()
    {
        if(st==State.GAME) {
//            wnd = new GameWindow("Etheria", 1500, 550);
            wnd.wndFrame.setSize(1500,550);
        }else
            if(st==State.MENU)
            {
                wnd = new GameWindow("Etheria", 1500, 550);
            }
            /// Este construita fereastra grafica.
        wnd.BuildGameWindow();
        wnd.wndFrame.addKeyListener(keyH);
        wnd.wndFrame.addMouseListener(mouseH);
        cam = new Camera(0,0);
        /// Se incarca toate elementele grafice (dale)
        for(int i=0;i<10;i++){
            paint[i]=true;
            paint2[i]=true;
            paint3[i]=true;
            paint_ps[i]=true;
            paint_ps2[i]=true;
            paint_lives[i]=true;
        }
        Assets.Init();
        Assets.InitPlayer();
        Assets.InitBLOP();
        AddCat1();
    }

    /*! \fn public void run()
        \brief Functia ce va rula in thread-ul creat.

        Aceasta functie va actualiza starea jocului si va redesena tabla de joc (va actualiza fereastra grafica)
     */
    public void run()
    {
            /// Initializeaza obiectul game
        InitGame();
        long oldTime = System.nanoTime();   /*!< Retine timpul in nanosecunde aferent frame-ului anterior.*/
        long curentTime;                    /*!< Retine timpul curent de executie.*/

            /// Apelul functiilor Update() & Draw() trebuie realizat la fiecare 16.7 ms
            /// sau mai bine spus de 60 ori pe secunda.

        final int framesPerSecond   = 60; /*!< Constanta intreaga initializata cu numarul de frame-uri pe secunda.*/
        final double timeFrame      = 1000000000 / framesPerSecond; /*!< Durata unui frame in nanosecunde.*/

            /// Atat timp timp cat threadul este pornit Update() & Draw()
        while (runState == true)
        {
                /// Se obtine timpul curent
            curentTime = System.nanoTime();
                /// Daca diferenta de timp dintre curentTime si oldTime mai mare decat 16.6 ms
            if((curentTime - oldTime) > timeFrame)
            {
                /// Actualizeaza pozitiile elementelor
                try {
                    Update();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                ///camera view
//                if(Player.keyH.rightPressed)
//                {
////                    catalog.update_cat(1,i);
//
//                    if(i>=catalog.index){ i = 0;}
//                }
                //catalog_clt.add(new CoordsCollision(5*Tile.TILE_WIDTH+20- cam.getX(),365,40,50));
                /// Deseneaza elementele grafica in fereastra.
                Draw();
                oldTime = curentTime;
            }
        }

    }

    /*! \fn public synchronized void start()
        \brief Creaza si starteaza firul separat de executie (thread).

        Metoda trebuie sa fie declarata synchronized pentru ca apelul acesteia sa fie semaforizat.
     */
    public synchronized void StartGame()
    {
        if(runState == false)
        {
                /// Se actualizeaza flagul de stare a threadului
            runState = true;
                /// Se construieste threadul avand ca parametru obiectul Game. De retinut faptul ca Game class
                /// implementeaza interfata Runnable. Threadul creat va executa functia run() suprascrisa in clasa Game.
            gameThread = new Thread(this);
                /// Threadul creat este lansat in executie (va executa metoda run())
            gameThread.start();
        }
        else
        {
                /// Thread-ul este creat si pornit deja
            return;
        }

    }

    /*! \fn public synchronized void stop()
        \brief Opreste executie thread-ului.

        Metoda trebuie sa fie declarata synchronized pentru ca apelul acesteia sa fie semaforizat.
     */
    public synchronized void StopGame()
    {
        if(runState == true)
        {
                /// Actualizare stare thread
            runState = false;
                /// Metoda join() arunca exceptii motiv pentru care trebuie incadrata intr-un block try - catch.
            try
            {
                    /// Metoda join() pune un thread in asteptare panca cand un altul isi termina executie.
                    /// Totusi, in situatia de fata efectul apelului este de oprire a threadului.
                gameThread.join();
            }
            catch(InterruptedException ex)
            {
                    /// In situatia in care apare o exceptie pe ecran vor fi afisate informatii utile pentru depanare.
                ex.printStackTrace();
            }
        }
        else
        {
                /// Thread-ul este oprit deja.
            return;
        }
    }

    /*! \fn private void Update()
        \brief Actualizeaza starea elementelor din joc.

        Metoda este declarata privat deoarece trebuie apelata doar in metoda run()
     */

    private void Update() throws SQLException {
        player.update();
        blop1.update();
        blop2.update();
        acid.update();
        acid2.update();

        if(Player.keyH.ESCPressed)
        {
            st=State.MENU;
        }
        if(Player.keyH.TPressed)
        {
            st=State.GAME;
        }
        if(Player.keyH.IPressed)
        {
            st=State.INSTR;
        }
        if(Player.keyH.OPressed)
        {
            st=State.OPT;
        }
        if(Player.cnt_ckp==1)
        {
            st=State.GAME2;
           Replace1();
        }
        if(Player.cnt_ckp==2)
        {
            st=State.GAME3;
            Replace2();
        }
        if((Player.cnt_ckp==3 && (Player.cnt_potiuni + Player.cnt_potiuni2 + Player.cnt_potiuni5p +Player.cnt_potiuni3p)>=10))
        {
            st=State.GAME2_1;
            Replace3();
        }
        if(Player.cnt_lives==1)
        {
            if(cnt_db==0) {
                Score = RetScore();
                ADDScoreDataBASE(Score);
            }
            cnt_db=1;
            st=State.LOST;
        }
        if (Player.cnt_sc==1)
        {
            st=State.DIALOG1;
            if(cnt_db2==0) {
                Score = RetScore();
                ADDScoreDataBASE(Score);
            }
            cnt_db2=1;
        }
        if(Player.keyH.Lv2)
        {
            Player.cnt_sc=0;
            st = State.DIALOG2;
        }
        if(st==State.GAME)
        {
            contorMapa=1;
            if(Player.keyH.ESCPressed)
            {
                st=State.MENU;
            }
        }
        else {
            if (st == State.GAME2) {
                contorMapa = 2;
                if(Player.keyH.ESCPressed)
                {
                    st=State.MENU;
                    Player.cnt_ckp=0;
                }

            } else {
                if (st == State.GAME3) {
                    contorMapa = 3;
                    if(Player.keyH.ESCPressed)
                    {
                        st=State.MENU;
                        Player.cnt_ckp=0;
                    }
                } else {
                    if (st == State.GAME2_1) {
                        contorMapa = 4;
                        if(Player.keyH.ESCPressed)
                        {
                            st=State.MENU;
                            Player.cnt_ckp=0;
                        }
                    }
                }
            }
        }
        if(Player.keyH.CPressed)
        {
            if(contorMapa==1) {
                st=State.GAME;
            }
            if(contorMapa==2) {
                st=State.GAME2;
            }
            if(contorMapa==3) {
                st=State.GAME3;
            }
            if(contorMapa==4) {
                st=State.GAME2_1;
            }
        }

    }

    /*! \fn private void Draw()
        \brief Deseneaza elementele grafice in fereastra coresponzator starilor actualizate ale elementelor.

        Metoda este declarata privat deoarece trebuie apelata doar in metoda run()
     */
    private void Draw()
    {

            /// Returnez bufferStrategy pentru canvasul existent
        bs = wnd.GetCanvas().getBufferStrategy();
            /// Verific daca buffer strategy a fost construit sau nu
        if(bs == null)
        {
                /// Se executa doar la primul apel al metodei Draw()
            try
            {
                    /// Se construieste tripul buffer
                wnd.GetCanvas().createBufferStrategy(3);
                return;
            }
            catch (Exception e)
            {
                    /// Afisez informatii despre problema aparuta pentru depanare.
                e.printStackTrace();
            }
        }
            /// Se obtine contextul grafic curent in care se poate desena.
        g = bs.getDrawGraphics();
            /// Se sterge ce era
        g.clearRect(0, 0, wnd.GetWndWidth(), wnd.GetWndHeight());

            /// operatie de desenare
            // ...............

        if(st==State.GAME) {
            //.....................................................->Statice
            for (int i = 0; i < 16; i++) {
                Tile.skyTile.Draw1(g, i * Tile.TILE_WIDTH1, 0);
                Tile.seaTile.Draw4(g, i * Tile.TILE_HEIGHT3, 350);

            }
            for (int i = 0; i < 16; i++) {
                Tile.cloudsTile.Draw2(g, i * Tile.TILE_WIDTH2, 150);
                Tile.clouds2Tile.Draw2(g, i * Tile.TILE_WIDTH2, 150);
            }

            PaintLives(paint_lives[0],24 * Tile.TILE_WIDTH, 0 );
            PaintLives(paint_lives[1],25 * Tile.TILE_WIDTH, 0 );
            PaintLives(paint_lives[2],26 * Tile.TILE_WIDTH, 0 );
            Tile.moonTile.Draw(g, 3 * Tile.TILE_WIDTH, 50);
            //...................................................................->Dinamice

            Tile.treeTile.DrawTree(g, 19 * Tile.TILE_WIDTH + 20 , 227);
            Tile.treeTile.DrawTree(g, 4 * Tile.TILE_WIDTH + 20, 225);
            //..................................................................->Potiuni
            PaintPotion1(paint[0],5 * Tile.TILE_WIDTH + 20, 365);
            PaintPotion1(paint[1],8 * Tile.TILE_WIDTH + 20, 365);
            PaintPotion1(paint[2],10 * Tile.TILE_WIDTH + 20, 365 );
            PaintPotion1(paint[3], 15* Tile.TILE_WIDTH + 20, 365);
            //...................................................................
            //...................................................................
            Tile.groundsTile.Draw3(g, 1 * Tile.TILE_WIDTH3, 400);
            Tile.grounds2Tile.Draw3(g, 2 * Tile.TILE_WIDTH3 , 400);
            Tile.groundsTile.Draw3(g, 4 * Tile.TILE_WIDTH3, 400);
            Tile.grounds2Tile.Draw3(g, 5 * Tile.TILE_WIDTH3, 400);
            Tile.bridge1Tile.Draw(g, 12 * Tile.TILE_WIDTH, 400);
            Tile.bridge2Tile.Draw(g, 13 * Tile.TILE_WIDTH, 400);
            Tile.bridge2Tile.Draw(g, 14 * Tile.TILE_WIDTH - 15, 400);
            //....................................................................
            //....................................................................
            Tile.rock2Tile.Draw(g, 2 * Tile.TILE_WIDTH - 20 , 420);
            Tile.rock1Tile.Draw(g, 13 * Tile.TILE_WIDTH - 5 , 250);
            Tile.rock1Tile.Draw(g, 26 * Tile.TILE_WIDTH , 250);
            Tile.rock2Tile.Draw(g, 18 * Tile.TILE_WIDTH - 15 , 300);
            Tile.rock2Tile.Draw(g, 11 * Tile.TILE_WIDTH , 225);
            //Tile.rock3Tile.DrawRock(g,27* Tile.TILE_WIDTH-cam.getX(), 330);
            //....................................................................
            Tile.fargroundsTile.DrawRock(g, 15 * Tile.TILE_WIDTH , 270);
            Tile.fargroundsTile.DrawRock(g, 28 * Tile.TILE_WIDTH , 210);
            Tile.fargroundsTile.DrawRock(g, 0 * Tile.TILE_WIDTH - 50 , 370);
            Tile.fargroundsTile.DrawRock(g, 24 * Tile.TILE_WIDTH - 15 , 325);
            Tile.fargroundsTile.DrawRock(g, 9 * Tile.TILE_WIDTH - 15 , 165);
            PaintPotion1(paint[4],9 * Tile.TILE_WIDTH+5 , 130 );
            PaintPotion3(paint_ps[0],2 * Tile.TILE_WIDTH - 20 , 385 );
            //.....................................................................
            Tile.checkPt.Draw(g, 26 * Tile.TILE_WIDTH , 220);


            player.paintComponent(g);
            player.draw(g);
        }
        else
            if(st==State.MENU)
            {
                Tile.menuBackground.DrawBackground(g,250,0);
                Tile.startButton.DrawButtons(g,250,120);
                Tile.continueButton.DrawButtons(g,263,220);
                Tile.optionsButton.DrawButtons(g,272,320);
                Tile.instructionsButton.DrawButtons(g,282,420);
                player.instructions(g);
            }
            else
                if(st==State.GAME2)
                {
                    for (int i = 0; i < 16; i++) {
                        Tile.skyTile.Draw1(g, i * Tile.TILE_WIDTH1, 0);
                        Tile.seaTile.Draw4(g, i * Tile.TILE_HEIGHT3, 350);

                    }
                    for (int i = 0; i < 16; i++) {
                        Tile.cloudsTile.Draw2(g, i * Tile.TILE_WIDTH2, 150);
                        Tile.clouds2Tile.Draw2(g, i * Tile.TILE_WIDTH2, 150);
                    }

                    PaintLives(paint_lives[0],24 * Tile.TILE_WIDTH, 0 );
                    PaintLives(paint_lives[1],25 * Tile.TILE_WIDTH, 0 );
                    PaintLives(paint_lives[2],26 * Tile.TILE_WIDTH, 0 );
                    Tile.moonTile.Draw(g, 3 * Tile.TILE_WIDTH, 50);
                    Tile.rock1Tile.Draw(g,5 * Tile.TILE_WIDTH-30 , 400);
                    Tile.rock1Tile.Draw(g,5 * Tile.TILE_WIDTH-30 , 410);
                    Tile.rock1Tile.Draw(g,5 * Tile.TILE_WIDTH-30 , 420);
                    Tile.treeTile.DrawTree(g, 5 * Tile.TILE_WIDTH + 20 , 215);
                    Tile.grassGrounds.Draw2(g,0 * Tile.TILE_WIDTH , 410);
                    Tile.crystalTile.DrawRock(g, 0 * Tile.TILE_WIDTH + 20 , 450);
                    Tile.groundsSmall1.DrawTree(g, 3 * Tile.TILE_WIDTH, 370);
                    Tile.groundsSmall2.DrawTree(g, 7 * Tile.TILE_WIDTH-30, 390);
                    Tile.fargroundsTile.DrawRock(g, 0 * Tile.TILE_WIDTH , 240);
                    Tile.fargroundsTile.DrawRock(g, 23 * Tile.TILE_WIDTH-20 , 380);
                    Tile.fargroundsTile.DrawRock(g, 26 * Tile.TILE_WIDTH , 240);
                    Tile.rock1Tile.Draw(g,25 * Tile.TILE_WIDTH-30 , 305);
                    Tile.rock2Tile.Draw(g,2 * Tile.TILE_WIDTH , 270);
                    Tile.rock1Tile.Draw(g,3 * Tile.TILE_WIDTH , 310);
                    Tile.treeTile.DrawTree(g, 18 * Tile.TILE_WIDTH + 20 , 215);
                    Tile.grassGrounds.Draw2(g,10 * Tile.TILE_WIDTH-20 , 410);
                    Tile.groundsSmall1.DrawTree(g, 16* Tile.TILE_WIDTH, 370);
                    Tile.groundsSmall2.DrawTree(g, 20 * Tile.TILE_WIDTH-30, 390);
                    Tile.rock3Tile.DrawRock(g, 12* Tile.TILE_WIDTH+20, 250);
                    PaintPotion1(paint2[0], 13* Tile.TILE_WIDTH, 220);
                    Tile.rock2Tile.Draw(g,10 * Tile.TILE_WIDTH-20 , 320);
                    Tile.rock2Tile.Draw(g,16 * Tile.TILE_WIDTH-20 , 320);
                    Tile.checkPt.Draw(g, 23 * Tile.TILE_WIDTH -20, 360);
                    PaintPotion3(paint_ps[0],6 * Tile.TILE_WIDTH  , 365 );

                    player.paintComponent(g);
                    player.draw(g);
                }
                else
                    if(st==State.GAME3)
                    {
                        for (int i = 0; i < 16; i++) {
                            Tile.skyTile.Draw1(g, i * Tile.TILE_WIDTH1, 0);
                            Tile.seaTile.Draw4(g, i * Tile.TILE_HEIGHT3, 350);

                        }
                        for (int i = 0; i < 16; i++) {
                            Tile.cloudsTile.Draw2(g, i * Tile.TILE_WIDTH2, 150);
                            Tile.clouds2Tile.Draw2(g, i * Tile.TILE_WIDTH2, 150);
                        }
                        PaintLives(paint_lives[0],24 * Tile.TILE_WIDTH, 0 );
                        PaintLives(paint_lives[1],25 * Tile.TILE_WIDTH, 0 );
                        PaintLives(paint_lives[2],26 * Tile.TILE_WIDTH, 0 );
                        Tile.moonTile.Draw(g, 3 * Tile.TILE_WIDTH, 50);

                        Tile.rock3Tile.DrawRock(g, 0* Tile.TILE_WIDTH+20, 355);
                        Tile.bridge1Tile.Draw(g, 10 * Tile.TILE_WIDTH+30, 485);
                        Tile.crystalTile.DrawTree(g, 4 * Tile.TILE_WIDTH + 20 , 330);
                        Tile.crystalTile.DrawTree(g, 20 * Tile.TILE_WIDTH + 20 , 330);
                        Tile.rockGrnTile.Draw3(g, 2* Tile.TILE_WIDTH+20, 435);
                        Tile.rockGrn2Tile.Draw3(g, 6* Tile.TILE_WIDTH+20, 435);
                        Tile.rockGrnTile.Draw3(g, 16* Tile.TILE_WIDTH+20, 435);
                        Tile.rockGrn2Tile.Draw3(g, 20* Tile.TILE_WIDTH+20, 435);
                        Tile.bridge1Tile.Draw(g, 10 * Tile.TILE_WIDTH+30, 485);
                        Tile.bridge1Tile.Draw(g, 11 * Tile.TILE_WIDTH, 485);
                        Tile.bridge2Tile.Draw(g, 12 * Tile.TILE_WIDTH, 485);
                        Tile.bridge2Tile.Draw(g, 13 * Tile.TILE_WIDTH - 15, 485);
                        Tile.bridge2Tile.Draw(g, 13 * Tile.TILE_WIDTH +30, 485);
                        Tile.bridge1Tile.Draw(g, 14 * Tile.TILE_WIDTH, 485);
                        Tile.bridge2Tile.Draw(g, 15 * Tile.TILE_WIDTH, 485);
                        Tile.bridge2Tile.Draw(g, 16 * Tile.TILE_WIDTH - 15, 485);
                        Tile.rock2Tile.Draw(g,4* Tile.TILE_WIDTH , 310);
                        Tile.rock3Tile.DrawRock(g, 7* Tile.TILE_WIDTH, 295);
                        Tile.rock1Tile.Draw(g,10 * Tile.TILE_WIDTH , 280);
                        Tile.rock1Tile.Draw(g,12 * Tile.TILE_WIDTH , 280);
                        PaintPotion1(paint3[0],12 * Tile.TILE_WIDTH , 240 );
                        Tile.rock1Tile.Draw(g,14 * Tile.TILE_WIDTH , 280);
                        Tile.rock1Tile.Draw(g,16 * Tile.TILE_WIDTH , 280);
                        Tile.rock3Tile.DrawRock(g, 19* Tile.TILE_WIDTH-10, 295);
                        Tile.rock2Tile.Draw(g,22 * Tile.TILE_WIDTH , 310);
                        Tile.rock3Tile.DrawRock(g, 25* Tile.TILE_WIDTH, 355);
                        Tile.portalTile.DrawRock(g, 25* Tile.TILE_WIDTH+20, 310);
                        PaintP3P(paintP3P,14 * Tile.TILE_WIDTH , 240 );
                        PaintP5P(paintP5P,16 * Tile.TILE_WIDTH , 240);
                        //PaintPotion3(paint_ps[0],13 * Tile.TILE_WIDTH +30, 465 );
                        Tile.spikesTile.Draw(g, 11 * Tile.TILE_WIDTH , 460);
                        Tile.spikesTile.Draw(g, 12 * Tile.TILE_WIDTH , 460);
                        Tile.spikesTile.Draw(g, 13 * Tile.TILE_WIDTH , 460);
                        Tile.spikesTile.Draw(g, 14 * Tile.TILE_WIDTH , 460);
                        Tile.spikesTile.Draw(g, 15 * Tile.TILE_WIDTH , 460);

                        player.paintComponent(g);
                        player.draw(g);
                    }
                    else
                        if(st==State.INSTR)
                            Tile.instrBack.DrawBackground(g,250,0);
                        else
                            if(st==State.LOST) {
                                Tile.lostBack.DrawBackground(g, 250, 0);
                                player.points(g);
                            }
                            else
                                if(st==State.GAME2_1)
                                {
                                    Tile.lvl2_1Bk.DrawBackground2(g,0,0);
                                    PaintLives(paint_lives[0],24 * Tile.TILE_WIDTH, 0 );
                                    PaintLives(paint_lives[1],25 * Tile.TILE_WIDTH, 0 );
                                    PaintLives(paint_lives[2],26 * Tile.TILE_WIDTH, 0 );
                                    //...........................................................->floating effect
                                    Tile.rock3Tile.DrawRock(g, 19* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 20* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 21* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 22* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 23* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 24* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 25* Tile.TILE_WIDTH+30, 250);
                                    Tile.rock3Tile.DrawRock(g, 26* Tile.TILE_WIDTH, 250);
                                    //............................................................
                                    Tile.tree2Tile.DrawTree(g,5 * Tile.TILE_WIDTH-15 , 385);
                                    Tile.rockGrnTile.Draw3(g, 2* Tile.TILE_WIDTH+20, 435);
                                    Tile.rockGrn2Tile.Draw3(g, 6* Tile.TILE_WIDTH+20, 435);
                                    //...........................................................->floating effect
                                    Tile.rock3Tile.DrawRock(g, -2* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, -1* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, 0* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, 1* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, 2* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, 3* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, 4* Tile.TILE_WIDTH+30, 150);
                                    Tile.rock3Tile.DrawRock(g, 5* Tile.TILE_WIDTH, 150);
                                    //............................................................
                                    Tile.rockGrnTile.Draw3(g, -2* Tile.TILE_WIDTH+20, 100);
                                    Tile.rockGrn2Tile.Draw3(g, 2* Tile.TILE_WIDTH+20, 100);
                                    Tile.tree2Tile.DrawTree(g,22 * Tile.TILE_WIDTH-15 , 150);
                                    Tile.rockGrnTile.Draw3(g, 19* Tile.TILE_WIDTH+20, 200);
                                    Tile.rockGrn2Tile.Draw3(g, 23* Tile.TILE_WIDTH+20, 200);
                                    Tile.tree2Tile.DrawTree(g,18 * Tile.TILE_WIDTH-15 , 390);
                                    Tile.groundsTile.Draw3(g, 4 * Tile.TILE_WIDTH3-55, 470);
                                    Tile.grounds2Tile.Draw3(g, 5 * Tile.TILE_WIDTH3-55, 470);
                                    Tile.spikesTile.Draw(g, 11 * Tile.TILE_WIDTH-20 , 500);
                                    Tile.spikesTile.Draw(g, 12 * Tile.TILE_WIDTH-35 , 500);
                                    Tile.spikesTile.Draw(g, 12 * Tile.TILE_WIDTH , 500);
                                    Tile.spikesTile.Draw(g, 13 * Tile.TILE_WIDTH-35 , 500);
                                    Tile.spikesTile.Draw(g, 13 * Tile.TILE_WIDTH , 500);
                                    Tile.rock3Tile.DrawRock(g, 0* Tile.TILE_WIDTH-20, 380);
                                    Tile.rock3Tile.DrawRock(g, 12* Tile.TILE_WIDTH-30, 380);
                                    Tile.rock1Tile.Draw(g,10 * Tile.TILE_WIDTH , 410);
                                    Tile.rock1Tile.Draw(g,14 * Tile.TILE_WIDTH , 410);
                                    Tile.rock1Tile.Draw(g,11 * Tile.TILE_WIDTH-30 , 300);
                                    Tile.rock1Tile.Draw(g,11 * Tile.TILE_WIDTH-30 , 170);
                                    Tile.fargroundsTile.DrawRock(g, 8 * Tile.TILE_WIDTH , 170);
                                    Tile.fargroundsTile.DrawRock(g, 17 * Tile.TILE_WIDTH , 270);
                                    Tile.rock2Tile.Draw(g,8 * Tile.TILE_WIDTH+30 , 340);
                                    Tile.rock2Tile.Draw(g,15 * Tile.TILE_WIDTH+30 , 340);
                                    Tile.rock2Tile.Draw(g,12 * Tile.TILE_WIDTH-15 , 230);
                                    Tile.sceptreTile.DrawRock(g, 24* Tile.TILE_WIDTH, 170);
                                    Tile.DaevaTile.DrawDaeva(g, 26* Tile.TILE_WIDTH, 195);
                                    PaintPotion1(paint_lv2,12* Tile.TILE_WIDTH, 355);
                                    PaintP3P(paintP3P_2,15 * Tile.TILE_WIDTH , 435 );
                                    PaintP5P(paintP5P_2,5 * Tile.TILE_WIDTH , 115);

                                    player.paintComponent(g);
                                    player.draw(g);
                                    blop1.draw(g);
                                    acid.draw(g);
                                    blop2.draw(g);
                                    acid2.draw(g);
                                }
                                else if(st==State.DIALOG1)
                                {
                                    Tile.dialog_1.DrawBackground(g,250, 0);
                                    player.paintNextKey(g);
                                }
                                else
                                    if(st==State.DIALOG2)
                                    {
                                        Tile.dialog_2.DrawBackground(g,250, 0);
                                        player.paintEnd(g);
                                    }
                                    else
                                        if(st==State.OPT)
                                        {
                                            Tile.optionsBackground.DrawBackground(g,250, 0);
                                        }

        //g.drawRect(1 * Tile.TILE_WIDTH, 1 * Tile.TILE_HEIGHT, Tile.TILE_WIDTH, Tile.TILE_HEIGHT)


            // end operatie de desenare
            /// Se afiseaza pe ecran
        bs.show();

            /// Elibereaza resursele de memorie aferente contextului grafic curent (zonele de memorie ocupate de
            /// elementele grafice ce au fost desenate pe canvas).
        g.dispose();
    }
    public int RetScore()
    {
        int score;
        score=Player.cnt_potiuni+Player.cnt_potiuni2+Player.cnt_potiuni3+Player.cnt_potiuni5p+Player.cnt_potiuni3p+Player.cnt_potiunilv2_3p+Player.cnt_potiunilv2+Player.cnt_potiunilv2_5p;
        return score;
    }
}


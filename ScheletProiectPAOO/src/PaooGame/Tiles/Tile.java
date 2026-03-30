package PaooGame.Tiles;

import java.awt.*;
import java.awt.image.BufferedImage;

/*! \class public class Tile
    \brief Retine toate dalele intr-un vector si ofera posibilitatea regasirii dupa un id.
 */
public class Tile
{
    private static final int NO_TILES   = 100;
    public static Tile[] tiles          = new Tile[NO_TILES];       /*!< Vector de referinte de tipuri de dale.*/

    /// De remarcat ca urmatoarele dale sunt statice si publice. Acest lucru imi permite sa le am incarcate
    /// o singura data in memorie
    // public static Tile grassTile        = new GrassTile(0);     /*!< Dala de tip iarba*/
    public static Tile lifeTile        = new LifeTile(0);     /*!< Dala de tip iarba*/
    public static Tile potion1Tile     = new Potion1Tile(1);     /*!< Dala de tip iarba*/
    public static Tile potion2Tile     = new Potion2Tile(2);
    public static Tile potion3Tile     = new Potion3Tile(3);
    public static Tile mountainTile    = new MountainTile(4);  /*!< Dala de tip munte/piatra*/
    public static Tile waterTile       = new WaterTile(5);     /*!< Dala de tip apa*/
    public static Tile treeTile        = new TreeTile(6);      /*!< Dala de tip copac*/
    public static Tile soilTile        = new SoilTile(7);      /*!< Dala de tip sol/pamant*/
    public static Tile skyTile        = new SkyTile(8);
    public static Tile seaTile        = new SeaTile(9);
    public static Tile cloudsTile        = new CloudsTile(10);
    public static Tile clouds2Tile        = new Clouds2Tile(11);
    public static Tile moonTile        = new MoonTile(12);
    //public static int[] id_frg={13,14,15};
    public static Tile fargroundsTile       = new FarGroundsTile(13);
    public static Tile groundsTile       = new GroundsTile(14);
    public static Tile grounds2Tile       = new Grounds2Tile(15);
    public static Tile rock1Tile       = new Rock1Tile(16);
    public static Tile rock2Tile       = new Rock2Tile(17);
    public static Tile playerRight       = new PlayerRight(17);
    public static Tile bridge1Tile       = new Bridge1Tile(18);
    public static Tile bridge2Tile       = new Bridge2Tile(19);
    public static Tile rock3Tile         =new Rock3Tile(20);
    public static Tile menuBackground=new MenuBackground(21);
    public static Tile startButton=new StartButton(22);
    public static Tile continueButton=new ContinueButton(23);
    public static Tile optionsButton=new OptionsButton(24);
    public static Tile instructionsButton=new InstructionsButton(25);
    public static Tile checkPt=new CheckPoint(26);
    public static Tile groundsSmall1=new GroundSmall1Tile(27);
    public static Tile groundsSmall2=new GroundSmall2Tile(28);
    public static Tile grassGrounds=new GrassGroundTile(29);
    public static Tile crystalTile=new CrystalTile(30);
    public static Tile instrBack=new InstrBackground(31);
    public static Tile lostBack =new LostBackground(32);
    public static Tile rockGrnTile=new RockGroundsTile(33);
    public static Tile rockGrn2Tile=new RockGrounds2Tile(34);
    public static Tile portalTile=new PortalTile(35);
    public static Tile spikesTile= new SpikesTile(36);
    public static Tile potion3pTile=new Potion3pTile(37);
    public static Tile potion5pTile=new Potion5pTile(38);
    public static Tile lvl2_1Bk=new Lvl2_1Background(39);
    public static Tile dialog_1=new Dialog1(40);
    public static Tile dialog_2=new Dialog2(41);
    public static Tile tree2Tile= new Tree2Tile(42);
    public static Tile sceptreTile= new SceptreTile(43);
    public static Tile DaevaTile=new Daeva(44);
    public static Tile optionsBackground=new OptionsBackground(45);
    public Rectangle hitbox1;





    public static final int TILE_WIDTH  = 55;                       /*!< Latimea unei dale.*/
    public static final int TILE_HEIGHT = 55;                       /*!< Inaltimea unei dale.*/

    public static final int TILE_WIDTH1  =100;                       /*!< Latimea unei dale.*/
    public static final int TILE_HEIGHT1 = 350;                       /*!< Inaltimea unei dale.*/

    public static final int TILE_WIDTH2  =400;                       /*!< Latimea unei dale.*/
    public static final int TILE_HEIGHT2 = 200;                       /*!< Inaltimea unei dale.*/

    public static final int TILE_WIDTH3  =200;                       /*!< Latimea unei dale.*/
    public static final int TILE_HEIGHT3 =100;                       /*!< Inaltimea unei dale.*/

    public static final int TILE_WIDTH4  =1000;                       /*!< Latimea unei dale.*/
    public static final int TILE_HEIGHT4 =550;

    protected BufferedImage img;                                    /*!< Imaginea aferenta tipului de dala.*/
    //protected BufferedImage[] img_vec=new BufferedImage[10];           /*!< Imaginea aferenta tipului de dala.*/
    protected final int id;
    public Coord[] m=new Coord[20];
    public int cnt=0;
    //protected final int[] id_vec=new int[10];/*!< Id-ul unic aferent tipului de dala.*/

    /*! \fn public Tile(BufferedImage texture, int id)
        \brief Constructorul aferent clasei.

        \param image Imaginea corespunzatoare dalei.
        \param id Id-ul dalei.
     */
    public Tile(BufferedImage image, int idd)
    {
        img = image;
        id = idd;
        hitbox1=new Rectangle();
        tiles[id] = this;
    }

    /*! \fn public void Update()
        \brief Actualizeaza proprietatile dalei.

     */
    public void initHitbox(int x,int y,int w,int h)
    {
        hitbox1.x=x;
        hitbox1.y=y;
        hitbox1.height=h;
        hitbox1.width=w;
    }

    public void Update()
    {

    }

    /*! \fn public void Draw(Graphics g, int x, int y)
        \brief Deseneaza in fereastra dala.

        \param g Contextul grafic in care sa se realizeze desenarea
        \param x Coordonata x in cadrul ferestrei unde sa fie desenata dala
        \param y Coordonata y in cadrul ferestrei unde sa fie desenata dala
     */
    public void DrawBackground(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH4, TILE_HEIGHT4, null);
        //initHitbox(x,y,TILE_WIDTH, TILE_HEIGHT);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void DrawBackground2(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, 1500, 550, null);
        //initHitbox(x,y,TILE_WIDTH, TILE_HEIGHT);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void Draw(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH, TILE_HEIGHT, null);
//        initHitbox(x,y,TILE_WIDTH, TILE_HEIGHT);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void DrawDaeva(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, 70, 70, null);
//        initHitbox(x,y,TILE_WIDTH, TILE_HEIGHT);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void DrawPotion(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH, TILE_HEIGHT, null);
        m[cnt].x=x;
        m[cnt].y=y;
        cnt++;

        // initHitbox(x,y,TILE_WIDTH, TILE_HEIGHT);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void DrawRock(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH+45, TILE_HEIGHT+45, null);
//         initHitbox(x, y, TILE_WIDTH+45, TILE_HEIGHT+45);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void Draw1(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH1, TILE_HEIGHT1, null);
//        initHitbox(x, y, TILE_WIDTH1, TILE_HEIGHT1);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void Draw2(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH2, TILE_HEIGHT2, null);
//        initHitbox(x, y, TILE_WIDTH2, TILE_HEIGHT2);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void Delete_clt()
    {
        img=null;
    }

    public void DrawTree(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH2-200, TILE_HEIGHT2, null);
//        initHitbox(x, y, TILE_WIDTH2-200, TILE_HEIGHT2);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void DrawButtons(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, 235, 135, null);
//        initHitbox(x, y, TILE_WIDTH2-200, TILE_HEIGHT2);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }
    public void Draw3(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_WIDTH3+70, TILE_HEIGHT3+50, null);
        // initHitbox(x, y, TILE_WIDTH3+70, TILE_HEIGHT3+50);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }

    public void Draw4(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, x, y, TILE_HEIGHT3, TILE_WIDTH3, null);
//        initHitbox(x, y, TILE_WIDTH3, TILE_HEIGHT3);
//        g.setColor(Color.BLACK);
//        g.drawRect(hitbox1.x,hitbox1.y, hitbox1.width,hitbox1.height);
    }

    /*! \fn public boolean IsSolid()
        \brief Returneaza proprietatea de dala solida (supusa coliziunilor) sau nu.
     */
    public boolean IsSolid()
    {
        return false;
    }

    /*! \fn public int GetId()
        \brief Returneaza id-ul dalei.
     */
    public int GetId()
    {
        return id;
    }
}

package PaooGame.Graphics;

import java.awt.image.BufferedImage;

/*! \class public class Assets
    \brief Clasa incarca fiecare element grafic necesar jocului.

    Game assets include tot ce este folosit intr-un joc: imagini, sunete, harti etc.
 */
public class Assets
{
        /// Referinte catre elementele grafice (dale) utilizate in joc.
    public static BufferedImage playerLeft;
    public static BufferedImage life;
    public static BufferedImage potion1;
    public static BufferedImage potion2;
    public static BufferedImage potion3;

    public static BufferedImage playerUp;
    public static BufferedImage playerUp1;
    public static BufferedImage playerDown;
    public static BufferedImage playerDown1;

    public static BufferedImage BLOP1_1;
    public static BufferedImage BLOP1_2;
    public static BufferedImage BLOP1_3;
    public static BufferedImage BLOP1_4;

    public static BufferedImage BLOP2_1;
    public static BufferedImage BLOP2_2;
    public static BufferedImage BLOP2_3;
    public static BufferedImage BLOP2_4;

    public static BufferedImage playerJump1;
    public static BufferedImage playerJump2;
    public static BufferedImage playerJump3;
    public static BufferedImage playerJump4;

    public static BufferedImage playerRight1;
    public static BufferedImage playerRight2;
    public static BufferedImage playerRight3;
    public static BufferedImage playerRight4;

    public static BufferedImage playerLeft1;
    public static BufferedImage playerLeft2;
    public static BufferedImage playerLeft3;
    public static BufferedImage playerLeft4;

    public static BufferedImage playerStandingLeft;
    public static BufferedImage playerStandingRight;

    public static BufferedImage soil;
    public static BufferedImage grass;
    public static BufferedImage mountain;
    public static BufferedImage townGrass;
    public static BufferedImage townGrassDestroyed;
    public static BufferedImage townSoil;
    public static BufferedImage water;
    public static BufferedImage tree;
    public static BufferedImage sky;
    public static BufferedImage sea;
    public static BufferedImage clouds;
    public static BufferedImage clouds2;
    public static BufferedImage grounds;
    public static BufferedImage grounds2;
    public static BufferedImage fargrounds;
    public static BufferedImage moon;
    public static BufferedImage rock1;
    public static BufferedImage rock2;
    public static BufferedImage bridge1;
    public static BufferedImage bridge2;
    public static BufferedImage rock3;
    public static BufferedImage background = ImageLoader.LoadImage("/textures/myst.png");
    public static BufferedImage backgroundLost = ImageLoader.LoadImage("/textures/myst_lost.png");
    public static BufferedImage backgroundInstructions = ImageLoader.LoadImage("/textures/myst_meniu_instructions.png");
    public static BufferedImage backgroundOptions= ImageLoader.LoadImage("/textures/myst_meniu_options.png");
    public static BufferedImage lvl2_1Back=ImageLoader.LoadImage("/textures/myst_lvl2.png");
    public static BufferedImage dialog1=ImageLoader.LoadImage("/textures/dialog1.jpeg");
    public static BufferedImage dialog2=ImageLoader.LoadImage("/textures/dialog2.jpeg");
    public static BufferedImage startB;
    public static BufferedImage optionsB;
    public static BufferedImage continueB;
    public static BufferedImage instructionsB;
    public static BufferedImage checkpt;
    public static BufferedImage ground_small1;
    public static BufferedImage ground_small2;
    public static BufferedImage grass_ground;
    public static BufferedImage crystal;
    public static BufferedImage rock_grounds;
    public static BufferedImage rock_grounds2;
    public static BufferedImage portal;
    public static BufferedImage spikes;
    public static BufferedImage potion3p;
    public static BufferedImage potion5p;
    public static BufferedImage acidBubble;
    public static BufferedImage tree2;
    public static BufferedImage Sceptre;
    public static BufferedImage Daeva_;


    /*! \fn public static void Init()
        \brief Functia initializaza referintele catre elementele grafice utilizate.

        Aceasta functie poate fi rescrisa astfel incat elementele grafice incarcate/utilizate
        sa fie parametrizate. Din acest motiv referintele nu sunt finale.
     */
    public static void Init()
    {
            /// Se creaza temporar un obiect SpriteSheet initializat prin intermediul clasei ImageLoader
        SpriteSheet sheet = new SpriteSheet(ImageLoader.LoadImage("/textures/tile1.png"));
       // SpriteSheet1 sheet1 = new SpriteSheet1(ImageLoader.LoadImage("/textures/tile2.png"));
        SpriteSheet1 sheet2 = new SpriteSheet1(ImageLoader.LoadImage("/textures/tile3.png"));
        SpriteSheet2 sheet3 = new SpriteSheet2(ImageLoader.LoadImage("/textures/tile2.png"));
        SpriteSheet3 sheet4 = new SpriteSheet3(ImageLoader.LoadImage("/textures/tile4.png"));
        SpriteSheet4 sheet5 = new SpriteSheet4(ImageLoader.LoadImage("/textures/tile5.png"));

        //SpriteSheet1 sheet3 = new SpriteSheet1(ImageLoader.LoadImage("/textures/tile4.png"));
            /// Se obtin subimaginile corespunzatoare elementelor necesare.
        //...............................................->GAME
        life = sheet.crop(0, 0);
        potion1 = sheet.crop(1, 0);
        potion2 = sheet.crop(2, 0);
        potion3 = sheet.crop(3, 0);
        townGrass = sheet.crop(0, 1);
        townGrassDestroyed = sheet.crop(1, 1);
        townSoil = sheet.crop(2, 1);
        tree = sheet4.crop(0, 0);
        playerLeft = sheet.crop(0, 2);
        sky=sheet2.crop(0,0);
        sea=sheet2.crop(2,0);
        clouds=sheet3.crop(0,0);
        clouds2=sheet3.crop(1,0);
        grounds=sheet3.crop(2,0);
        grounds2=sheet3.crop(3,0);
        rock_grounds=sheet3.crop(2,1);
        rock_grounds2=sheet3.crop(3,1);
        moon=sheet.crop(1,1);
        rock1=sheet.crop(0,1);
        rock2=sheet.crop(2,1);
        fargrounds = sheet4.crop(1, 0);
        rock3 = sheet4.crop(2, 0);
        checkpt=sheet4.crop(3,0);
        ground_small1 =sheet4.crop(0,1);
        ground_small2 =sheet4.crop(0,2);
        portal=sheet4.crop(0,3);
        bridge1=sheet.crop(3,1);
        bridge2=sheet.crop(4,1);
        grass_ground=sheet3.crop(0,1);
        crystal=sheet4.crop(4,0);
        spikes=sheet.crop(9,1);
        potion3p=sheet.crop(0,2);
        potion5p=sheet.crop(1,2);
        tree2=sheet4.crop(0,4);
        Sceptre=sheet.crop(3,2);
        Daeva_=sheet.crop(4,2);
        //...............................................->MENU
        startB=sheet5.crop(0,0);
        continueB=sheet5.crop(1,0);
        optionsB=sheet5.crop(2,0);
        instructionsB=sheet5.crop(3,0);




    }
    public static void InitPlayer()
    {
        SpriteSheet PlayerSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/tile1.png"));
        playerRight1 = PlayerSheet.crop(5,0);
        playerRight2 = PlayerSheet.crop(6, 0);
        playerRight3 = PlayerSheet.crop(7, 0);
        playerRight4 = PlayerSheet.crop(8, 0);

        playerLeft1 = PlayerSheet.crop(8,1);
        playerLeft2 = PlayerSheet.crop(7, 1);
        playerLeft3 = PlayerSheet.crop(6, 1);
        playerLeft4 = PlayerSheet.crop(5, 1);

        playerStandingLeft=PlayerSheet.crop(8,1);
        playerStandingRight=PlayerSheet.crop(5,0);

        playerUp=PlayerSheet.crop(16,0);
        playerUp1=PlayerSheet.crop(17,0);

        playerDown=PlayerSheet.crop(17,0);
        playerDown1=PlayerSheet.crop(16,0);

        playerJump1 = PlayerSheet.crop(10, 0);
        playerJump2 = PlayerSheet.crop(11, 0);
        playerJump3 = PlayerSheet.crop(12, 0);
        playerJump4 = PlayerSheet.crop(13, 0);
    }
    public static void InitBLOP()
    {
        SpriteSheet BLOPSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/tile1.png"));
        BLOP1_1=BLOPSheet.crop(0,3);
        BLOP1_2=BLOPSheet.crop(1,3);
        BLOP1_3=BLOPSheet.crop(2,3);
        BLOP1_4=BLOPSheet.crop(3,3);

        BLOP2_1=BLOPSheet.crop(11,3);
        BLOP2_2=BLOPSheet.crop(10,3);
        BLOP2_3=BLOPSheet.crop(9,3);
        BLOP2_4=BLOPSheet.crop(9,3);

        acidBubble=BLOPSheet.crop(2,2);
    }
}

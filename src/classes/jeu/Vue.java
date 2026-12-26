package classes.jeu;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import SousClassesTourelle.Tourelle;
import classes.troupes.Troupe;
import librairies.StdDraw;

public class Vue {
    private static final String DOSSIER = "src/ressources/images/images/";
    private static final int SOL_Y = 120;
    public Vue() { // prépare la fenêtre une seule fois
        StdDraw.setCanvasSize(1200, 600);
        StdDraw.setXscale(0, 1152);
        StdDraw.setYscale(0, 648);
        StdDraw.enableDoubleBuffering();
    }
    private String miroir(String chemin) {
        String cheminMiroir = chemin.replace(".png", "_miroir.png");
        File sortie = new File(cheminMiroir);

        if (!sortie.exists()) {
            try {
                BufferedImage image = ImageIO.read(new File(chemin));
                int l = image.getWidth();
                int h = image.getHeight();
                BufferedImage resultat = new BufferedImage(l, h, BufferedImage.TYPE_INT_ARGB);

                Graphics2D g = resultat.createGraphics();
                g.drawImage(image, l, 0, -l, h, null); // largeur négative = miroir
                g.dispose();

                ImageIO.write(resultat, "png", sortie);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return cheminMiroir;
    }

    public void dessiner(Jeu jeu) {
        deplacerCamera();
        StdDraw.clear();
        double centre  = Jeu.LARGEUR_MONDE / 2 - cameraX;
        // ciel : fixe
        StdDraw.picture(centre, 324, DOSSIER + "blue_sky.png", Jeu.LARGEUR_MONDE, 648);

        // décor : deux images côte à côte
        StdDraw.picture(centre, 150,DOSSIER + "background.png", Jeu.LARGEUR_MONDE, 300);
        dessinerBase(jeu.getBase(Camp.JOUEUR));
        dessinerBase(jeu.getBase(Camp.ADVERSE));
        dessinerTourelles(jeu.getBase(Camp.JOUEUR));
        dessinerTourelles(jeu.getBase(Camp.ADVERSE));
        
        // troupes
        dessinerTroupes(jeu);
        StdDraw.show();
    }

    private void dessinerBase(Base b) {
        double x = b.getPosition();

        // bases
        String chemin = DOSSIER + b.getImage();
        if (b.getCamp() == Camp.ADVERSE) {
                chemin = miroir(chemin);
            }
        StdDraw.picture(x - cameraX, 150,chemin , 160, 150);
        
        // la barre de pv
        double ratio = b.getpv() / b.getpvMax();
        double largeur = 80 * ratio;
        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.filledRectangle(x - cameraX , 250, largeur / 2, 8);

        // OR et Xp
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.text(x - cameraX, 280, "Or : " + b.getor());
        StdDraw.text(x - cameraX, 300, "XP : " + b.getxp());

    }
    private void dessinerTroupes(Jeu jeu){
        //affiche les troupes en bleu pour joueur et rouge pour adversaire
        for (Troupe t : jeu.getTroupes()) {
            String chemin = DOSSIER + t.getImage();
            if (t.getCamp() == Camp.ADVERSE) {
                chemin = miroir(chemin);
            }
            StdDraw.picture(t.getPosition() - cameraX,SOL_Y, chemin, 40, 60);
        }
    }
    private double cameraX = 0;   // bord gauche de la partie visible

    private void deplacerCamera() {
        double souris = StdDraw.mouseX();
        if (souris < 100) cameraX -= 50;
        if (souris > 1052) cameraX += 50;
        cameraX = Math.max(0, Math.min(cameraX, Jeu.LARGEUR_MONDE - 1152));
    }
    private void dessinerTourelles(Base b) {
        double y = 240;                       // hauteur de la première
        for (Tourelle t : b.getTourelles()) {
            String chemin = DOSSIER + t.getImage();
            if (b.getCamp() == Camp.ADVERSE) {
                chemin = miroir(chemin);
            }
            StdDraw.picture(b.getPosition() - cameraX, y, chemin, 60, 40);
            y += 45;                          // la suivante au-dessus
        }
    }

    
}

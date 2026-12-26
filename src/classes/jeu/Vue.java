package classes.jeu;

import classes.troupes.Troupe;
import librairies.StdDraw;

public class Vue {
    private static final String DOSSIER = "src/ressources/images/images/";
    public Vue() { // prépare la fenêtre une seule fois
        StdDraw.setCanvasSize(1200, 600);
        StdDraw.setXscale(0, 1200);
        StdDraw.setYscale(0, 600);
        StdDraw.enableDoubleBuffering();
    }

    public void dessiner(Jeu jeu) {
        deplacerCamera();
        StdDraw.clear();

        // ciel : fixe
        StdDraw.picture(576, 324, DOSSIER + "blue_sky.png", 1152, 648);

        // décor : deux images côte à côte
        StdDraw.picture(Jeu.LARGEUR_MONDE / 2 - cameraX, 150,DOSSIER + "background.png", Jeu.LARGEUR_MONDE, 300);
        dessinerBase(jeu.getBase(Camp.JOUEUR));
        dessinerBase(jeu.getBase(Camp.ADVERSE));
        
        // troupes
        dessinerTroupes(jeu);
        StdDraw.show();
    }

    private void dessinerBase(Base b) {
        double x = b.getPosition();

        // bases
        StdDraw.picture(b.getPosition() - cameraX, 225,DOSSIER + "bases/cave/base/base.png", 160, 150);
        
        // la barre de pv
        double ratio = b.getpv() / b.getpvMax();
        double largeur = 80 * ratio;
        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.filledRectangle(x - 40 + largeur / 2, 250, largeur / 2, 8);

        // OR et Xp
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.text(x, 280, "Or : " + b.getor());
        StdDraw.text(x, 300, "XP : " + b.getxp());

    }
    private void dessinerTroupes(Jeu jeu){
        //affiche les troupes en bleu pour joueur et rouge pour adversaire
        for (Troupe t : jeu.getTroupes()) {
            if (t.getCamp() == Camp.JOUEUR) {
                StdDraw.picture(t.getPosition(), 180, DOSSIER + t.getImage(), 40, 60);
            } else {
                StdDraw.picture(t.getPosition(), 180, DOSSIER + t.getImage(), 40, 60);
            }
        }
    }
    private double cameraX = 0;   // bord gauche de la partie visible

    private void deplacerCamera() {
        double souris = StdDraw.mouseX();
        if (souris < 100) cameraX -= 15;
        if (souris > 1052) cameraX += 15;
        cameraX = Math.max(0, Math.min(cameraX, Jeu.LARGEUR_MONDE - 1152));
    }

    
}

package classes.jeu;

import classes.troupes.Troupe;
import librairies.StdDraw;

public class Vue {
    public Vue() { // prépare la fenêtre une seule fois
        StdDraw.setCanvasSize(1200, 600);
        StdDraw.setXscale(0, 1200);
        StdDraw.setYscale(0, 600);
        StdDraw.enableDoubleBuffering();
    }

    public void dessiner(Jeu jeu) {
        StdDraw.clear();
        StdDraw.line(0, 150, 1200, 150); // le sol
        dessinerBase(jeu.getBase(Camp.JOUEUR));
        dessinerBase(jeu.getBase(Camp.ADVERSE));
        dessinerTroupes(jeu);
        StdDraw.show();
    }

    private void dessinerBase(Base b) {
        double x = b.getPosition();

        // la base
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.filledSquare(x, 190, 40);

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
                StdDraw.setPenColor(StdDraw.BLUE);
            } else {
                StdDraw.setPenColor(StdDraw.RED);
            }
        StdDraw.filledSquare(t.getPosition(), 165, 15);
        }
        StdDraw.setPenColor(StdDraw.BLACK);
    }
    private static final String DOSSIER = "ressources/images/";

    public void dessiner(Jeu jeu) {
        StdDraw.clear();

        // 1. le fond : centre de la fenêtre, pleine taille
        StdDraw.picture(576, 324, DOSSIER + "fond.png", 1152, 648);

        // 2. les bases
        StdDraw.picture(80, 225, DOSSIER + "base_joueur.png", 160, 150);
        StdDraw.picture(1072, 225, DOSSIER + "base_adverse.png", 160, 150);

        // 3. les troupes
        for (Troupe t : jeu.getTroupes()) {
            StdDraw.picture(t.getPosition(), 180, DOSSIER + t.getImage(), 40, 60);
        }

        StdDraw.show();
}
}

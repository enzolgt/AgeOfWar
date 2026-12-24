package classes.jeu;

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
}

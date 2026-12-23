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
        StdDraw.line(0, 150, 1200, 150);     // le sol
        StdDraw.filledSquare(80, 190, 40);   // base du joueur
        StdDraw.filledSquare(1120, 190, 40); // base adverse
        StdDraw.show();
    }
}

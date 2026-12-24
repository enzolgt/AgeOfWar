package classes.jeu;

import classes.troupes.unites.Clubman;
import librairies.StdDraw;

public class MoteurJeu {
    private final Jeu jeu;
    private final Vue vue;

    public MoteurJeu() {
        this.jeu = new Jeu();
        this.vue = new Vue();
    }

    public void boucle() {
        double dt = 0.02; // 20 ms
        while (!jeu.verifierFin()) {
            gererClics();
            jeu.update(dt);
            vue.dessiner(jeu);
            StdDraw.pause(20);
        }
    }

    private void gererClics() {
        while (StdDraw.hasNextKeyTyped()) {
            char c = StdDraw.nextKeyTyped();
            if (c == 'a') {
                jeu.ajouter(new Clubman(Camp.JOUEUR));
            } else if (c == 'e') {
                jeu.ajouter(new Clubman(Camp.ADVERSE));
            }
        }
    }
}
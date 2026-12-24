package classes.jeu;

import java.util.ArrayList;
import java.util.List;

import classes.troupes.Troupe;

public class Jeu {
    private Base joueur;
    private Base adverse;
    private List<Troupe> troupes;
    private List<Projectile> projectiles;

    public Jeu() {
        this.joueur = new Base(Camp.JOUEUR, 80);
        this.adverse = new Base(Camp.ADVERSE, 1120);
        this.troupes = new ArrayList<Troupe>();
        this.projectiles = new ArrayList<Projectile>();
    }

    public boolean verifierFin() {
        return joueur.estDetruite() || adverse.estDetruite();
    }

    public void update(double dt) {
        joueur.update(dt, this);
        adverse.update(dt, this);
    }

    public void ajouter(Troupe t) {
    }

    public void ajouter(Projectile p) {
    }

    public Base getBase(Camp c) {
        if (c == Camp.JOUEUR) {
            return joueur;
        }
        return adverse;

    }

    public Cible cibleDevant(Troupe t) {
        return null;
    }

    public double distanceLibre(Troupe t) {
        return 0.0;
    }
}

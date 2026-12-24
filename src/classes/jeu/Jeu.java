package classes.jeu;

import java.util.ArrayList;
import java.util.List;

import classes.troupes.Troupe;

public class Jeu {
    private Base joueur;
    private Base adverse;
    private final List<Troupe> troupes;
    private final List<Projectile> projectiles;
    private static final double ECART = 40;

    public Jeu() {
        this.joueur = new Base(Camp.JOUEUR, 80);
        this.adverse = new Base(Camp.ADVERSE, 1120);
        this.troupes = new ArrayList<>();
        this.projectiles = new ArrayList<>();
    }

    public boolean verifierFin() {
        return joueur.estDetruite() || adverse.estDetruite();
    }

    public void update(double dt) {
        joueur.update(dt, this);
        adverse.update(dt, this);
        for (Troupe t : troupes) {
            t.update(dt, this);
        }
    }

    public void ajouter(Troupe t) { troupes.add(t); }

    public double distanceLibre(Troupe t) {
        Base ennemie = getBase(t.getCamp().adverse());
        double libre = Math.abs(ennemie.getPosition() - t.getPosition()) - ECART;
        for (Troupe autre : troupes) {
            double d = (autre.getPosition() - t.getPosition()) * t.getCamp().direction();
            if (autre != t && d > 0) {
                libre = Math.min(libre, d - ECART);
            }
        }
        return Math.max(0, libre);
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
    public List<Troupe> getTroupes() { return troupes; }

    
}

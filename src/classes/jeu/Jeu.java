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
    public static final double LARGEUR_MONDE = 1900;
    

    public Jeu() {
        this.joueur = new Base(Camp.JOUEUR);
        this.adverse = new Base(Camp.ADVERSE);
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
        // on recupere l'or et l'exp quand une troupe du camp adverse est à 0pv
        for (Troupe t : troupes) {
            if (t.estDetruite()) {
                getBase(t.getCamp().adverse()).recevoirRecompense(t.getRecompenseXp(), t.getRecompenseOr());
            }
        }
        // on supprime les troupes à 0 pv
        for (int i = 0; i < troupes.size(); i++) {
            if (troupes.get(i).estDetruite()) {
                troupes.remove(i);
                i--; // on revérifie cette case
    }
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
    Cible cible = getBase(t.getCamp().adverse()); // la base par défaut
    for (Troupe autre : troupes) {
        if (autre.getCamp() != t.getCamp() && !autre.estDetruite()
                && Math.abs(autre.getPosition() - t.getPosition())
                   < Math.abs(cible.getPosition() - t.getPosition())) {
            cible = autre;
        }
    }
    return cible;
}
    public List<Troupe> getTroupes() { return troupes; }

    
}

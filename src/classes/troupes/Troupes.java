package classes.troupes;

import classes.jeu.Cible;
import classes.jeu.Jeu;

public abstract class Troupes implements Cible {
    protected int cout;
    protected int degats;
    protected int pv;
    protected double cadence;        // secondes entre deux attaques
    protected double tempsProd;      // secondes de production
    protected int portee;
    protected int recompenseOr;
    protected int recompenseXp;
    protected double position;
    protected double vitesse;        // pixels par seconde
    protected int direction;         // +1 : vers la droite (joueur), -1 : vers la gauche (adverse)
    protected double chrono;         // temps écoulé depuis la dernière attaque

    public Troupes(int cout, int degats, int pv, double cadence, double tempsProd,int portee, int recompenseOr, int recompenseXp,double position, double vitesse, int direction) {
        this.cout = cout;
        this.degats = degats;
        this.pv = pv;
        this.cadence = cadence;
        this.tempsProd = tempsProd;
        this.portee = portee;
        this.recompenseOr = recompenseOr;
        this.recompenseXp = recompenseXp;
        this.position = position;
        this.vitesse = vitesse;
        this.direction = direction;
        this.chrono = 0;
    }
    public void avancer(double dt) {
    position += direction * vitesse * dt;   // direction : +1 joueur, -1 adverse
}
    public boolean aPortee(Cible c) {
        return Math.abs(c.getPosition() - position) <= portee;
    }
    public abstract void attaquer(Cible cible);
    public void update(double dt, Jeu jeu) {
        chrono += dt;

        Cible cible = jeu.cibleDevant(this);
        if (cible != null && aPortee(cible)) {
            // en combat : immobile, on attaque à la cadence de l'unité
            if (chrono >= cadence) {
                attaquer(cible);
                chrono -= cadence;
            }
        } else if (!jeu.bloquee(this)) {
            avancer(dt);
        }
        // sinon : bloquée par une autre unité, on attend
    }


}

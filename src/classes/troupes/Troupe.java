package classes.troupes;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;

public abstract class Troupe implements Cible {
    protected Camp camp;
    protected double position, vitesse;
    protected int pv, degats, portee;
    protected double cadence, chrono;
    protected int cout;
    protected double tempsProd;
    protected int recompenseXp,recompenseOr;
    protected Troupe(Camp camp,int position, int cout, int pv, int degats, double cadence,
                     double tempsProd, int recompenseXp, int recompenseOr, int portee) {
        this.camp = camp;
        this.position = position;
        this.cout = cout;
        this.pv = pv;
        this.degats = degats;
        this.cadence = cadence;
        this.tempsProd = tempsProd;
        this.recompenseXp = recompenseXp;
        this.recompenseOr = recompenseOr;
        this.portee = portee;
    }
    public void update(double dt, Jeu jeu){}
    public void avancer(double dt){}
    public abstract void attaquer(Cible c, Jeu jeu);
}
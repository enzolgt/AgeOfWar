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
    protected Troupe(Camp camp, double vitesse, int cout, int pv, int degats, double cadence,
                     double tempsProd, int recompenseXp, int recompenseOr, int portee) {
        this.camp = camp;
        this.vitesse = vitesse;
        this.position = (camp == Camp.JOUEUR) ? 80 : 1072;
        this.cout = cout;
        this.pv = pv;
        this.degats = degats;
        this.cadence = cadence;
        this.tempsProd = tempsProd;
        this.recompenseXp = recompenseXp;
        this.recompenseOr = recompenseOr;
        this.portee = portee;
    }
    public double getPosition() { return position; }
    public Camp getCamp() { return camp; }
    public void subirDegats(int d) { pv = Math.max(0, pv - d); }
    public boolean estDetruite() { return pv <= 0; }
    public int getCout() { return cout; }
    public double getTempsProd() { return tempsProd; }
    public int getRecompenseXp() { return recompenseXp; }
    public int getRecompenseOr() { return recompenseOr; }

    public void update(double dt, Jeu jeu) {
        if (estDetruite()) return;

        chrono = Math.min(chrono + dt, cadence);
        Cible cible = jeu.cibleDevant(this);
        double distance = Math.abs(cible.getPosition() - position);

        if (distance <= portee + 0.5) {  // 0.5 : marge sur les arrondis
            if (chrono >= cadence) {
                attaquer(cible, jeu);
                chrono = 0;
            }
        } else {
            //s'arrete tant que l'obsatcle est la
            position += camp.direction() * Math.min(vitesse * dt, jeu.distanceLibre(this));
        }
    }

    public void avancer(double dt){
        position += camp.direction() * vitesse * dt;
    }
    public void attaquer(Cible c, Jeu jeu){
        c.subirDegats(degats);
    }
    public abstract String getImage();
}
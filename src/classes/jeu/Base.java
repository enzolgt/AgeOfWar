package classes.jeu;

import java.util.List;
import java.util.Queue;

import SousClassesTourelle.Tourelle;
import classes.epoques.Epoque;
import classes.troupes.Troupe;

public class Base implements Cible {
    private Camp camp;
    private double position;
    private int pv, pvMax, or, xp, revenuParSeconde;
    private double chronoRevenu;
    private Epoque epoque;
    private int nbEmplacements;
    private List<Tourelle> tourelles;
    private Queue<Troupe> fileProduction;
    private double tempsRestantProd;

    public Base(Camp camp) {
        this.camp = camp;
        this.position = (camp == Camp.JOUEUR) ? 80 : Jeu.LARGEUR_MONDE - 80;
        this.pvMax = 500;
        this.pv = pvMax;
        this.or = 50;
        this.xp = 0;
        this.revenuParSeconde = 1;
        this.chronoRevenu = 0;
        // TODO il reste des paramètre a instancier ici
    }

    public boolean produire(int rang) {
        return false;
    }

    public boolean evoluer() {
        return false;
    }

    public boolean acheterTourelle(int rang) {
        return false;
    }

    public void vendreTourelle(int slot) {
    }

    public void recevoirRecompense(int gainXp, int gainOr) {
        xp += gainXp;
        or += gainOr;
    }

    public void update(double dt, Jeu jeu) {
        chronoRevenu += dt;
        if (chronoRevenu >= 1) {
            or += revenuParSeconde;
            chronoRevenu -= 1;
        }
    }

    public Camp getCamp() {
        return camp;
    }

    @Override
    public double getPosition() {
        return position;
    }

    @Override
    public void subirDegats(int degats) {
        if (degats > pv) {
            pv = 0;
        } else {
            pv -= degats;
        }
    }

    @Override
    public boolean estDetruite() {
        return pv == 0;
    }

    public int getpv() {
        return pv;
    }

    public int getpvMax() {
        return pvMax;
    }

    public int getor() {
        return or;
    }

    public int getxp() {
        return xp;
    }

}

package classes.jeu;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import classes.epoques.Epoque;
import classes.epoques.Prehistoire;
import SousClassesTourelle.Tourelle;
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
        this.revenuParSeconde = 50;
        this.chronoRevenu = 0;
        this.epoque = new Prehistoire();
        this.nbEmplacements = 1;
        this.tourelles = new ArrayList<>();
        this.fileProduction = new ArrayDeque<>();
        this.tempsRestantProd = 0.0;
    }

    public boolean produire(int rang) {
        Troupe t = epoque.creerTroupe(rang, camp);
        int coutt = t.getCout();
        if (t.getCout() > or) {
            return false;
        }
        or -= coutt;
        if (fileProduction.isEmpty()) {
            tempsRestantProd = t.getTempsProd();
        }
        fileProduction.add(t);
        return true;
    }

    public boolean evoluer() {
        Epoque prochaine = epoque.suivante();
        int seuil = epoque.getSeuilXp();
        if (xp < seuil || prochaine == null) {
            return false;
        }
        xp -= seuil;
        epoque = prochaine;
        return true;
    }

    public boolean acheterTourelle(int rang) {
        Tourelle t = epoque.creerTourelle(rang, camp, position);
        if (tourelles.size() >= nbEmplacements || or < t.getCout()) return false;
        or -= t.getCout();
        tourelles.add(t);
        return true;
    }

    public void vendreTourelle(int slot) {
        if (slot >= 0 && slot < tourelles.size()) {
            or += tourelles.remove(slot).prixRevente();
        }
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
        if (!fileProduction.isEmpty()) {
            if (dt < tempsRestantProd) {
                tempsRestantProd -= dt;
            } else {
                tempsRestantProd = 0;
                if (jeu.distanceLibre(fileProduction.peek()) > 0) {
                    jeu.ajouter(fileProduction.poll());
                    if (!fileProduction.isEmpty()) {
                        tempsRestantProd = fileProduction.peek().getTempsProd(); // relance
                    }
                }
            }
        }
        for (Tourelle t : tourelles) {
            t.update(dt, jeu);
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

    public Epoque getEpoque(){
        return epoque;
    }
    public String getImage() { return epoque.getImageBase(); }
    public List<Tourelle> getTourelles() { return tourelles; }

}

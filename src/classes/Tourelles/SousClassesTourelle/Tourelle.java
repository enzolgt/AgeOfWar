package SousClassesTourelle;

import java.util.List;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.Troupe;

public abstract class Tourelle {
    private Camp camp;
    private double position;
    private int cout, degats, portee;
    private double cadence, chrono; 
    public Tourelle(Camp camp, double position, int cout, int degats, int portee, double cadence, double chrono){
        this.camp = camp;
        this.position = position;
        this.cout = cout;
        this.degats = degats;
        this.portee = portee;
        this.cadence = cadence;
        this.chrono = chrono;
    }
    public void update(int dt, Jeu j){}
    public Cible cibler (List<Troupe> l){return null;}
    public void tirer(Cible c, Jeu j){}
    public int prixRevente(){return cout;}
    
}
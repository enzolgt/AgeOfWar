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
    private double tempsTir = 10; // grand = pas de tir en cours

    public Tourelle(Camp camp, double position, int cout, int degats, int portee, double cadence){
        this.camp = camp;
        this.position = position;
        this.cout = cout;
        this.degats = degats;
        this.portee = portee;
        this.cadence = cadence;
        this.chrono = 0;
    }
    public void update(double dt, Jeu jeu) {
        chrono = Math.min(chrono + dt, cadence);
        tempsTir += dt;

        Cible cible = cibler(jeu.getTroupes());
        if (cible != null && chrono >= cadence) {
            tirer(cible, jeu);
            chrono = 0;
            tempsTir = 0;   // lance l'animation
        }
    }
    public Cible cibler(List<Troupe> troupes) { // ennemi le plus proche à portée
        Cible meilleure = null;
        double min = portee;
        for (Troupe t : troupes) {
            double d = Math.abs(t.getPosition() - position);
            if (t.getCamp() != camp && !t.estDetruite() && d <= min) {
                meilleure = t;
                min = d;
            }
        }
        return meilleure;
    }
    public int getCout(){
        return cout;
    }
    public void tirer(Cible c, Jeu jeu) { c.subirDegats(degats); }
    public int prixRevente(){return cout;}
    public abstract String getNom();
    public abstract int getNbImages();
    public String getImage() {
        double duree = Math.min(0.4, cadence); // durée de l'animation
        int numero = 1;                        // au repos
        if (tempsTir < duree) {
            numero = (int) (tempsTir / duree * getNbImages()) + 1;
        }
        return String.format("%s%04d.png", getNom(), numero);
    }
    
}
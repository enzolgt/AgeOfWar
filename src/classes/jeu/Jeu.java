package classes.jeu;

import java.util.List;

import classes.troupes.Troupe;

public class Jeu {
    private Base Joueur;
    private Base Adverse;
    private List<Troupe> Troupes;
    private List<Projectile> Projectiles;

    public boolean verifierFin() {
        return false;
    }
    public void update(double dt){}
    public void ajouter(Troupe t){}
    public void ajouter(Projectile p){}
    public Base getBase(Camp c){
        return null;
    }
    public Cible cibleDevant(Troupe t){
        return null;
    }
    public double distanceLibre(Troupe t){
        return 0.0;
    }
}

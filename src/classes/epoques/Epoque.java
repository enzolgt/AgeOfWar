package classes.epoques;

import SousClassesTourelle.Tourelle;
import classes.jeu.Camp;
import classes.troupes.Troupe;

public abstract class Epoque {
    private final String nom;
    private final int seuilXp; // XP pour passer à la suivante

    protected Epoque(String nom, int seuilXp) {
        this.nom = nom;
        this.seuilXp = seuilXp;
    }

    public String getNom() { return nom; }
    public int getSeuilXp() { return seuilXp; }
    public abstract Tourelle creerTourelle(int rang, Camp camp, double position);
    public abstract Troupe creerTroupe(int rang, Camp camp);
    public abstract Epoque suivante(); // null si c'est la dernière
    public abstract String getImageBase();
}

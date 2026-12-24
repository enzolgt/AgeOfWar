package classes.jeu;

import SousClassesTourelle.Tourelle;
import classes.troupes.Troupe;

public abstract class Epoque {
    private String nom;
    private int seuilXp;
    public Troupe creerTroupe(int rang, Camp c){return null;}
    public Tourelle creerTourelle( int rang, Base b){return null;}
    public Epoque suivante(){return null;}
}

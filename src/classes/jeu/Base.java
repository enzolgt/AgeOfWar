package classes.jeu;

import java.util.List;
import java.util.Queue;

import SousClassesTourelle.Tourelle;
import classes.epoques.Epoque;
import classes.troupes.Troupe;

public class Base implements Cible {
    private Camp camp;
    private double position;
    private int pv, pvMax;
    private int or, xp;
    private int revenuParSeconde;
    private Epoque epoque;
    private int nbEmplacements;
    private List<Tourelle> Tourelles;
    private Queue<Troupe>fileProduction;
    private double tempsRestantProd;

    
    public boolean produire(int rang) {
        return false;
    }
    public boolean evoluer(){
        return false;
    }
    public boolean acheterTourelle(int rang){
        return false;
    }
    public void vendreTourelle(int slot){
    }
    public void recevoirRecompense(int xp, int or){

    }
    public void update(double dt, Jeu jeu){}
    @Override
    public double getPosition() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPosition'");
    }
    @Override
    public void subirDegats(int degats) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'subirDegats'");
    }
    @Override
    public boolean estDetruite() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'estDetruite'");
    }
}

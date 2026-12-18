package classes.troupes.unites;

import classes.jeu.Cible;
import classes.troupes.categories.Unite_legere_melee;

public class Epeiste extends Unite_legere_melee {

    public Epeiste(int position, int vitesse, int direction) {
        super(30, 20, 100, 1.5, 3, 10, 40, 25, position, vitesse, direction);
    }


    

    @Override
    public void attaquer(Cible cible) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attaquer'");
    }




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

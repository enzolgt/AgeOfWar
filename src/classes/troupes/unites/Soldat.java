package classes.troupes.unites;

import classes.jeu.Cible;
import classes.troupes.categories.Unite_legere_melee;

public class Soldat extends Unite_legere_melee {

    public Soldat(int position, int vitesse, int direction) {
        super(100, 40, 200, 1.0, 3, 10, 110, 60, position, vitesse, direction);
        //TODO Auto-generated constructor stub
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

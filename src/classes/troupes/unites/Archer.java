package classes.troupes.unites;

import classes.troupes.categories.Unite_distance;

public class Archer extends Unite_distance{

    public Archer(int position, int vitesse, int direction) {
        super(60, 25, 80, 2.0, 4, 100, 70, 40, position, vitesse, direction);
    }



    @Override
    public void attaquer() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attaquer'");
    }


    
}

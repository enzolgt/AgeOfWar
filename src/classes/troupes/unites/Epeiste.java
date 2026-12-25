package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_legere_melee;

public class Epeiste extends Unite_legere_melee {

    public Epeiste(Camp camp) {
        super(camp, 30, 100, 20, 1.5, 3, 25, 40);
    }
    @Override
    public String getImage() {
        return camp == Camp.JOUEUR ? "clubman.png" : "clubman_adverse.png";
    }
}

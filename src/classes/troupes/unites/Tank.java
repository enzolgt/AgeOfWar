package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_lourde;

public class Tank extends Unite_lourde{

    public Tank(Camp camp) {
        super(camp,  400, 400, 80, 2, 7, 150, 300);
    }
    @Override
    public String getImage() {
        return camp == Camp.JOUEUR ? "clubman.png" : "clubman_adverse.png";
    }
}

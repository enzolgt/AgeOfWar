package classes.jeu;

import java.util.ArrayList;
import java.util.List;
import classes.troupes.Troupes;

/**
 * Moteur du jeu : possède les deux bases et toutes les troupes en jeu,
 * et fait avancer le temps. Aucun test de type : tout passe par le
 * polymorphisme.
 * Convention : joueur à gauche (direction +1), adverse à droite (direction -1).
 */
public class Jeu {

    public static final double LARGEUR_TERRAIN = 1000;
    public static final double ECART_ALLIES = 10;

    private final Base joueur;
    private final Base adverse;
    private final AdverseIA ia;
    private final List<Troupes> troupes = new ArrayList<>();

    public Jeu(Base joueur, Base adverse, AdverseIA ia) {
        this.joueur = joueur;
        this.adverse = adverse;
        this.ia = ia;
    }

    /**
     * Une image du jeu : met à jour bases, IA et troupes, puis retire les troupes
     * détruites.
     */
    public void update(double dt) {
        // TODO
    }

    /**
     * Ennemi le plus proche devant la troupe (troupe ou base ennemie), jamais null.
     */
    public Cible cibleDevant(Troupes t) {
        // TODO
        return null;
    }

    /** Vrai si un allié est juste devant la troupe. */
    public boolean bloquee(Troupes t) {
        // TODO
        return false;
    }

    /** Appelé par la Base quand une troupe a fini d'être produite. */
    public void ajouterTroupe(Troupes t) {
        // TODO
    }

    public boolean estTermine() {
        // TODO
        return false;
    }

    public boolean joueurGagne() {
        // TODO
        return false;
    }

    public Base getJoueur() {
        return joueur;
    }

    public Base getAdverse() {
        return adverse;
    }

    /** Lecture seule pour la Vue et les tourelles. */
    public List<Troupes> getTroupes() {
        // TODO
        return null;
    }

    // ----- méthodes internes -----

    /** Base du camp opposé à celui de la troupe. */
    private Base baseEnnemie(Troupes t) {
        // TODO
        return null;
    }

    /** Retire les troupes détruites et verse la récompense à la base adverse. */
    private void retirerTroupesDetruites() {
        // TODO
    }
}

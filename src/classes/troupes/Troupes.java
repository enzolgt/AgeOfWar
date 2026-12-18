package classes.troupes;

public abstract class Troupes {
    private int cout;
    private int attaque;
    private int pv;
    private Double cadence;
    private int temps_production;
    private int portee;
    private int recompenseXp;
    private int recompenseOr;
    protected int position;
    public Troupes(int cout, int attaque, int pv,Double cadence, int temps_production, int portee, int recompenseOr, int recompenseXp, int position){
        this.cout = cout;
        this.attaque = attaque;
        this.pv = pv;
        this.cadence = cadence;
        this.temps_production = temps_production;
        this.portee = portee;
        this.recompenseOr = recompenseOr;
        this.recompenseXp = recompenseXp;
        this.position = position;
    }
    public abstract void avancer();
    public abstract boolean aPortee();
    public abstract void attaquer();
    public abstract void update();


}

package SousClassesTourelle;

public abstract class Tourelle {
    private final int cout;
    private final int degat;
    private final double cadence;
    private final int porte;

    public Tourelle(int cout, int degat, double cadence, int porte) {
        this.cout = cout;
        this.degat = degat;
        this.cadence = cadence;
        this.porte = porte;
    }

    public int getCout() {
        return cout;
    }

    public int getDegat() {
        return degat;
    }

    public double getCadence() {
        return cadence;
    }

    public int getPorte() {
        return porte;
    }
}
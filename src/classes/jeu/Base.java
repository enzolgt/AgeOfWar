package classes.jeu;

public class Base {
    private int exp;
    private int passageExp;
    private int piece;
    private Epoque epoque;
    private int pv;

    public Base(int exp, int passageExp, int piece, Epoque epoque, int pv) {
        this.exp = exp;
        this.passageExp = passageExp;
        this.piece = piece;
        this.epoque = epoque;
        this.pv = pv;
    }
}

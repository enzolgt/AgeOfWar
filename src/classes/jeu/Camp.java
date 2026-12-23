package classes.jeu;

public enum Camp {
    JOUEUR,
    ADVERSE;
    public int direction(){
        if (this == JOUEUR){
            return 1;
        }else{
            return -1;
        }
    }
    public Camp adverse(){
        if (this == JOUEUR){
            return ADVERSE;
        }else{
            return JOUEUR;
        }
    }
}

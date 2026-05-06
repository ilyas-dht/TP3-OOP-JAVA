package TP3;

public class Carre extends Rectangle{

    Carre(String couleur, double cote){
        super(couleur,cote,cote);
        cote = largeur = longeur;

    }
    Carre(){
        super("Noir",0,0);
    }
    @Override
    void afficher(){
        System.out.println("la couleur est :"+getcouleur());
        System.out.println("la cote est :"+getlargeur());
    }
}

package TP3;

public abstract class Forme2D {
    private String couleur;

    Forme2D(){
        this.couleur = "noir";
    }
    Forme2D(String clr){
        this.couleur = clr;
    }

    public String getcouleur(){
        return couleur;
    }

    public void setCouleur(String color) {
        System.out.println("la couleur est : "+couleur);
    }

    public abstract double surface();

    public abstract double perimetre();

    void afficher(){
        System.out.println("la couleur de cette forme 2D est : " +couleur);
    }



}

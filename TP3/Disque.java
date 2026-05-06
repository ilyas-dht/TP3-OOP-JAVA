package TP3;

public class Disque extends Forme2D{
    public double rayon;
    final double Pi = 3.14;
    Disque (String couleur, double rayon ){
        super(couleur);
        this.rayon = rayon;
    }
    Disque (){
        setCouleur("bleu");
        this.rayon = 0;
    }

    public double getRayon() {
        return rayon;
    }
    double getDiametre(){
        return getRayon()/2;
    }
    @Override
    public  double surface() {
        return Pi*getRayon()*getRayon();
    }

    @Override
    public double perimetre() {
        return Pi*getDiametre();
    }
    @Override
    void afficher() {
        System.out.println("la couleur de disque est :"+getcouleur());
        System.out.println("le diametre : "+getDiametre());
    }
}

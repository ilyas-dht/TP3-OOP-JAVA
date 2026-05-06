package TP3;

import javax.xml.transform.Source;
import java.sql.SQLOutput;

public class Rectangle extends Forme2D{
    double longeur, largeur;
    Rectangle(String couleur, double lon, double  lar){
        super(couleur);
        this.longeur = lon;
        this.largeur = lar;
    }

    Rectangle(){
        setCouleur("rouge");
        this.longeur = 0;
        this.largeur = 0;
    }
    public double getlongeur(){
        return longeur;
    }
    public double getlargeur(){
        return largeur;
    }
    public void setlongeur(){
        System.out.println("la longeur ="+longeur);
    }
    public void setlargeur(){
        System.out.println("la largeur ="+largeur);
    }
    @Override
    public double surface() {
        return longeur*largeur;
    }
    @Override
    public double perimetre() {
        return 2*(longeur+largeur);
    }


    @Override
    void afficher() {
        System.out.println("la couleur du rectangle est :"+getcouleur());
        System.out.println(getlongeur());
        System.out.println(getlargeur());
    }


}

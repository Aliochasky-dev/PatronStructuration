package example3;

// ADAPTEE : La classe existante avec ses propres méthodes
public class Rectangle {
    // Attributs privés (encapsulation)
    private int largeur;
    private int hauteur;

    // Setters
    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }

    // Getters
    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    // Méthode d'affichage propre au Rectangle
    public void afficher() {
        System.out.println("Rectangle de " + largeur + "x" + hauteur);
    }
}
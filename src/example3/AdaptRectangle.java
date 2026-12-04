package example3;

// ADAPTER : Fait le pont entre ICarre et Rectangle
public class AdaptRectangle implements ICarre {

    // COMPOSITION : L'adaptateur contient un Rectangle
    private Rectangle rectangle;

    // Constructeur : on instancie le rectangle
    public AdaptRectangle() {
        this.rectangle = new Rectangle();
    }

    @Override
    public void setCote(int cote) {
        // TRADUCTION : Un seul côté demandé = on modifie largeur ET hauteur
        rectangle.setLargeur(cote);
        rectangle.setHauteur(cote);
    }

    @Override
    public int getCote() {
        // On renvoie la largeur (puisque c'est un carré, largeur = hauteur)
        return rectangle.getLargeur();
    }

    @Override
    public void dessiner() {
        System.out.print("Je suis un carré. ");
        // DÉLÉGATION : On utilise la méthode d'affichage du rectangle
        rectangle.afficher();
    }
}

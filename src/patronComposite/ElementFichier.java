package patronComposite;
public abstract class ElementFichier {
    protected String nom;
    protected String type;

    public ElementFichier(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public abstract void decrire();

    // Méthodes pour gérer les enfants
    public void ajouter(ElementFichier e) {
        throw new UnsupportedOperationException("Action non supportée par une feuille");
    }
    public void supprimer(ElementFichier e) {
        throw new UnsupportedOperationException("Action non supportée par une feuille");
    }
    public ElementFichier obtenir(int i) {
        throw new UnsupportedOperationException("Action non supportée par une feuille");
    }
}
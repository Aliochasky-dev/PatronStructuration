package patronComposite;

import java.util.ArrayList;
import java.util.List;

public class Dossier extends ElementFichier {
    // Il contient d'autres éléments (fichiers ou dossiers)
    private List<ElementFichier> enfants = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "Dossier");
    }

    @Override
    public void ajouter(ElementFichier e) { enfants.add(e); }
    @Override
    public void supprimer(ElementFichier e) { enfants.remove(e); }
    @Override
    public ElementFichier obtenir(int i) { return enfants.get(i); }

    @Override
    public void decrire() {
        System.out.println("+ Dossier : " + nom);
        // LA RÉCURSION : on demande à chaque enfant de se décrire
        for (ElementFichier enfant : enfants) {
            enfant.decrire();
        }
    }
}
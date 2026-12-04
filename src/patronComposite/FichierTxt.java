package patronComposite;
// Feuille 1
public class FichierTxt extends ElementFichier {
    public FichierTxt(String nom) {
        super(nom, "Texte");
    }
    @Override
    public void decrire() {
        System.out.println("- Fichier [" + type + "] : " + nom);
    }
}


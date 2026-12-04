package patronComposite;
// Feuille 2
public class FichierPdf extends ElementFichier {
    public FichierPdf(String nom) {
        super(nom, "PDF");
    }

    @Override
    public void decrire() {
        System.out.println("- Fichier [" + type + "] : " + nom);
    }
}
package patronComposite;
public class Programme {
    public static void main(String[] args) {
        // Création des fichiers (Feuilles)
        ElementFichier f1 = new FichierTxt("notes.txt");
        ElementFichier f2 = new FichierPdf("cv.pdf");

        // Création d'un dossier (Composite)
        Dossier mesDocs = new Dossier("Mes Documents");
        mesDocs.ajouter(f1);
        mesDocs.ajouter(f2);

        // Création d'un dossier racine
        Dossier racine = new Dossier("Racine");
        racine.ajouter(mesDocs);
        racine.ajouter(new FichierTxt("readme.txt"));

        racine.decrire();
    }
}
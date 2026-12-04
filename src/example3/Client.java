package example3;

// CLIENT : cette classe Utilise uniquement ICarre
public class Client {
    public static void main(String[] args) {
        System.out.println("--- Test du pattern Adapter (Carré / Rectangle) ---\n");

        // Le client manipule un ICarre
        ICarre monCarre = new AdaptRectangle();

        // Le client définit la taille (il ne sait pas qu'il modifie un rectangle)
        monCarre.setCote(5);

        // Le client dessine le carré
        monCarre.dessiner(); // Affiche : Je suis un carré. Rectangle de 5x5

        // Le client lit la taille
        System.out.println("Côté du carré : " + monCarre.getCote());

    }
}
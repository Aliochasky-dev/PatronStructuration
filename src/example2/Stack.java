package example2;

// TARGET : ce que le CLIENT attend. Le contrat est minimal.
public interface Stack {
    void   push(Object o);   // empiler
    Object pop();            // dépiler (retourne le sommet retiré)
    Object top();            // lire le sommet SANS le retirer
}
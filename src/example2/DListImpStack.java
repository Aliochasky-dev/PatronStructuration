package example2;

// ============================================================
// ADAPTATEUR : il EST un DList (extends) ET un Stack (implements).
// Dans chaque méthode de Stack, il "traduit" en appel à DList.
// ============================================================
public class DListImpStack extends DList implements Stack {

    // ----- Traductions 1-pour-1 -----
    @Override
    public void push(Object o) {
        insertFront(o);        // push  →  insertFront   (hérité)
    }

    @Override
    public Object pop() {
        return removeFront();  // pop   →  removeFront   (hérité)
    }

    @Override
    public Object top() {
        return getFront();     // top   →  getFront      (hérité)
    }
}
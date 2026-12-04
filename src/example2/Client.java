package example2;
//mes notes
// ============================================================
// CLIENT : ne connaît QUE l'interface Stack.
// Il ignore totalement l'existence de DList.
// ============================================================
public class Client {

    // Méthode qui illustre "le client ne voit que Stack"
    public static void utiliserPile(Stack s) {
        s.push("A");
        s.push("B");
        s.push("C");
        System.out.println("top() = " + s.top());   // C
        System.out.println("pop() = " + s.pop());   // C
        System.out.println("pop() = " + s.pop());   // B
        System.out.println("top() = " + s.top());   // A
        System.out.println("pop() = " + s.pop());   // A
        System.out.println("pop() = " + s.pop());   // null (pile vide)
    }

    public static void main(String[] args) {
        System.out.println("=== Test de l'adaptateur DList → Stack ===\n");

        // ★ Le client manipule un Stack ; l'objet réel est un DListImpStack.
        Stack pile = new DListImpStack();

        utiliserPile(pile);
    }
}
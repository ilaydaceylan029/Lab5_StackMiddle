package ceng201.lab5;

public class Main {
    public static void main(String[] args) {
        MyStack st = new MyStack();

        System.out.println("--- PUSH ---");
        st.push(14);
        st.push(76);
        st.printList();

        st.push(42);
        st.printList();

        st.push(97);
        st.printList();

        System.out.println("\n--- POP ---");
        System.out.println("popped: " + st.pop());
        st.printList();

        System.out.println("\n--- DELETE MIDDLE (O(1)) ---");
        System.out.println("deleted middle: " + st.deleteMiddle());
        st.printList();
    }
}

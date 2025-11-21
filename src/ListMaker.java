import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        boolean done = false;

        while (!done) {
            displayList();
            String choice = SafeInput.getRegExString(in,
                    "Enter a command [A/D/I/P/Q]: ",
                    "[AaDdIiPpQq]").toUpperCase();

            switch (choice) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit?"))
                        done = true;
                    break;
            }
        }

        System.out.println("Goodbye!");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add");
        list.add(item);
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        printList();

        int index = SafeInput.getRangedInt(in,
                "Enter item number to delete: ",
                1, list.size());
        list.remove(index - 1);
    }

    private static void insertItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert");
        int index = SafeInput.getRangedInt(in,
                "Insert at position (1 to " + (list.size() + 1) + "): ",
                1, list.size() + 1);
        list.add(index - 1, item);
    }

    private static void printList() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        System.out.println("\n==== CURRENT LIST ====");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%3d. %s\n", i + 1, list.get(i));
        }
        System.out.println("=======================\n");
    }

    private static void displayList() {
        printList();
        System.out.println("Menu: [A]dd  [D]elete  [I]nsert  [P]rint  [Q]uit");
    }
}

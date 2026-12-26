package Task_3;

public class Main {
    public static void main(String[] args) {

        // Declare 5 cancellation record objects
        CancellationRecord record1 = new CancellationRecord(123, "Joshua", 1000L);
        CancellationRecord record2 = new CancellationRecord(456, "Muhammed", 2000L);
        CancellationRecord record3 = new CancellationRecord(789, "Ali", 3000L);
        CancellationRecord record4 = new CancellationRecord(159, "Mert", 4000L);
        CancellationRecord record5 = new CancellationRecord(357, "Martin", 5000L);

        // Declare a stack that keeps cancellation record objects
        CancellationStack cStack = new CancellationStack();

        // Push all 5 objects into the stack
        System.out.println("Pushing all objects: ");
        cStack.push(record1);
        System.out.println(record1 + " is pushed into the stack.\n");
        cStack.push(record2);
        System.out.println(record2 + " is pushed into the stack.\n");
        cStack.push(record3);
        System.out.println(record3 + " is pushed into the stack.\n");
        cStack.push(record4);
        System.out.println(record4 + " is pushed into the stack.\n");
        cStack.push(record5);
        System.out.println(record5 + " is pushed into the stack.\n");

        // Remove 2 objects from the stack
        System.out.println("Removing two cancellation record objects: ");
        System.out.println(cStack.pop() + " is popped from the stack.\n");
        System.out.println(cStack.pop() + " is popped from the stack.\n");

        // The recent record among the remaining objects
        System.out.println(cStack.peek() + " is in the top of the stack.\n");

        // Print the remaining objects in the stack
        System.out.println("\nRemaining Cancellation Record Stack: ");
        cStack.printStack();
    }
}

public class Main {

    public static String reverseString(String str) {
        Stack charStack = new Stack();
        for (int i = 0; i < str.length(); i++) {
            charStack.pushSilent(str.charAt(i));
        }

        StringBuilder reversed = new StringBuilder();
        while (!charStack.isEmpty()) {
            reversed.append((char) charStack.popSilent());
        }
        return reversed.toString();
    }

    public static boolean isPalindrome(String str) {
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        return cleaned.equals(reverseString(cleaned));
    }

    public static Stack reverseStack(Stack original) {
        Stack reversedStack = new Stack();
        while (!original.isEmpty()) {
            reversedStack.pushSilent(original.popSilent());
        }
        return reversedStack;
    }

    public static void main(String[] args) {
        System.out.println("=== PART 1: REQUIRED SAMPLE TEST CASES ===");
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.print("Display: ");
        stack.display();

        System.out.println("Peek: " + stack.peek());

        stack.pop();

        System.out.print("Display: ");
        stack.display();

        System.out.println("Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());

        stack.pop();
        stack.pop();

        System.out.println("Is Empty: " + stack.isEmpty());
        stack.pop();

        System.out.println("\n=== PART 2: EDGE CASES ===");
        System.out.println("Peek on empty stack: " + stack.peek());
        System.out.println("Size on empty stack: " + stack.size());
        stack.display();

        System.out.println("\n=== PART 3: ADDITIONAL CHALLENGE QUESTIONS ===");
        String inputStr = "DataStructures";
        System.out.println("1. Original String: " + inputStr);
        System.out.println("   Reversed String: " + reverseString(inputStr));

        String pal1 = "madam";
        String pal2 = "hello";
        System.out.println("2. Is '" + pal1 + "' a palindrome? " + isPalindrome(pal1));
        System.out.println("   Is '" + pal2 + "' a palindrome? " + isPalindrome(pal2));

        Stack numStack = new Stack();
        for (int i = 10; i <= 50; i += 10) {
            numStack.pushSilent(i);
        }
        System.out.print("4. Current Stack: ");
        numStack.display();
        System.out.println("   Middle Element: " + numStack.findMiddle());

        numStack = reverseStack(numStack);
        System.out.print("3. Reversed Stack (using another Stack): ");
        numStack.display();
    }
}
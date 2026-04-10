public class HelloApp {
    public static void main(String[] args) {
        // 1. Check if arguments exist
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } 
        else {
            StringBuilder nameBuilder = new StringBuilder();
        } else {
            // 2. String.join handles the loop, the building, and the delimiters
            String joinedNames = String.join(", ", args);

            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }
            String finalNames = nameBuilder.substring(0, nameBuilder.length() - 2);

            System.out.println("Hello, " + finalNames + "!");
            // 3. Print the result
            System.out.println("Hello, " + joinedNames + "!");
        }
    }
}
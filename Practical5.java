
public class Practical5
{
    public static void main(String[] args)
    {
        // String Class Operations
        String str1 = "Hello";
        String str2 = "Java Programming";

        System.out.println("String Operations:");

        // 1. Length
        System.out.println("Length: " + str1.length());

        // 2. Concatenation
        System.out.println("Concatenation: " + str1.concat(" World"));

        // 3. Character at position
        System.out.println("Character at index 1: " + str1.charAt(1));

        // 4. Uppercase
        System.out.println("Uppercase: " + str1.toUpperCase());

        // 5. Lowercase
        System.out.println("Lowercase: " + str2.toLowerCase());

        // 6. Substring
        System.out.println("Substring: " + str2.substring(0, 4));

        // 7. Equals
        System.out.println("Equals: " + str1.equals(str2));

        // Boxing
        int num = 100;
        Integer obj = Integer.valueOf(num);

        System.out.println("\nBoxing:");
        System.out.println("Primitive value: " + num);
        System.out.println("Wrapper object: " + obj);

        // Unboxing
        Integer obj2 = Integer.valueOf(200);
        int num2 = obj2.intValue();

        System.out.println("\nUnboxing:");
        System.out.println("Wrapper object: " + obj2);
        System.out.println("Primitive value: " + num2);
    }
}

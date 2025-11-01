public class StringBufferDemo {
    public static void main(String[] args) {
        // Creating a StringBuffer object
        StringBuffer stringBuffer = new StringBuffer("Hello");

        // Appending text to the StringBuffer
        stringBuffer.append(" World");

        // Inserting text at a specific position
        stringBuffer.insert(5, ", Java");

        // Deleting characters from the StringBuffer
        stringBuffer.delete(5, 11);

        // Replacing characters in the StringBuffer
        stringBuffer.replace(6, 11, "Universe");

        // Converting StringBuffer to String
        String result = stringBuffer.toString();

        // Printing the final result
        System.out.println(result);
    }
}
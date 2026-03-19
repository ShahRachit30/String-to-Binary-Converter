public class StringToBinary {

    public static void convertStringToBinary(String s) {
        StringBuilder binaryResult = new StringBuilder();

        for (char c : s.toCharArray()) {
            // Get the ASCII/Unicode value of the character
            int asciiValue = c;

            // Convert the integer to its binary string representation
            // Integer.toBinaryString() is a convenient way to do this
            String binaryChar = Integer.toBinaryString(asciiValue);

            // Pad with leading zeros if necessary to ensure a fixed-length representation (e.g., 8 bits for ASCII)
            // This is optional and depends on the desired output format
            while (binaryChar.length() < 8) { // For 8-bit representation
                binaryChar = "0" + binaryChar;
            }

            binaryResult.append(binaryChar).append(" "); // Append with a space for readability
        }
        System.out.println(binaryResult.toString().trim());
    }

    public static void main(String[] args) {
        String name = "Java";
        System.out.print("Binary representation of '" + name + "': ");
        convertStringToBinary(name);
    }
}
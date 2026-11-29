//PROGRAM 1. Write a program to convert a given Decimal number to Binary, Octal and Hexadecimal using recursive functions.

public class numberconverter {

    /**
     * Converts a decimal number to binary using recursion.
     * The method builds the binary string in reverse order of calculation.
     * @param decimal The decimal number to convert.
     * @return The binary representation as a String.
     */
    public static String decimalToBinary(int decimal) {
        if (decimal <= 0) {
            return "";
        } else {
            // Recurse first to build the string correctly in reverse order
            return decimalToBinary(decimal / 2) + (decimal % 2);
        }
    }

    /**
     * Converts a decimal number to octal using recursion.
     * The method builds the octal string in reverse order of calculation.
     * @param decimal The decimal number to convert.
     * @return The octal representation as a String.
     */
    public static String decimalToOctal(int decimal) {
        if (decimal <= 0) {
            return "";
        } else {
            // Recurse first to build the string correctly in reverse order
            return decimalToOctal(decimal / 8) + (decimal % 8);
        }
    }

    /**
     * Converts a decimal number to hexadecimal using recursion.
     * Uses a helper function to get the correct hex character for values 10-15.
     * @param decimal The decimal number to convert.
     * @return The hexadecimal representation as a String.
     */
    public static String decimalToHexadecimal(int decimal) {
        if (decimal <= 0) {
            return "";
        } else {
            int remainder = decimal % 16;
            // Recurse first to build the string correctly in reverse order
            return decimalToHexadecimal(decimal / 16) + getHexChar(remainder);
        }
    }

    /**
     * Helper function to return the correct hexadecimal character for a remainder.
     */
    private static char getHexChar(int remainder) {
        if (remainder >= 0 && remainder <= 9) {
            return (char) ('0' + remainder);
        } else {
            return (char) ('A' + (remainder - 10));
        }
    }

    // Example Usage (Main method)
    public static void main(String[] args) {
        int number = 255;

        System.out.println("Decimal: " + number);
        System.out.println("Binary: " + decimalToBinary(number));
        System.out.println("Octal: " + decimalToOctal(number));
        System.out.println("Hexadecimal: " + decimalToHexadecimal(number));

        int smallNumber = 10;
        System.out.println("\nDecimal: " + smallNumber);
        System.out.println("Binary: " + decimalToBinary(smallNumber));
        System.out.println("Octal: " + decimalToOctal(smallNumber));
        System.out.println("Hexadecimal: " + decimalToHexadecimal(smallNumber));
    }
}

package lesson3;

public class PrimitiveTypeConversionHome {
    public static void main(String[] args) {
        // int tipində dəyişən və byte tipinə çevrilməsi
        int myInt = 55;
        byte myByteFromInt = (byte) myInt;
        System.out.println("int to byte: " + myByteFromInt);

        // short tipində dəyişən və byte tipinə çevrilməsi
        short myShort = 636;
        byte myByteFromShort = (byte) myShort;
        System.out.println("short to byte: " + myByteFromShort);

        // long tipində dəyişən və short tipinə çevrilməsi
        long myLong1 = 458L;
        short myShortFromLong = (short) myLong1;
        System.out.println("long to short: " + myShortFromLong);

        // long tipində böyük dəyər və int tipinə çevrilməsi
        long myLong2 = 92523635483L;
        int myIntFromLong = (int) myLong2;
        System.out.println("long to int: " + myIntFromLong);

        // double tipində dəyişən və int tipinə çevrilməsi
        double myDouble = 65787.3;
        int myIntFromDouble = (int) myDouble;
        System.out.println("double to int: " + myIntFromDouble);

        // char tipində dəyişən və int tipinə çevrilməsi
        char myChar = 'q';
        int myIntFromChar = (int) myChar;
        System.out.println("char to int: " + myIntFromChar);

        // int tipində dəyişən və char tipinə çevrilməsi
        int myInt2 = 266;
        char myCharFromInt = (char) myInt2;
        System.out.println("int to char: " + myCharFromInt);
    }
}

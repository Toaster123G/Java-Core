package org.example;

public class Main{
    public static void main(String[] arg){
//        +--- JAVA CORE ---+


//        #7 Literals
//        literals - it's fixed value with many variations of writing (in code)
        short x = 3;
        short y = 0b011;
//        infinity count effect, when we use float literal in value which have double type
//        we are TRY to transfer decimal value to binary system
        double z = 10.030f;

        System.out.println(x + "\n" + y + "\n" + z + "\n");

//        #8 Type Conversion & Casting
        byte b = 127;
        int a = 25;

        a=b;

        System.out.println(a + "\n");
//        casting here:
        b=(byte)a;

        System.out.println(b + "\n");

//        #9 Arithmetic operators +,-,=,*,/,%



////        #10 Relational operators
        int val1 = 67007;
        int val2 = 595900;

        boolean result = val1 == val2;

        System.out.println(result + "\n");
    }
}
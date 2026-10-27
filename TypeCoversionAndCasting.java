class TypeConversionAndCasting
{
    public static void main(String args[]){
        // Type conversion (Implicitly conversion happening)
        byte a = 127;
        int b =a;
        System.out.println(b);
        // Type casting
        //example 1
        double price = 66.99;
        int result = (int)price;
        System.out.println(result);
        //example 2
        int m = 127;
        byte n =(byte)m;// event though 127 is within the range we need to type cast it
        System.out.println(n);
        //example 3
        float f = 2.6f;
        int x = (int)f;
        System.out.println(x);// 2 (we will loose the digit after .)
    }
}
//wrapper classes in java

void main() {

    int number = 23;                //primitive type of variable
    int m = 64;
    IO.println("Addition is : " + (number + m));

    Integer numberOne = 45;         //wrapper classes in java
    Integer numberTwo = 12;
    IO.println("Addition is : " + (numberOne + numberTwo));

    //autoboxing - converting primitive type of data into object of Integer i.e. wrapper class
    int n = 231;
    Integer obj = n;                //autoboxing in java
    IO.println("object : " + obj);

    //Integer obj = Integer.valueOf(n);        //autoboxing --> internally java complies it in this way

    //coverting object of Integer to primitive type
    Integer x = 233;
    int b = x;          //unboxing
    IO.println("b value is  : " + b);

    //int b = x.intValue();                    //unboxing --> internally java complies it in this way

    //float y = null;  //primitive type cannot hold null values - will give compilation error
    Float y1 = null;   //because of use of wrapper classes - objects can hold null values

    //Conversion of String data into primitive type int
    String s = "100";
    int s1 = Integer.parseInt(s);
    IO.println(s1);

    Integer s2 = 31;
    IO.println("add s1 and s2 : " + (s1 + s2));     //s2 is unboxed internally for addition

    //Conversion of String into Integer i.e. wrapper class
    String s3 = "123";
    Integer s4 = Integer.valueOf(s3);               //valueOf will convert string to wrapper class Integer
    IO.println("Integer value of s4 is :  " + s4);

    //Conversion of int value to String
    int c = 75;
    String s5 = String.valueOf(c);
    IO.println("String s5 is :  " + (s5 + 10));     //this will not add only concatenate

    //task
    Integer n1 = 100;
    Integer n2 = 100;

    int i = 100;

    IO.println(n1 == n2);
    IO.println(n1.equals(n2));
    IO.println(n1 == i);            //true bcz n1 is unboxed before comparing with int i
}
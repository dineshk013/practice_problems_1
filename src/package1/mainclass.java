package package1;

import static package1.method1.*;

public class mainclass {
    public static class demo extends method1{
        public static void main(String[] args){
            int addition = add(2,4);
            System.out.println(addition);

            //int subtraction = sub(2,4);
            //System.out.println(subtraction);

            int multiplication = mul(2,4);
            System.out.println(multiplication);
        }
    }
}

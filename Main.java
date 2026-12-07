class Calculator {
    public int add(int num1, int num2) {    
        return num1 + num2;
    }  
    public int sub(int num1, int num2) {    
        return num1 - num2;
    }
    public int multi(int num1, int num2) {  
        return num1 * num2;
    }
    public int divide(int num1, int num2) { 
        return num1 / num2;
    }
}

public class Main {
    public static void main(String [] args) {
        Calculator calc = new Calculator();
        int addresult = calc.add(10,5);
        int subresult = calc.sub(15,10);
        int multiresult = calc.multi(15,2);
        int divideresult = calc.divide(60,2);

        System.out.println(addresult);
        System.out.println(subresult);
        System.out.println(multiresult);
        System.out.println(divideresult);
    }
}
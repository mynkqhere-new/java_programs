class Calculator {  
    public void add(int num1, int num2) {   
        System.out.println(num1+num2);
    }
    public void sub(int num1, int num2) {   
        System.out.println(num1-num2);
    }
}

class AdvanceCalculator extends Calculator {    
    public void multi(int num1, int num2) { 
        System.out.println(num1*num2);
    }
    public void divide(int num1, int num2) {    
        System.out.println(num1/num2);
    }
}

public class Main2 {    
    public static void main(String [] args) {
        AdvanceCalculator adc = new AdvanceCalculator();
        adc.add(5,5);
        adc.sub(10,5);
        adc.multi(2,5);
        adc.divide(20,5);
    }
}
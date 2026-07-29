class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    float add(float a, float b) {
        return a + b;
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("Integer Addition: " + c.add(10, 20));
        System.out.println("Double Addition: " + c.add(10.5, 20.5));
        System.out.println("Three Integer Addition: " + c.add(10, 20, 30));
        System.out.println("Float Addition: " + c.add(10.5f, 20.5f));
    }
}
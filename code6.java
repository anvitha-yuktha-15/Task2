class code6 {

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

    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println(c.add(5, 6));
        System.out.println(c.add(5.5, 6.5));
        System.out.println(c.add(2, 3, 4));
        System.out.println(c.add(2.5f, 3.5f));
    }
}
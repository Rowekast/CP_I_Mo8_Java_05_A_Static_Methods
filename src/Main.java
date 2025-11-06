public class Main {
    static void main(String[] args)
    {
        int age = 12;
        System.out.println("Your age doubled is: " + doubleInt(age));
        sayHello();
        sayHello(3);


        sayMsg("Get Bent", 25);
        for(double c = 32.0; c <= 150; c += 0.5)
        System.out.printf("%5.2f Celsius is %5.2f Fahrenheit\n", c, ctoF(c));
    }
    public static void sayHello() {
        System.out.println("Hello");
    }
    public static void sayHello(int repeats) {
        for (int h = 1; h <= repeats; h++)
            System.out.println("Hello");
    }
    public static void sayMsg(String msg, int repeats) {
        for (int h = 1; h <= repeats; h++)
            System.out.println(msg);
    }
    public static int doubleInt(int x) {
        return x * 2;
    }
    public static double ctoF(double c) {
        return (c * 9/5) + 32;
    }
}

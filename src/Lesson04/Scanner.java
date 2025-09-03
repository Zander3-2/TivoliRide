package Lesson04;

public class Scanner {
    public static void main(String[] args) { test();}
    public static void test()
    {
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.print("Enter your height");
        int height = input.nextInt();

    }
}


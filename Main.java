import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Ievadi skaitli a: ");
        int user_a = scan.nextInt();

        System.out.println("Ievadi skaitli b: ");
        int user_b = scan.nextInt();

        System.out.println("Kādu matemātisko darbību veikt?: +, -, *, /, % ");
        String math_op  = scan.next();

        switch (math_op) {
            case "+":
                sum(user_a, user_b);
                break;
            case "-":
                sub(user_a, user_b);
                break;
            case "*":
                mult(user_a, user_b);
                break;
            case "/":
                div(user_a, user_b);
                break;

        }

    }

    public static void sum(int a, int b) {
        System.out.println(a + b);
    }
    public static void sub(int a, int b) {
        System.out.println(a - b);
    }
    public static void mult(int a, int b) {
        System.out.println(a * b);
    }
    public static void div(int a, int b) {
        if (b== 0){
            System.out.println("Error: Dalīt ar nulli nav iespējams.");
        } else {
            System.out.println((double)a / b);
        }
    }
    public static void percent(int a, int  b){
        System.out.println("Rezultāts ("+ b + "% no " + a + "):");
        System.out.println((double) a * b / 100.0);
    }


}



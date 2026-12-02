//1

//import java.util.Locale;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        double s = a * b - Math.PI * b * b / 2;
//        System.out.print("Площадь: ");
//        System.out.printf(Locale.US, "%.2f", s);
//    }
//}

//2

//import java.util.Locale;
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        double x = scanner.nextDouble();
//        double y = 0;
//        if (x < 4) {
//            y = Math.abs(x - 2);
//        }
//        else {
//            y = x * x / 8;
//        }
//        System.out.print("y(");
//        System.out.printf(Locale.US, "%.3f", x);
//        System.out.print(") = ");
//        System.out.printf(Locale.US, "%.3f", y);
//    }
//}

//3

//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int x = scanner.nextInt();
//        int y = scanner.nextInt();
//        if (x > 0 && y > 0) {
//            System.out.println("Точка (" + x + "; " + y + "): снаружи");
//        }
//        else {
//            if ((x == 0 && y >= 0 && y <= 10) || (y == 0 && x >= 0 && x <= 10)) {
//                System.out.println("Точка (" + x + "; " + y + "): на границе");
//            }
//            else {
//                if (Math.sqrt(x * x + y * y) < 10) {
//                    System.out.println("Точка (" + x + "; " + y + "): внутри");
//                }
//                if (Math.sqrt(x * x + y * y) == 10) {
//                    System.out.println("Точка (" + x + "; " + y + "): на границе");
//                }
//                if (Math.sqrt(x * x + y * y) > 10) {
//                    System.out.println("Точка (" + x + "; " + y + "): снаружи");
//                }
//            }
//        }
//    }
//}

//4

//public static int taxiFare (int km, int hour){
//    if (hour >= 23 || hour < 6) {
//        return 300 + (km - 3) * 60;
//    } else {
//        return 300 + (km - 3) * 40;
//    }
//}

//5

//public static double sum(int n) {
//    double sum = 0;
//    for (int i = 1; i <= n; i++) {
//        sum += 1.0 / (2 * i - 1);
//    }
//    return sum;
//}

//6

//public static void table(double a, double b, double h) {
//    for (double i = 0; i <= (b - a) / h; i++) {
//        double x = a + i * h;
//        double y = Math.cos(x) + x / 2;
//        System.out.printf("%8.2f", x);
//        System.out.printf("%12.4f%n", y);
//    }
//}

//7

//public static int countEven(int n) {
//    int n1 = n;
//    int len = 0;
//    while (n1 > 0) {
//        n1 = n1 / 10;
//        len++;
//    }
//    int count = 0;
//    for (int i = 0; i < len; i++) {
//        if (n % 2 == 0) {
//            count += 1;
//        }
//        n = n / 10;
//    }
//    return count;
//}

//8

//public static void draw(int n) {
//    for (int i = 1; i <= n; i++) {
//        for (int j = 0; j < i - 1; j++) {
//            System.out.print(" ");
//        }
//        for (int k = 0; k < 2 * (n - i) + 1; k++) {
//            System.out.print("*");
//        }
//        System.out.println("");
//    }
//}
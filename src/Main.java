import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите число для переменой a: ");
        int a = in.nextInt();
        System.out.print("Введите число для переменой b: ");
        int b = in.nextInt();

        System.out.println("~Результаты умножения~");
        System.out.println("Первый метод: " + met1(a,b));
        System.out.println("Второй метод: " + met2(a,b));
        System.out.println("Третий метод: " + met3(a,b));
        System.out.println("Четвёртый метод: " + met4(a,b));
        System.out.println("Пятый метод: " + met5(a,b));
    }
    //Первый метод - сложение в цикле
    public static int met1(int a, int b) {
        if (a == 0 || b == 0) return 0;

        boolean negative = (a < 0) ^ (b < 0);
        int absA = Math.abs(a);
        int absB = Math.abs(b);

        int result = 0; //Уменьшение итераций
        int counter = Math.min(absA, absB);
        int value = Math.max(absA, absB);

        for (int i = 0; i < counter; i++) {
            result += value;
        }

        return negative ? -result : result;
    }
    //Второй метод - рекурсивный
    public static int met2(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (b > 0) {
            return a + met2(a, b - 1);
        } else {
            return -met2(a, -b);
        }
    }
    //Третий метод - битовые операции
    public static int met3(int a, int b) {
        if (a == 0 || b == 0) return 0;

        boolean negative = (a < 0) ^ (b < 0);
        int x = Math.abs(a);
        int y = Math.abs(b);
        int result = 0;

        while (y > 0) {
            if ((y & 1) == 1) {
                result += x;
            }
            x <<= 1;
            y >>= 1;
        }

        return negative ? -result : result;
    }
    //Четвёртый метод - через деление
    public static int met4(int a, int b) {
        if (b == 0) return 0;
        if (b == 1) return a;
        if (b == -1) return -a;
        return (int)Math.round(a / (1.0 / b));
    }
    //Пятый метод - логарифмический
    public static int met5(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1;
        return sign * (int)Math.round(Math.exp(Math.log(Math.abs(a)) + Math.log(Math.abs(b))));
    }
}


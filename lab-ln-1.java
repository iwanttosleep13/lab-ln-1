import java.util.Scanner;
public class ln {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("введите x");
        double x = scanner.nextDouble();
        double result = 0;
        System.out.println("введите ряд n");
        int n = scanner.nextInt();
     if ( x <= -1 || x > 1)
     {
         System.out.println("ошибка");
         return;
     }
     for ( int i = 0; i <n;i++)
     {
         double vverx = Math.pow(-1,i) * Math.pow(x ,i+1);
         double niz=i+1;
         result += vverx/niz;
     }
        System.out.println("результат: " + result);
    }
}

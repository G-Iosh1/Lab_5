import java.util.Scanner;

public class Main {
    public static void main(String[] args){
    Scanner in = new Scanner(System.in);

    System.out.println("Введите первую цифру = ");
    int a = in.nextInt();
    System.out.println("Введите вторую цифру = ");
    int b = in.nextInt();
    System.out.println("Введите третью цифру = ");
    int c = in.nextInt();

    if (a > b){
        int save = a;
        a = b;
        b = save;
    }
    if (b > c){
        int save = b;
        b = c;
        c = save;
    }
    if (c > a){
        int save = c;
        c = a;
        a = save;
    }

    int r = 100 * a + 10 * b + c;
    System.out.println("Наибольшее число = " + r);

    }
}


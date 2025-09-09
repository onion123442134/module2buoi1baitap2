import java.util.Scanner;

public class untitled {
    public static void main(String[] args) {
        double vnd = 26000;
        double usd;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số tiền USD: ");
        usd = sc.nextDouble();
        double convert = usd * vnd;
        System.out.println("Giá trị VND: " + convert);
    }
}

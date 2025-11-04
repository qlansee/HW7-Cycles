import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int a = 1;

    boolean isCanEven = false;

    while (a <= 100) {
        if (a % 2 == 0) {
            System.out.println("Уволен айтишник с id " + a + "!");
        }
        a++;
    }

}
}

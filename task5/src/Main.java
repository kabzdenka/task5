import java.util.Scanner;

public class Main {
    public static void
    main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите высоту h >= 1: ");
        int h = scanner.nextInt();
        if (h < 1) {
            System.out.println("Ошибка: высота должна быть >= 1");
            return;
        }

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            int sc;
            if (i % 2 == 0) {
                sc = (h+1)/2-i/2;
            }
            else {
                sc = (h+1)/2-(i+1)/2;
            }

            for (int j = 0; j < sc; j++) {
                System.out.print("\\");
                if (j < sc-1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
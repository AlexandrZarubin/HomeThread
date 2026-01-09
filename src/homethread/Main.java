package homethread;

import java.util.Scanner;

public class Main {
    public static void main()throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Меню ===");
            System.out.println("1 - Задание 1");
            System.out.println("2 - Задание 2");
            System.out.println("3 - Задание 3");
            System.out.println("4 - Задание 4");
            System.out.println("0 - Выход");
            System.out.print("Ваш выбор: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> Task1_ArrayThreads.run();
                case 2 -> Task2_FileThreads.run();
                case 3 -> Task3_CopyDirectory.run();
                case 4 -> Task4_FilterText.run();
                case 0 -> {
                    System.out.println("Пока!");
                    return;
                }
                default -> System.out.println("Неверный выбор.");
            }
        }
    }
}

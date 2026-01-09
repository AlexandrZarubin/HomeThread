package homethread;

import java.util.Arrays;
import java.util.Random;
/*
При старте приложения запускаются три потока. Пер-
вый поток заполняет массив случайными числами. Два
других потока ожидают заполнения. Когда массив запол-
нен оба потока запускаются. Первый поток находит сумму
элементов массива, второй поток среднеарифметическое
значение в массиве. Полученный массив, сумма и средне-
арифметическое возвращаются в метод main, где должны
быть отображены.
 */
public class Task1_ArrayThreads {
    public static void run() throws InterruptedException
    {
        int[] numbers = new int[20];

        Thread filler = new Thread(() -> {
            Random rnd = new Random();
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = rnd.nextInt(100); // от 0 до 99
            }
        });

        Thread sumThread = new Thread(() -> {
            try {
                filler.join(); // ждём, пока массив заполнится
                int sum = 0;
                for (int number : numbers) sum += number;
                System.out.println("Сумма: " + sum);
            } catch (InterruptedException exeption) {
                exeption.printStackTrace();
            }
        });

        Thread avgThread = new Thread(() -> {
            try {
                filler.join(); // ждём, пока массив заполнится
                int sum = 0;
                for (int number : numbers) sum += number;
                double avg = (double) sum / numbers.length;
                System.out.println("Среднее: " + avg);
            } catch (InterruptedException eexeption) {
                eexeption.printStackTrace();
            }
        });

        filler.start();
        sumThread.start();
        avgThread.start();

        filler.join();
        sumThread.join();
        avgThread.join();

        System.out.println("Массив: " + Arrays.toString(numbers));
    }
}

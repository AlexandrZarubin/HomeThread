package homethread;

import java.io.*;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/*
Пользователь с клавиатуры вводит путь к файлу. После
чего запускаются три потока. Первый поток заполняет
файл случайными числами. Два других потока ожидают
заполнения. Когда файл заполнен оба потока стартуют.
Первый поток находит все простые числа, второй поток
факториал каждого числа в файле. Результаты поиска
каждый поток должен записать в новый файл. В методе
main необходимо отобразить статистику выполненных
операций.
 */
public class Task2_FileThreads {
    public static void run() throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        Path filePath = Path.of(scanner.nextLine());

        int howManyNumbersToWrite = 30;



        
        Thread writer = new Thread(() -> {
            try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(filePath))) {
                Random rnd = new Random();
                for (int i = 0; i < 30; i++) {
                    out.println(1 + rnd.nextInt(20)); // числа от 1 до 20
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        Thread primes = new Thread(() -> {
            try {
                writer.join();
                List<String> lines = Files.readAllLines(filePath);
                List<String> primeLine = new ArrayList<>();
                for (String line : lines) {
                    int n = Integer.parseInt(line.trim());
                    if (isPrime(n)) primeLine.add(String.valueOf(n));
                }
                Files.write(Path.of("primes.txt"), primeLine);
                System.out.println("Простые числа записаны в primes.txt");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread factorials = new Thread(() -> {
            try {
                writer.join();
                List<String> lines = Files.readAllLines(filePath);
                List<String> facts = new ArrayList<>();
                for (String line : lines) {
                    int n = Integer.parseInt(line.trim());
                    facts.add(n + "! = " + factorial(n));
                }
                Files.write(Path.of("factorials.txt"), facts);
                System.out.println("Факториалы записаны в factorials.txt");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }



    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    static BigInteger factorial(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++)
            res = res.multiply(BigInteger.valueOf(i));
        return res;
    }

}

import java.io.*;
import java.util.Scanner;
import java.util.Random;

public class GuessingGameApp {
    private static final String FILE_NAME = "scores.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- Sayı Tahmin Oyunu ---");

        while (running) {
            System.out.println("\nMenü:");
            System.out.println("1. Yeni Oyun Başlat");
            System.out.println("2. Skor Tablosunu Gör");
            System.out.println("3. Çıkış");
            System.out.print("Seçiminiz: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    playGame(scanner);
                    break;
                case "2":
                    showScores();
                    break;
                case "3":
                    running = false;
                    System.out.println("Çıkış yapılıyor...");
                    break;
                default:
                    System.out.println("Geçersiz seçim! Lütfen 1-3 arası bir sayı giriniz.");
            }
        }
        scanner.close();
    }

    private static void playGame(Scanner scanner) {
        Random random = new Random();
        int targetNumber = random.nextInt(100) + 1;
        int attempts = 0;
        boolean guessed = false;

        System.out.println("\n1 ile 100 arasında bir sayı tuttum. Hadi tahmin et!");

        while (!guessed) {
            System.out.print("Tahmininiz: ");
            try {
                int guess = Integer.parseInt(scanner.nextLine());
                attempts++;

                if (guess < 1 || guess > 100) {
                    System.out.println("Lütfen 1 ile 100 arasında bir sayı giriniz.");
                    continue;
                }

                if (guess == targetNumber) {
                    System.out.println("Tebrikler! Sayıyı " + attempts + " denemede buldunuz.");
                    guessed = true;
                    saveScore(attempts);
                } else if (guess < targetNumber) {
                    System.out.println("Daha büyük bir sayı giriniz.");
                } else {
                    System.out.println("Daha küçük bir sayı giriniz.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lütfen geçerli bir tam sayı giriniz!");
            }
        }
    }

    private static void saveScore(int attempts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write("Deneme: " + attempts);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Skor kaydedilirken hata oluştu: " + e.getMessage());
        }
    }

    private static void showScores() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Henüz oynanmış bir oyun yok.");
            return;
        }

        System.out.println("\n--- Skor Tablosu ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Skorlar okunurken hata oluştu: " + e.getMessage());
        }
    }
}

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class BullsAndCows {

    private static final int DIGIT_LENGTH = 4;
    private static final int MAX_ATTEMPTS = 10;

    /**
     * Основной способ запуска игры.
     * Обязанности: инициализация игры, генерация секрета, обработка игрового цикла.
     * Получение предположений пользователей, их проверка и определение выигрыша/проигрыша.
     */
    public static void main(String[] args) {
        String secret = generateSecret();
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        boolean won = false;

        System.out.println("Welcome to Bulls and Cows! Guess the 4-digit number (unique digits, no leading zero).");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

        while (attempts < MAX_ATTEMPTS) {
            attempts++;
            String guess = getGuess(scanner, attempts);
            int[] result = checkGuess(secret, guess);
            int bulls = result[0];
            int cows = result[1];

            System.out.println("Bulls: " + bulls + ", Cows: " + cows);

            if (bulls == DIGIT_LENGTH) {
                won = true;
                break;
            }
        }

        if (won) {
            System.out.println("Congratulations! You guessed the secret: " + secret);
        } else {
            System.out.println("Game over! The secret was: " + secret);
        }

        scanner.close();
    }

    /**
     * Генерирует случайное 4-значное секретное число с уникальными цифрами и без ведущего нуля.
     * Отвечает за: Создание действительного секретного числа в виде строки.
     */
    private static String generateSecret() {
        Random random = new Random();
        Set<Character> digits = new HashSet<>();
        StringBuilder secret = new StringBuilder();

        // Первая цифра: 1-9
        char firstDigit = (char) ('1' + random.nextInt(9));
        secret.append(firstDigit);
        digits.add(firstDigit);

        // Оставшиеся цифры: 0-9, уникальные
        while (secret.length() < DIGIT_LENGTH) {
            char digit = (char) ('0' + random.nextInt(10));
            if (!digits.contains(digit)) {
                secret.append(digit);
                digits.add(digit);
            }
        }

        return secret.toString();
    }

    /**
     * Обязанности: Получение и проверка пользовательского ввода для обеспечения того, чтобы это было 4-значное число с уникальными цифрами и без ведущего нуля.
     */
    private static String getGuess(Scanner scanner, int attempt) {
        while (true) {
            System.out.print("Attempt " + attempt + ": Enter your guess: ");
            String guess = scanner.nextLine().trim();

            if (isValidGuess(guess)) {
                return guess;
            } else {
                System.out.println("Invalid guess! Must be a 4-digit number with unique digits and no leading zero.");
            }
        }
    }

    /**
     * Проверяет, является ли предполагаемое число четырехзначным, содержащим уникальные цифры и не имеющим ведущего нуля.
     * Обязанности: Проверка формата и уникальности предположения.
     */
    private static boolean isValidGuess(String guess) {
        if (guess.length() != DIGIT_LENGTH || guess.charAt(0) == '0') {
            return false;
        }
        Set<Character> seen = new HashSet<>();
        for (char c : guess.toCharArray()) {
            if (!Character.isDigit(c) || seen.contains(c)) {
                return false;
            }
            seen.add(c);
        }
        return true;
    }

    /**
     * Сравнивает предположение с секретом и вычисляет быков и коров.
     * Обязанности: Подсчет правильных позиций (быки) и правильных цифр в неправильных позициях (коровы).
     * @return int[], где индекс 0 соответствует быкам, индекс 1 — коровам.
     */
    private static int[] checkGuess(String secret, String guess) {
        int bulls = 0;
        int cows = 0;

        for (int i = 0; i < DIGIT_LENGTH; i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                bulls++;
            }
        }

        Set<Character> secretDigits = new HashSet<>();
        for (char c : secret.toCharArray()) {
            secretDigits.add(c);
        }

        for (char c : guess.toCharArray()) {
            if (secretDigits.contains(c)) {
                cows++;
            }
        }

        cows -= bulls; // Вычитаем быков из коров, поскольку они были учтены при проверке набора.

        return new int[]{bulls, cows};
    }
}
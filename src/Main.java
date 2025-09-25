import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        // Первый вопрос
        System.out.println("Что означает слово 'кошка'? [cat, dog]");
        String answer1 = scanner.nextLine();
        if (answer1.equalsIgnoreCase("cat")) {
            System.out.println("Всё верно! ");
            score += 10;
        } else {
            System.out.println("Нужно подумать ещё ");
        }

        // Второй вопрос
        System.out.println("Что означает слово 'собака'? [cat, dog]");
        String answer2 = scanner.nextLine();
        if (answer2.equalsIgnoreCase("dog")) {
            System.out.println("Всё верно! ");
            score += 10;
        } else {
            System.out.println("Нужно подумать ещё ");
        }

        scanner.close();

        // Вывод общего счета
        System.out.println("Счёт: " + score);
    }
}
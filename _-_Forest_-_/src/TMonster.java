import java.util.Random;
import java.util.Scanner;

public class TMonster extends Monster {

    private String image = "\uD83D\uDC7B";

    TMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public void setImage(String image) {
        this.image = image;
    }


    @Override
    public boolean taskMonster(int difficultGame) {
        System.out.println("Решите задачу на вычитание:");

        int x, y, trueAnswer;
        Random r = new Random();

        switch (difficultGame) {
            case 1:

                x = r.nextInt(50) + 10; // от 10 до 59
                y = r.nextInt(x - 5) + 5; // y всегда меньше x, от 5 до (x-1)
                trueAnswer = x - y;
                System.out.println("Реши пример: " + x + " - " + y + " = ?");
                break;

            case 2:
            case 3:

                x = r.nextInt(100 * difficultGame) + 50;
                y = r.nextInt(x - 30) + 20; // y от 20 до (x-1)
                trueAnswer = x - y;
                System.out.println("Реши пример: " + x + " - " + y + " = ?");
                break;

            case 4:
            case 5:

                x = r.nextInt(100);
                y = r.nextInt(100) + 100; // y всегда больше x
                trueAnswer = x - y;
                System.out.println("Реши пример: " + x + " - " + y + " = ?");
                System.out.println("Подсказка: ответ может быть отрицательным!");
                break;

            default:

                x = r.nextInt(50) + 10;
                y = r.nextInt(x - 5) + 5;
                trueAnswer = x - y;
                System.out.println("Реши пример: " + x + " - " + y + " = ?");
        }

        Scanner sc = new Scanner(System.in);
        int ans = sc.nextInt();

        if (trueAnswer == ans) {
            System.out.println("Верно! Ты победил монстра-привидение");
            return true;
        }
        System.out.println("Неправильно! Правильный ответ: " + trueAnswer);
        return false;
    }


    public boolean specialSubtractionTask() {
        System.out.println("Специальная задача от монстра-привидения!");
        Random r = new Random();
        int x = r.nextInt(1000) + 100; // от 100 до 1099
        int y = r.nextInt(900) + 50;   // от 50 до 949
        int z = r.nextInt(100);        // от 0 до 99
        int trueAnswer = x - y - z;

        System.out.println("Реши пример: " + x + " - " + y + " - " + z + " = ?");

        Scanner sc = new Scanner(System.in);
        int ans = sc.nextInt();

        if (trueAnswer == ans) {
            System.out.println("Отлично! Ты справился со сложным вычитанием!");
            return true;
        }
        System.out.println("Неверно! Правильный ответ: " + trueAnswer);
        return false;
    }
}
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Какая блядь температура на улице тупица гребаный ?");
        int temperature = console.nextInt();

        System.out.println("На улице: " + temperature + " ℃");
        if (temperature <= 40 && temperature >= -40)
        {
            if (temperature > 20)
                System.out.println("Надень рубашку");
            else if (temperature >= 10)
                System.out.println("Надень свитер");
            else if (temperature >= 0)
                System.out.println("Надень плащ");
            else if (temperature <= -30)
                System.out.println("Надень тулуп");
            else if (temperature <= -20)
                System.out.println("Надень пуховик");
            else if (temperature <= -10)
                System.out.println("Надень куртку");
            else if (temperature < 0)
                System.out.println("Надень что нибудь");
        } else {
            System.out.println("Сдохни или умри");
        }
        {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Какой у тебя возраст ?");
            int age = scanner.nextInt();
            if (age < 18) {
                if (age >= 6)
                    System.out.println("Нужно ходить в школу");
                else if (6 > age)
                    System.out.println("Походи еще в садик");
            } else {
                System.out.println("Пора в институт123");
            }
        }

    }

}
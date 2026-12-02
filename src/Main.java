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
        {
            Scanner scanner = new Scanner(System.in);
            int numberA = scanner.nextInt();
            int numberB = scanner.nextInt();
            int max = numberA > numberB ? numberA : numberB;
            System.out.println(max);

        }

        {
            public static String string1 = "Амиго";
            public static String string2 = string1;
            public static String string3 = new String(string1);

            public static void main(String[] args) {
            String same = "ссылки на строки одинаковые";
            String different = "ссылки на строки разные";
            System.out.println(string1 == string2 ? same : different);
            System.out.println(string2 == string3 ? same : different);
            System.out.println(string1 == string3 ? same : different);
        }

        }

        {
            Scanner scanner = new Scanner(System.in);
            int summa = 0;
            while (scanner.hasNextInt()){
                int number = scanner.nextInt();
                summa = summa + number;
            }
            String word = scanner.next();
            if (word.equalsIgnoreCase("ENTER"))
                System.out.println(summa);

        }

        {
            int line = 0;
            while (line < 5){
                int stroka = 0;
                while (stroka < 10){
                    System.out.print("Q");
                    stroka++;
                }
                System.out.println();
                line++;
            }

        }

        {
            int line = 1;
            while (line <= 10) {
                int width = 1;
                while (width <= 20) {
                    if (line == 1 || line == 10) {
                        System.out.print("Б");
                    } else if (width == 1 || width == 20) {
                        System.out.print("Б");
                    } else {
                        System.out.print(" ");
                    }
                    width++;
                }
                System.out.println();
                line++;

            }

        }

        {
            public static void main(String[] args) {
            int a = 0;
            int summ = 0;
            while ( a <= 100 )
            {
                if ( ( a % 3) != 0 ) {
                    summ += a;
                }   else    {
                    a++;
                    continue;
                }
                a++;
            }
            System.out.println(summ);
            }
        }

        {
            Scanner console = new Scanner(System.in);

            int max = Integer.MIN_VALUE;
            while (console.hasNextInt()) {
                int x = console.nextInt();
                if (x % 2 == 0 && x > max) {
                    max = x;
                }
            }
            System.out.println(max);
        }

            // 02.11.2026 Самая сложная задача на текущий момент из которых доводилось делать
            // В ТРЕБОВАНИЯХ К ИСПОЛНЕНИЮ :
            // Программа должна выводить на экран второе минимальное из введенных целых чисел.
            // Если введено несколько вторых минимальных чисел, необходимо вывести любое.
        {
            Scanner scanner = new Scanner(System.in);
            int min1 = Integer.MAX_VALUE;
            int min2 = Integer.MAX_VALUE;
            while (scanner.hasNextInt())    {
                int x = scanner.nextInt();
                if ( x < min1 && x <= min2 )    {
                    min2 = min1;
                    min1 = x;
                } else if ( x < min2 && x > min1 ) {
                    min2 = x;
                }
            }
            System.out.println(min2);

        }

    }
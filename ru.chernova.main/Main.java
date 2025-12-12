package ru.chernova.main;
import java.util.Scanner;

import ru.chernova.people.Name;
import ru.chernova.people.Person;
import ru.chernova.geometry.Point3D;
import ru.chernova.geometry.Point;
import ru.chernova.animals.Bird;
import ru.chernova.animals.Cat;
import ru.chernova.animals.ToyCat;
import ru.chernova.animals.Cuckoo;
import ru.chernova.animals.Parrot;
import ru.chernova.animals.Sparrow;
import ru.chernova.animals.Meowable;
import ru.chernova.animals.MeowUtils;
import ru.chernova.secret.Secret;
import ru.chernova.geometry.Point2;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===== ЗАДАЧА 1 =====
        System.out.println("= = = Задача 1 = = =");
        System.out.print("Введите личное имя (обязательно): ");
        String first = readNonEmpty(sc, "");

        System.out.print("Введите фамилию (можно оставить пустым): ");
        String last = readOptional(sc);

        System.out.print("Введите отчество (можно оставить пустым): ");
        String middle = readOptional(sc);

        Name name = new Name(first, last, middle);

        System.out.println("Результат:");
        System.out.println(name);

        // ===== ЗАДАЧА 2 =====
        System.out.println("\n= = = Задача 2 = = =");
        System.out.println("Создание отца:");
        Name fatherName = inputName(sc);
        int fatherHeight = inputHeight(sc);
        Person father = new Person(fatherName, fatherHeight);

        System.out.println("\nСоздание ребёнка:");
        Name childName = inputName(sc);
        int childHeight = inputHeight(sc);
        Person child = new Person(childName, childHeight, father);

        System.out.println("\nОтец:");
        System.out.println(father);

        System.out.println("\nРебёнок:");
        System.out.println(child);

        System.out.println("\nВведите новый рост ребёнка:");
        int newHeight = inputHeight(sc);
        child.setHeight(newHeight);
        System.out.println("После изменения роста:");
        System.out.println(child);

        // ===== ЗАДАЧА 3 (Secret) =====
        System.out.println("\n=== СЕКРЕТЫ: демонстрация ===");

        System.out.println("Введите имя первого хранителя:");
        String name1 = sc.nextLine();

        System.out.println("Введите текст секрета:");
        String secret = sc.nextLine();

        Secret s1 = new Secret(name1, secret);
        System.out.println("Создан первый секрет: " + s1);

        System.out.println("Хотите передать секрет? (да/нет)");
        String answer = sc.nextLine();

        Secret current = s1;
        while (answer.equalsIgnoreCase("да")) {
            System.out.println("Введите имя нового хранителя:");
            String newName = sc.nextLine();

            try {
                current = new Secret(current, newName);
                System.out.println("Новый хранитель: " + current);
            } catch (IllegalStateException e) {
                System.out.println("Ошибка: " + e.getMessage());
                break;
            }

            System.out.println("Хотите передать дальше? (да/нет)");
            answer = sc.nextLine();
        }

        // Демонстрация методов
        System.out.println("\n=== Информация о последнем хранителе ===");
        System.out.println("Порядковый номер: " + current.getKeeperOrder());
        System.out.println("Сколько человек узнали после: " + current.getFollowersCount());

        // Попробуем запросить имена
        try {
            if (current.getKeeperOrder() > 1) {
                System.out.println("Имя предыдущего (-1): " + current.getNthKeeperName(-1));
            }
            if (current.getFollowersCount() > 0) {
                System.out.println("Имя следующего (1): " + current.getNthKeeperName(1));
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Ошибка при запросе имени: " + e.getMessage());
        }

        // Разница в длине текста с первым хранителем
        try {
            int diff = current.getTextLengthDifference(-(current.getKeeperOrder() - 1));
            System.out.println("Разница в длине текста с первым хранителем: " + diff);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Не удалось сравнить текст с первым хранителем.");
        }

        // ===================== ЗАДАЧА 4 =====================
        System.out.println("\n=== Задача 4: Трёхмерные точки Point3D ===");

        Point3D[] points = new Point3D[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("\nВведите координаты точки #" + (i + 1));
            double x = readDouble(sc, "X = ");
            double y = readDouble(sc, "Y = ");
            double z = readDouble(sc, "Z = ");
            points[i] = new Point3D(x, y, z);
        }

        System.out.println("\nРезультат:");
        for (Point3D p : points) {
            System.out.println(p);
        }

        // ===================== ЗАДАЧА 5 =====================
        System.out.println("\n=== Задача 5: Птицы ===");

        Bird sparrow = new Sparrow();
        Bird cuckoo = new Cuckoo();

        System.out.println("Воробей поёт:");
        sparrow.sing();

        System.out.println("Кукушка поёт:");
        cuckoo.sing();

        System.out.print("Введите текст для попугая: ");
        String parrotText = sc.nextLine();
        Bird parrot = new Parrot(parrotText);

        System.out.println("Попугай поёт:");
        parrot.sing();


        // ===================== ЗАДАЧА 6 =====================
        System.out.println("\n=== Задача 6: Мяукание ===");

        System.out.print("Сколько котов вы хотите создать? ");
        int n = Integer.parseInt(sc.nextLine().trim());

        Meowable[] arr = new Meowable[n + 1]; // +1 для игрушечного кота

        for (int i = 0; i < n; i++) {
            System.out.print("Введите имя кота #" + (i + 1) + ": ");
            String name2 = sc.nextLine().trim();
            arr[i] = new Cat(name2);
        }

        // Добавим один игрушечный котик
        arr[n] = new ToyCat("T-" + (int)(Math.random() * 1000));

        // Вызываем мяуканье у всех
        MeowUtils.makeAllMeow(arr);


        // ===================== ЗАДАЧА 7 =====================
        System.out.println("\n=== Задача 7: Сравнение точек ===");
        System.out.println("\nВведите координаты первой точки (x y):");
        Point p1 = new Point(sc.nextInt(), sc.nextInt());

        System.out.println("Введите координаты второй точки (x y):");
        Point p2 = new Point(sc.nextInt(), sc.nextInt());

        System.out.println("Введите координаты третьей точки (x y):");
        Point p3 = new Point(sc.nextInt(), sc.nextInt());


        System.out.println("\nВы создали точки:");
        System.out.println("Точка 1 = " + p1);
        System.out.println("Точка 2 = " + p2);
        System.out.println("Точка 3 = " + p3);


        System.out.println("\nСравнение:");
        System.out.println("Точка 1 == Точка 2 ? → " + p1.equals(p2));
        System.out.println("Точка 1 == Точка 3 ? → " + p1.equals(p3));
        System.out.println("Точка 2 == Точка 3 ? → " + p2.equals(p3));



        // ===================== ЗАДАЧА 8 =====================
        System.out.println("=== Возведение числа X в степень Y ===");
        String xStr;
        while (true) {
            System.out.print("Введите число X: ");
            xStr = sc.nextLine().trim();
            if (!xStr.isEmpty()) break;
            System.out.println("Поле не может быть пустым. Повторите ввод.");
        }


        String yStr;
        while (true) {
            System.out.print("Введите число Y: ");
            yStr = sc.nextLine().trim();
            if (!yStr.isEmpty()) break;
            System.out.println("Поле не может быть пустым. Повторите ввод.");
        }


        double result = Utils.powStrings(xStr, yStr);

        System.out.println(xStr + " в степени " + yStr + " = " + result);


        // ===================== ЗАДАЧА 9 =====================

        System.out.println("Задача 9: Клонирование точки");
        System.out.print("Введите координату X: ");
        int x = readInt(sc);

        System.out.print("Введите координату Y: ");
        int y = readInt(sc);

        // Создаём оригинал
        Point2 f1 = new Point2(x, y);
        System.out.println("Оригинал: " + p1);

        // Клонирование
        Point2 f2 = (Point2) f1.clone();
        System.out.println("Клон: " + p2);

        // Проверка равенства
        System.out.println("f1 == f2? " + (f1 == f2));
        System.out.println("f1.equals(f2)? " + p1.equals(p2));

        sc.close();
    }

    // ===== Методы =====

    private static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            if (!prompt.isEmpty()) System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Поле не может быть пустым.");
        }
    }

    private static String readOptional(Scanner sc) {
        String s = sc.nextLine().trim();
        return s.isEmpty() ? null : s;
    }

    private static Name inputName(Scanner sc) {
        System.out.println("Введите имя человека:");
        String first = readNonEmpty(sc, "Имя обязательно: ");

        System.out.println("Введите фамилию (можно оставить пустой):");
        String last = readOptional(sc);

        System.out.println("Введите отчество (можно оставить пустое):");
        String middle = readOptional(sc);

        return new Name(first, last, middle);
    }

    private static int inputHeight(Scanner sc) {
        while (true) {
            System.out.print("Введите рост (1–500): ");
            try {
                int h = Integer.parseInt(sc.nextLine().trim());
                if (h > 0 && h <= 500) return h;
            } catch (Exception ignored) {}
            System.out.println("Рост должен быть >0 и ≤500.");
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException ignored) {
                System.out.println("Введите корректное число.");
            }
        }
    }

    private static double readDouble(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Введите число.");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }
}

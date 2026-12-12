import classes.Box;
import classes.CollectionProcessor;
import classes.Point3D;
import classes.Storage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private String sessionTitle;

    public Main() {
        this.sessionTitle = "Лабораторная работа: Обобщённые типы и функциональные методы";
    }

    public Main(String sessionTitle) {
        this.sessionTitle = sessionTitle;
    }

    public String getSessionTitle() {
        return sessionTitle;
    }

    public void setSessionTitle(String sessionTitle) {
        this.sessionTitle = sessionTitle;
    }

    @Override
    public String toString() {
        return "Main{" +
                "sessionTitle='" + sessionTitle + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Main app = new Main();
        CollectionProcessor processor = new CollectionProcessor();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== " + app.getSessionTitle() + " ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Выберите задачу (0-7): ");
            System.out.println();

            switch (choice) {
                case 1 -> runBoxTask(scanner);
                case 2 -> runStorageTasks(scanner);
                case 3 -> runOriginPointTask(scanner);
                case 4 -> runFunctionTask(scanner, processor);
                case 5 -> runFilterTask(scanner, processor);
                case 6 -> runReduceTask(scanner, processor);
                case 7 -> runCollectTask(scanner, processor);
                case 0 -> {
                    running = false;
                    System.out.println("Работа программы завершена.");
                }
                default -> System.out.println("Неверный выбор. Введите число от 0 до 7.");
            }
            System.out.println();
        }

        System.out.println("Информация о сессии: " + app);
        System.out.println("Состояние обработчика: " + processor);
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("Меню выбора задачи:");
        System.out.println("  1 — Обобщённая коробка (classes.Box<T>)");
        System.out.println("  2 — Неизменяемое хранилище без null (classes.Storage<T>)");
        System.out.println("  3 — Начало отсчёта (3D-точка в classes.Box<? super classes.Point3D>)");
        System.out.println("  4 — Функция (map)");
        System.out.println("  5 — Фильтр (filter)");
        System.out.println("  6 — Сокращение (reduce)");
        System.out.println("  7 — Коллекционирование (collect)");
        System.out.println("  0 — Выход");
    }

    private static void runCollectTask(Scanner scanner, CollectionProcessor processor) {
        System.out.println("--- Коллекционирование (collect) ---");

        // 1. Разбить числа на два подсписка: положительные и отрицательные
        List<Integer> numbers = readIntListWithDefault(scanner,
                "1) Введите целые числа через пробел [Enter для \"1 -3 7\"]: ",
                Arrays.asList(1, -3, 7));
        List<List<Integer>> partitionedNumbers = processor.collect(
                numbers,
                () -> {
                    List<List<Integer>> groups = new ArrayList<>();
                    groups.add(new ArrayList<>()); // индекс 0 — положительные (> 0)
                    groups.add(new ArrayList<>()); // индекс 1 — отрицательные (< 0)
                    return groups;
                },
                (groups, n) -> {
                    if (n > 0) {
                        groups.get(0).add(n);
                    } else if (n < 0) {
                        groups.get(1).add(n);
                    }
                }
        );
        System.out.println("Исходный список: " + numbers);
        System.out.println("Положительные: " + partitionedNumbers.get(0)
                + ", отрицательные: " + partitionedNumbers.get(1));

        // 2. Разбить строки на подсписки одинаковой длины
        List<String> stringsForGrouping = readStringListWithDefault(scanner,
                "2) Введите строки через пробел [Enter для \"qwerty asdfg zx qw\"]: ",
                Arrays.asList("qwerty", "asdfg", "zx", "qw"));
        List<List<String>> groupedByLength = processor.collect(
                stringsForGrouping,
                ArrayList::new,
                (groups, str) -> {
                    for (List<String> group : groups) {
                        if (!group.isEmpty() && group.get(0).length() == str.length()) {
                            group.add(str);
                            return;
                        }
                    }
                    List<String> newGroup = new ArrayList<>();
                    newGroup.add(str);
                    groups.add(newGroup);
                }
        );
        System.out.println("Исходный список: " + stringsForGrouping
                + " -> группы по длине: " + groupedByLength);

        // 3. Вернуть набор без дубликатов (Set)
        List<String> stringsForSet = readStringListWithDefault(scanner,
                "3) Введите строки через пробел [Enter для \"qwerty asdfg qwerty qw\"]: ",
                Arrays.asList("qwerty", "asdfg", "qwerty", "qw"));
        Set<String> uniqueStrings = processor.collect(
                stringsForSet,
                HashSet::new,
                Set::add
        );
        System.out.println("Исходный список: " + stringsForSet
                + " -> набор без дубликатов: " + uniqueStrings);
    }

    private static void runFunctionTask(Scanner scanner, CollectionProcessor processor) {
        System.out.println("--- Функция (map) ---");

        List<String> strings = readStringListWithDefault(scanner,
                "1) Введите строки через пробел [Enter для \"qwerty asdfg zx\"]: ",
                Arrays.asList("qwerty", "asdfg", "zx"));
        List<Integer> lengths = processor.map(strings, String::length);
        System.out.println("Строки: " + strings + " -> длины: " + lengths);

        List<Integer> numbers = readIntListWithDefault(scanner,
                "2) Введите целые числа через пробел [Enter для \"1 -3 7\"]: ",
                Arrays.asList(1, -3, 7));
        List<Integer> absNumbers = processor.map(numbers, n -> n < 0 ? -n : n);
        System.out.println("Числа: " + numbers + " -> без отрицательных: " + absNumbers);

        List<int[]> arrays = readIntArraysWithDefault(scanner,
                "3) Введите массивы через ';' (элементы через пробел) [Enter для \"1 5 2; -10 -3 -20; 4 0 9\"]: ",
                Arrays.asList(new int[]{1, 5, 2}, new int[]{-10, -3, -20}, new int[]{4, 0, 9}));
        List<Integer> maxValues = processor.map(arrays, arr -> {
            int max = arr[0];
            for (int v : arr) {
                if (v > max) {
                    max = v;
                }
            }
            return max;
        });
        System.out.println("Массивы: " + formatArrays(arrays) + " -> максимумы: " + maxValues);
    }

    private static void runFilterTask(Scanner scanner, CollectionProcessor processor) {
        System.out.println("--- Фильтр (filter) ---");

        List<String> strings = readStringListWithDefault(scanner,
                "1) Введите строки через пробел [Enter для \"qwerty asdfg zx\"]: ",
                Arrays.asList("qwerty", "asdfg", "zx"));
        List<String> longStrings = processor.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки: " + strings + " -> длиной >= 3: " + longStrings);

        List<Integer> numbers = readIntListWithDefault(scanner,
                "2) Введите целые числа через пробел [Enter для \"1 -3 7\"]: ",
                Arrays.asList(1, -3, 7));
        List<Integer> nonPositive = processor.filter(numbers, n -> n <= 0);
        System.out.println("Числа: " + numbers + " -> без положительных (> 0): " + nonPositive);

        List<int[]> arrays = readIntArraysWithDefault(scanner,
                "3) Введите массивы через ';' [Enter для \"1 5 -2; -10 -3 0; -4 -1 -8\"]: ",
                Arrays.asList(new int[]{1, 5, -2}, new int[]{-10, -3, 0}, new int[]{-4, -1, -8}));
        List<int[]> noPositiveArrays = processor.filter(arrays, arr -> {
            for (int v : arr) {
                if (v > 0) {
                    return false;
                }
            }
            return true;
        });
        System.out.println("Массивы: " + formatArrays(arrays)
                + " -> без положительных элементов: " + formatArrays(noPositiveArrays));
    }

    private static void runReduceTask(Scanner scanner, CollectionProcessor processor) {
        System.out.println("--- Сокращение (reduce, безопасно для пустого списка) ---");

        List<String> strings = readStringListWithDefault(scanner,
                "1) Введите строки через пробел (или 'empty') [Enter для \"qwerty asdfg zx\"]: ",
                Arrays.asList("qwerty", "asdfg", "zx"));
        String concatenated = processor.reduce(strings, (a, b) -> a + b, "");
        System.out.println("Объединённая строка: \"" + concatenated + "\"");

        List<Integer> numbers = readIntListWithDefault(scanner,
                "2) Введите целые числа через пробел (или 'empty') [Enter для \"1 -3 7\"]: ",
                Arrays.asList(1, -3, 7));
        Integer sum = processor.reduce(numbers, Integer::sum, 0);
        System.out.println("Сумма элементов: " + sum);

        List<List<Integer>> listOfLists = readListOfIntListsWithDefault(scanner,
                "3) Введите списки чисел через ';' [Enter для \"1 2; 3 4 5; 6\"]: ",
                Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4, 5), List.of(6)));
        List<Integer> sizes = processor.map(listOfLists, List::size);
        Integer totalCount = processor.reduce(sizes, Integer::sum, 0);
        System.out.println("Список списков: " + listOfLists + " -> общее количество элементов: " + totalCount);
    }

    private static void runOriginPointTask(Scanner scanner) {
        System.out.println("--- Начало отсчёта ---");
        double x = readDouble(scanner, "Введите координату X: ");
        double y = readDouble(scanner, "Введите координату Y: ");
        double z = readDouble(scanner, "Введите координату Z: ");

        int targetType = readInt(scanner,
                "Выберите тип коробки (1 — classes.Box<classes.Point3D>, 2 — classes.Box<Object>): ");

        if (targetType == 2) {
            Box<Object> objectBox = new Box<>();
            putOriginPoint(objectBox, x, y, z);
            System.out.println("Коробка classes.Box<Object> после помещения точки: " + objectBox);
            System.out.println("Извлечённый объект: " + objectBox.take());
            System.out.println("Коробка classes.Box<Object> после извлечения: " + objectBox);
        } else {
            Box<Point3D> pointBox = new Box<>();
            putOriginPoint(pointBox, x, y, z);
            System.out.println("Коробка classes.Box<classes.Point3D> после помещения точки: " + pointBox);
            Point3D extracted = pointBox.take();
            System.out.println("Извлечённая точка: " + extracted);
            System.out.println("Коробка classes.Box<classes.Point3D> после извлечения: " + pointBox);
        }
    }

    public static void putOriginPoint(Box<? super Point3D> box, double x, double y, double z) {
        if (box == null) {
            throw new IllegalArgumentException("Коробка не может быть null.");
        }
        box.put(new Point3D(x, y, z));
    }

    private static void runBoxTask(Scanner scanner) {
        System.out.println("--- Обобщённая коробка (classes.Box<Integer>) ---");
        Box<Integer> box = new Box<>();

        int number = readInt(scanner, "Введите целое число для коробки (по условию можно ввести 3): ");
        box.put(number);
        System.out.println("Состояние коробки после добавления: " + box);

        try {
            box.put(number + 10);
        } catch (IllegalStateException e) {
            System.out.println("Ожидаемое исключение при попытке положить в непустую коробку: " + e.getMessage());
        }

        Integer extracted = extractBoxValue(box);
        System.out.println("Извлечённое значение: " + extracted);
        System.out.println("Состояние коробки после извлечения: " + box);
    }

    private static void runStorageTasks(Scanner scanner) {
        System.out.println("--- Неизменяемое хранилище (classes.Storage<T>) ---");
        System.out.println("Подсказка: чтобы передать null, введите 'null' (без кавычек).");

        Integer v1 = readNullableInt(scanner,
                "1) Введите число для Хранилища #1 или 'null' (альтернатива 0): ");
        Storage<Integer> storage1 = new Storage<>(v1);
        System.out.println(storage1 + " -> результат: " + extractStorageValue(storage1, 0));

        Integer v2 = readNullableInt(scanner,
                "2) Введите число для Хранилища #2 или 'null' (по условию 99, альтернатива -1): ");
        Storage<Integer> storage2 = new Storage<>(v2);
        System.out.println(storage2 + " -> результат: " + extractStorageValue(storage2, -1));

        String s3 = readNullableString(scanner,
                "3) Введите строку для Хранилища #3 или 'null' (альтернатива \"default\"): ");
        Storage<String> storage3 = new Storage<>(s3);
        System.out.println(storage3 + " -> результат: " + extractStorageValue(storage3, "default"));

        String s4 = readNullableString(scanner,
                "4) Введите строку для Хранилища #4 или 'null' (по условию \"hello\", альтернатива \"hello world\"): ");
        Storage<String> storage4 = new Storage<>(s4);
        System.out.println(storage4 + " -> результат: " + extractStorageValue(storage4, "hello world"));
    }

    private static <T> T extractBoxValue(Box<T> box) {
        return box.take();
    }

    private static <T> T extractStorageValue(Storage<T> storage, T alternative) {
        return storage.getOrDefault(alternative);
    }

    private static List<String> readStringListWithDefault(Scanner scanner, String prompt, List<String> defaultValue) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return new ArrayList<>(defaultValue);
            }
            if (line.equalsIgnoreCase("empty")) {
                return new ArrayList<>();
            }
            String[] parts = line.split("\\s+");
            if (parts.length > 0) {
                return Arrays.asList(parts);
            }
            System.out.println("Ошибка ввода: повторите попытку.");
        }
    }

    private static List<Integer> readIntListWithDefault(Scanner scanner, String prompt, List<Integer> defaultValue) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return new ArrayList<>(defaultValue);
            }
            if (line.equalsIgnoreCase("empty")) {
                return new ArrayList<>();
            }
            String[] parts = line.split("[,\\s]+");
            List<Integer> result = new ArrayList<>();
            boolean ok = true;
            for (String p : parts) {
                if (p.isEmpty()) continue;
                try {
                    result.add(Integer.parseInt(p));
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка ввода: '" + p + "' не является целым числом.");
                    ok = false;
                    break;
                }
            }
            if (ok && !result.isEmpty()) {
                return result;
            }
        }
    }

    private static List<int[]> readIntArraysWithDefault(Scanner scanner, String prompt, List<int[]> defaultValue) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return defaultValue;
            }
            String[] groupParts = line.split(";");
            List<int[]> result = new ArrayList<>();
            boolean ok = true;
            for (String group : groupParts) {
                String trimmedGroup = group.trim();
                if (trimmedGroup.isEmpty()) {
                    System.out.println("Ошибка ввода: пустой массив недопустим.");
                    ok = false;
                    break;
                }
                String[] numStrings = trimmedGroup.split("[,\\s]+");
                int[] arr = new int[numStrings.length];
                for (int i = 0; i < numStrings.length; i++) {
                    try {
                        arr[i] = Integer.parseInt(numStrings[i]);
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка ввода: '" + numStrings[i] + "' не является целым числом.");
                        ok = false;
                        break;
                    }
                }
                if (!ok) break;
                result.add(arr);
            }
            if (ok && !result.isEmpty()) {
                return result;
            }
        }
    }

    private static List<List<Integer>> readListOfIntListsWithDefault(Scanner scanner, String prompt,
                                                                     List<List<Integer>> defaultValue) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return defaultValue;
            }
            if (line.equalsIgnoreCase("empty")) {
                return new ArrayList<>();
            }
            String[] groupParts = line.split(";");
            List<List<Integer>> result = new ArrayList<>();
            boolean ok = true;
            for (String group : groupParts) {
                String trimmedGroup = group.trim();
                if (trimmedGroup.isEmpty()) {
                    result.add(new ArrayList<>());
                    continue;
                }
                String[] numStrings = trimmedGroup.split("[,\\s]+");
                List<Integer> subList = new ArrayList<>();
                for (String numStr : numStrings) {
                    try {
                        subList.add(Integer.parseInt(numStr));
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка ввода: '" + numStr + "' не является целым числом.");
                        ok = false;
                        break;
                    }
                }
                if (!ok) break;
                result.add(subList);
            }
            if (ok) {
                return result;
            }
        }
    }

    private static String formatArrays(List<int[]> arrays) {
        List<String> formatted = new ArrayList<>();
        for (int[] arr : arrays) {
            formatted.add(Arrays.toString(arr));
        }
        return formatted.toString();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода: введите целое число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода: введите число (например, 1.5 или -3).");
            }
        }
    }

    private static Integer readNullableInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("null")) {
                return null;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода: введите целое число или 'null'.");
            }
        }
    }

    private static String readNullableString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line.trim().equalsIgnoreCase("null")) {
                return null;
            }
            if (line.trim().isEmpty()) {
                System.out.println("Ошибка ввода: строка не должна быть пустой. Введите текст или 'null'.");
                continue;
            }
            return line;
        }
    }
}
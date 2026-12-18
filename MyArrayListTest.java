package collections;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Демонстрация и самопроверка собственной коллекции MyArrayList.
 */
public class MyArrayListTest {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("  [OK]   " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name);
        }
    }

    public static void run() {
        System.out.println("=== Тест собственной коллекции MyArrayList ===");

        MyArrayList<String> states = new MyArrayList<>();
        states.add("Германия");
        states.add("Франция");
        states.add("Великобритания");
        states.add("Испания");
        states.add(1, "Италия");
        System.out.println("Список: " + states);

        check("size() == 5", states.size() == 5);
        check("get(1) == Италия", states.get(1).equals("Италия"));

        states.set(1, "Дания");
        check("set(1, Дания)", states.get(1).equals("Дания"));
        check("contains(Германия)", states.contains("Германия"));
        check("indexOf(Испания) == 4", states.indexOf("Испания") == 4);
        check("indexOf(Китай) == -1", states.indexOf("Китай") == -1);

        states.add("Франция");
        check("lastIndexOf(Франция) == 5", states.lastIndexOf("Франция") == 5);

        boolean changed = states.addAll(2, Arrays.asList("Польша", "Чехия"));
        check("addAll(2, ...) вернул true", changed);
        check("после addAll элемент [2] == Польша", states.get(2).equals("Польша"));
        check("size() == 8", states.size() == 8);

        MyArrayList<String> sub = states.subList(1, 4);
        check("subList(1, 4) имеет 3 элемента", sub.size() == 3);
        System.out.println("subList(1, 4) = " + sub);

        states.sort(Comparator.naturalOrder());
        System.out.println("После sort: " + states);
        check("после сортировки первый элемент == Великобритания", states.get(0).equals("Великобритания"));

        check("remove(Германия) == true", states.remove("Германия"));
        check("remove(Китай) == false", !states.remove("Китай"));
        String removed = states.remove(0);
        check("remove(0) вернул Великобритания", removed.equals("Великобритания"));
        System.out.println("После удалений: " + states);

        System.out.print("Обход for-each:");
        for (String s : states) {
            System.out.print(" " + s);
        }
        System.out.println();

        Object[] arr = states.toArray();
        check("toArray().length == size()", arr.length == states.size());

        // рост ёмкости
        MyArrayList<Integer> numbers = new MyArrayList<>(2);
        for (int i = 0; i < 100; i++) {
            numbers.add(i);
        }
        check("100 элементов добавлено при ёмкости 2", numbers.size() == 100);
        check("ёмкость выросла", numbers.capacity() >= 100);
        check("numbers.get(99) == 99", numbers.get(99) == 99);

        // конструктор из коллекции
        MyArrayList<Integer> copy = new MyArrayList<>(Arrays.asList(3, 1, 2));
        check("конструктор из коллекции", copy.size() == 3 && copy.get(0) == 3);

        // исключения
        boolean thrown = false;
        try {
            copy.get(10);
        } catch (IndexOutOfBoundsException e) {
            thrown = true;
        }
        check("get(10) бросает IndexOutOfBoundsException", thrown);

        states.clear();
        check("clear() -> isEmpty()", states.isEmpty());

        System.out.printf("Итого: успешно %d, неуспешно %d%n%n", passed, failed);
    }
}

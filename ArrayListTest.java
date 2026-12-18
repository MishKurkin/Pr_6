package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Задание 1. Тестирование коллекции ArrayList.
 */
public class ArrayListTest {

    public static void run() {
        System.out.println("=== Тест ArrayList ===");

        ArrayList<String> states = new ArrayList<>();
        states.add("Германия");
        states.add("Франция");
        states.add("Великобритания");
        states.add("Испания");
        states.add(1, "Италия");                     // вставка по индексу
        System.out.println("После добавления: " + states);

        System.out.println("get(1) = " + states.get(1));
        states.set(1, "Дания");                      // замена по индексу
        System.out.println("После set(1, Дания): " + states);
        System.out.printf("В списке %d элементов%n", states.size());

        for (String state : states) {
            System.out.println("  " + state);
        }

        if (states.contains("Германия")) {
            System.out.println("Список содержит государство Германия");
        }
        System.out.println("indexOf(Испания) = " + states.indexOf("Испания"));
        System.out.println("lastIndexOf(Китай) = " + states.lastIndexOf("Китай"));

        // addAll по индексу
        ArrayList<String> extra = new ArrayList<>(Arrays.asList("Польша", "Чехия"));
        boolean changed = states.addAll(2, extra);
        System.out.println("addAll(2, ...) изменил список: " + changed + " -> " + states);

        // subList
        List<String> sub = states.subList(1, 4);
        System.out.println("subList(1, 4) = " + sub);

        // sort с компаратором
        states.sort(Comparator.naturalOrder());
        System.out.println("После sort: " + states);

        // удаление
        states.remove("Германия");
        String removed = states.remove(0);
        System.out.println("Удалён по индексу 0: " + removed);
        System.out.println("После удалений: " + states);

        // toArray
        Object[] countries = states.toArray();
        System.out.println("toArray():");
        for (Object country : countries) {
            System.out.println("  " + country);
        }

        // начальная ёмкость
        ArrayList<Integer> numbers = new ArrayList<>(25);
        numbers.ensureCapacity(50);
        for (int i = 1; i <= 5; i++) {
            numbers.add(i * i);
        }
        System.out.println("Список чисел с заданной ёмкостью: " + numbers);

        states.clear();
        System.out.println("После clear() пуст: " + states.isEmpty());
        System.out.println();
    }
}

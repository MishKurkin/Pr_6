package collections;

import java.util.LinkedList;

/**
 * Задание 2. Тестирование коллекции LinkedList.
 */
public class LinkedListTest {

    public static void run() {
        System.out.println("=== Тест LinkedList ===");

        LinkedList<String> states = new LinkedList<>();
        states.add("Германия");
        states.add("Франция");
        states.addLast("Великобритания");   // в конец
        states.addFirst("Испания");         // в начало
        states.add(1, "Италия");            // по индексу 1
        System.out.println("После добавления: " + states);

        System.out.printf("В списке %d элементов%n", states.size());
        System.out.println("get(1) = " + states.get(1));
        states.set(1, "Дания");
        for (String state : states) {
            System.out.println("  " + state);
        }

        if (states.contains("Германия")) {
            System.out.println("Список содержит государство Германия");
        }

        System.out.println("getFirst() = " + states.getFirst());
        System.out.println("getLast()  = " + states.getLast());
        System.out.println("peekFirst() = " + states.peekFirst());
        System.out.println("peekLast()  = " + states.peekLast());

        states.offerFirst("Португалия");
        states.offerLast("Норвегия");
        System.out.println("После offerFirst/offerLast: " + states);

        System.out.println("pollFirst() = " + states.pollFirst());
        System.out.println("pollLast()  = " + states.pollLast());

        states.remove("Германия");
        states.removeFirst();
        states.removeLast();
        System.out.println("После удалений: " + states);

        // список пользовательских объектов
        LinkedList<Person> people = new LinkedList<>();
        people.add(new Person("Mike"));
        people.addFirst(new Person("Tom"));
        people.addLast(new Person("Nick"));
        System.out.print("Люди до удаления:");
        for (Person p : people) {
            System.out.print(" " + p.getName());
        }
        System.out.println();

        people.remove(1);                   // удаление второго элемента
        System.out.print("Люди после remove(1):");
        for (Person p : people) {
            System.out.print(" " + p.getName());
        }
        System.out.println();

        Person first = people.getFirst();
        System.out.println("Первый элемент: " + first.getName());
        System.out.println();
    }

    static class Person {
        private final String name;

        Person(String value) {
            name = value;
        }

        String getName() {
            return name;
        }
    }
}

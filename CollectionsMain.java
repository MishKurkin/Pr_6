package collections;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Часть 1. Коллекции: запускает все три задания.
 */
public class CollectionsMain {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        ArrayListTest.run();       // задание 1
        LinkedListTest.run();      // задание 2
        MyArrayListTest.run();     // задание 3
    }
}

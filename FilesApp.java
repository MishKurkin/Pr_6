package files;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Часть 2. Работа с файлами (практическая работа №16).
 * Консольное меню с четырьмя заданиями:
 * 1. запись в файл введённой с клавиатуры информации;
 * 2. вывод информации из файла на экран;
 * 3. замена информации в файле на введённую с клавиатуры;
 * 4. добавление в конец файла текста, введённого с клавиатуры.
 */
public class FilesApp {

    private static final String DEFAULT_FILE = "notes.txt";
    private static final String END_MARK = "END";

    private static final Scanner in = new Scanner(System.in, StandardCharsets.UTF_8);

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        String fileName = args.length > 0 ? args[0] : DEFAULT_FILE;
        System.out.println("Рабочий файл: " + fileName);

        boolean running = true;
        while (running) {
            printMenu();
            String choice = in.hasNextLine() ? in.nextLine().trim() : "0";
            switch (choice) {
                case "1" -> writeToFile(fileName);
                case "2" -> readFromFile(fileName);
                case "3" -> replaceInFile(fileName);
                case "4" -> appendToFile(fileName);
                case "5" -> {
                    System.out.print("Новое имя файла: ");
                    String name = in.nextLine().trim();
                    if (!name.isEmpty()) {
                        fileName = name;
                    }
                    System.out.println("Рабочий файл: " + fileName);
                }
                case "0" -> running = false;
                default -> System.out.println("Неверный пункт меню.");
            }
        }
        System.out.println("Работа завершена.");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("--- Работа с файлами ---");
        System.out.println("1. Записать в файл информацию с клавиатуры");
        System.out.println("2. Вывести информацию из файла на экран");
        System.out.println("3. Заменить информацию в файле на введённую с клавиатуры");
        System.out.println("4. Добавить в конец файла текст с клавиатуры");
        System.out.println("5. Сменить файл");
        System.out.println("0. Выход");
        System.out.print("Ваш выбор: ");
    }

    /** Читает с клавиатуры строки до строки END (или конца ввода). */
    private static String readText() {
        System.out.println("Введите текст (завершите ввод строкой " + END_MARK + "):");
        StringBuilder sb = new StringBuilder();
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.equals(END_MARK)) {
                break;
            }
            sb.append(line).append('\n');
        }
        return sb.toString();
    }

    /** Общая запись: append=false — перезапись, append=true — дозапись. */
    private static void write(String fileName, String text, boolean append) {
        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8, append)) {
            writer.write(text);
            writer.flush();
            System.out.println(append ? "Текст добавлен в файл." : "Текст записан в файл.");
        } catch (IOException ex) {
            System.out.println("Ошибка записи: " + ex.getMessage());
        }
    }

    // Задание 1
    private static void writeToFile(String fileName) {
        write(fileName, readText(), false);
    }

    // Задание 2
    private static void readFromFile(String fileName) {
        try (FileReader reader = new FileReader(fileName, StandardCharsets.UTF_8)) {
            System.out.println("----- Содержимое файла " + fileName + " -----");
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println("----- Конец файла -----");
        } catch (IOException ex) {
            System.out.println("Ошибка чтения: " + ex.getMessage());
        }
    }

    // Задание 3
    private static void replaceInFile(String fileName) {
        System.out.println("Старое содержимое будет заменено.");
        write(fileName, readText(), false);
    }

    // Задание 4
    private static void appendToFile(String fileName) {
        write(fileName, readText(), true);
    }
}

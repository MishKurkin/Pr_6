# Практическая работа: коллекции и работа с файлами в Java

Проект выполнен на Java (JDK 17+, проверено на JDK 21), без внешних библиотек.

## Структура

```
src/
├── collections/                 Часть 1. Коллекции, очереди, списки
│   ├── ArrayListTest.java       Задание 1 — тест ArrayList
│   ├── LinkedListTest.java      Задание 2 — тест LinkedList
│   ├── MyArrayList.java         Задание 3 — собственная реализация ArrayList
│   ├── MyArrayListTest.java     Проверка MyArrayList (22 автопроверки)
│   └── CollectionsMain.java     Точка входа: запускает все три задания
└── files/                       Часть 2. Работа с файлами (ПР №16)
    └── FilesApp.java            Консольное меню, задания 1–4
```

## Часть 1. Коллекции

1. **ArrayList** — add (в конец и по индексу), get, set, size, contains, indexOf,
   lastIndexOf, addAll(index, ...), subList, sort(Comparator), remove (по объекту
   и индексу), toArray, начальная ёмкость и ensureCapacity, clear.
2. **LinkedList** — add/addFirst/addLast, offerFirst/offerLast, getFirst/getLast,
   peekFirst/peekLast, pollFirst/pollLast, removeFirst/removeLast, а также список
   пользовательских объектов `Person`.
3. **MyArrayList<E>** — собственная коллекция: внутренний массив `Object[]`,
   автоматический рост ёмкости (×1.5), конструкторы (по умолчанию, с ёмкостью,
   из коллекции), методы `add`, `add(index, e)`, `addAll`, `get`, `set`, `size`,
   `isEmpty`, `indexOf`, `lastIndexOf`, `contains`, `remove(index)`,
   `remove(Object)`, `clear`, `sort`, `subList`, `toArray`, `ensureCapacity`,
   `iterator` (работает for-each), `toString`. Неверные индексы дают
   `IndexOutOfBoundsException`.

## Часть 2. Работа с файлами

`FilesApp` — меню над одним текстовым файлом (по умолчанию `notes.txt`,
либо имя первым аргументом командной строки). Используются `FileWriter` и
`FileReader` в кодировке UTF-8.

| Пункт | Задание |
|------:|---------|
| 1 | Запись в файл введённой с клавиатуры информации (перезаписывает файл) |
| 2 | Вывод информации из файла на экран |
| 3 | Замена информации в файле на введённую с клавиатуры |
| 4 | Добавление в конец файла текста, введённого с клавиатуры |
| 5 | Сменить файл |
| 0 | Выход |

Ввод текста с клавиатуры завершается отдельной строкой `END`.

## Сборка и запуск

Из корня проекта:

```bash
mkdir out
javac -encoding UTF-8 -d out src/collections/*.java src/files/*.java

# Часть 1 — все задания по коллекциям
java -cp out collections.CollectionsMain

# Часть 2 — работа с файлами
java -cp out files.FilesApp            # файл notes.txt
java -cp out files.FilesApp my.txt     # свой файл
```

Если в консоли Windows вместо кириллицы «кракозябры», выполните `chcp 65001`
перед запуском.

## Пример сеанса (часть 2)

```
1  → ввести "привет мир", END     (файл создан)
4  → ввести "ещё", END            (текст добавлен в конец)
2  → на экране: привет мир / ещё
3  → ввести "новое", END          (содержимое заменено)
```

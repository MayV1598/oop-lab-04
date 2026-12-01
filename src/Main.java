import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public class Main {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("Среднее: " + StreamTasks.average(numbers));

        List<String> words = Arrays.asList("life", "cat", "Сметана");
        System.out.println("Верхний регистр с префиксом: " + StreamTasks.upperCaseWithPrefix(words));

        List<Integer> withDuplicates = Arrays.asList(1, 2, 2, 3, 4, 1, 4, 5, 1);
        System.out.println("Квадраты уникальных: " + StreamTasks.squaresOfUnique(withDuplicates));

        System.out.println("Последний элемент: " + StreamTasks.last(numbers));
        try {
            StreamTasks.last(Collections.emptyList());
        } catch (NoSuchElementException e) {
            System.out.println("Пустая коллекция: " + e.getMessage());
        }

        System.out.println("Сумма чётных: " + StreamTasks.sumOfEven(new int[]{1, 2, 3, 4, 5, 6}));
        System.out.println("Нет чётных: " + StreamTasks.sumOfEven(new int[]{1, 3, 5, 7, 9}));

        System.out.println("Map: " + StreamTasks.toMapByFirstChar(words));
    }
}

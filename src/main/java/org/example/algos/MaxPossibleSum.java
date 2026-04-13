package org.example;

public class MaxPossibleSum {
    /**
     * Вычисляет максимальную возможную сумму массива,
     * если разрешено любое количество раз менять знаки
     * у двух соседних элементов.
     *
     * @param arr массив целых чисел
     * @return максимальная достижимая сумма
     */
    public static long maxPossibleSum(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        long sumOfAbsolutes = 0;      // Сумма модулей всех элементов
        int minAbsolute = Integer.MAX_VALUE;  // Минимальный модуль
        int negativeCount = 0;        // Количество отрицательных элементов

        for (int num : arr) {
            int absVal = Math.abs(num);

            sumOfAbsolutes += absVal;
            minAbsolute = Math.min(minAbsolute, absVal);

            if (num < 0) {
                negativeCount++;
            }
        }

        // Если отрицательных нечётное количество — один элемент
        // обязан остаться отрицательным. Выбираем с минимальным модулем.
        if (negativeCount % 2 == 1) {
            sumOfAbsolutes -= 2L * minAbsolute;
        }

        return sumOfAbsolutes;
    }

    // ================= Тесты =================
    static void main() {
        // Тест 1: пример из условия
        int[] test1 = {-2, 1, 3,};
        System.out.println("Тест 1: " + maxPossibleSum(test1)); // Ожидается: 4
        // Объяснение: [-2,1,3] → [2,-1,3], сумма = 4

        // Тест 2: все положительные
        int[] test2 = {1, 2, 3};
        System.out.println("Тест 2: " + maxPossibleSum(test2)); // Ожидается: 6

        // Тест 3: чётное количество отрицательных
        int[] test3 = {-1, -2, 3};
        System.out.println("Тест 3: " + maxPossibleSum(test3)); // Ожидается: 6
        // Можно сделать [1, 2, 3]

        // Тест 4: нечётное количество отрицательных
        int[] test4 = {-1, -2, -3};
        System.out.println("Тест 4: " + maxPossibleSum(test4)); // Ожидается: 4
        // Лучший вариант: [1, 2, -3] или аналогичный

        // Тест 5: один элемент
        int[] test5 = {-5};
        System.out.println("Тест 5: " + maxPossibleSum(test5)); // Ожидается: -5
        // Нельзя изменить знак одного элемента (нужна пара)

        // Тест 6: есть ноль
        int[] test6 = {-3, 0, 2};
        System.out.println("Тест 6: " + maxPossibleSum(test6)); // Ожидается: 5
        // Ноль помогает: [-3,0,2] → [3,0,2], сумма = 5
    }
}

//Альтернативная реализация через Stream API (Java 8+)
//
// import java.util.Arrays;
//
//public static long maxPossibleSumStream(int[] arr) {
//    if (arr == null || arr.length == 0) return 0;
//
//    long sumAbs = Arrays.stream(arr)
//                        .mapToLong(Math::abs)
//                        .sum();
//
//    int minAbs = Arrays.stream(arr)
//                       .map(Math::abs)
//                       .min()
//                       .orElse(0);
//
//    long negativeCount = Arrays.stream(arr)
//                               .filter(x -> x < 0)
//                               .count();
//
//    return (negativeCount % 2 == 1) ? sumAbs - 2L * minAbs : sumAbs;
//}

//Вывод
//Задача решается за O(n) с помощью простого подсчёта:
//Суммируем модули всех элементов
//считаем количество отрицательных
//Если их нечётное количество — вычитаем удвоенный минимальный модуль
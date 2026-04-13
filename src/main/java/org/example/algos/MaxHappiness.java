package org.example;

import java.util.Arrays;

public class MaxHappiness {

    /**
     * Находит максимальный уровень счастья вечеринки.
     *
     * @param friends массив [wealth, happiness] для каждого друга
     * @return максимальная достижимая сумма счастья
     * Алгоритм:
     * 1. Сортируем по достатку
     * 2. Скользящее окно: все в окне должны удовлетворять
     *    условию max_wealth < 2 * min_wealth
     * 3. Отслеживаем максимум суммы счастья
     */
    public static int maxHappiness(int[][] friends) {
        if (friends == null || friends.length == 0) {
            return 0;
        }

        // Сортируем по уровню достатка (по возрастанию)
        Arrays.sort(friends, (a, b) -> Integer.compare(a[0], b[0]));

        int n = friends.length;
        int maxHappiness = 0;
        int currentHappiness = 0;
        int left = 0;

        // Скользящее окно: right расширяет, left сужает при нарушении условия
        for (int right = 0; right < n; right++) {
            // Пока новый друг нарушает условие комфорта с самым "бедным" в окне
            while (friends[right][0] >= 2 * friends[left][0]) {
                currentHappiness -= friends[left][1];
                left++;
            }

            // Добавляем счастье текущего друга
            currentHappiness += friends[right][1];

            // Обновляем максимум
            maxHappiness = Math.max(maxHappiness, currentHappiness);
        }

        return maxHappiness;
    }

    // ================= Тесты =================
    public static void main(String[] args) {
        // Тест 1: пример из условия
        int[][] test1 = {{1, 3}, {5, 2}, {3, 2}};
        System.out.println("Тест 1: " + maxHappiness(test1));
        // Ожидается: 4 → приглашаем [3,2] и [5,2]: 2+2=4

        // Тест 2: все друзья совместимы
        int[][] test2 = {{2, 5}, {3, 4}, {3, 3}};
        System.out.println("Тест 2: " + maxHappiness(test2));
        // Ожидается: 12 → все: 5+4+3=12 (3 < 2*2)

        // Тест 3: один друг
        int[][] test3 = {{10, 7}};
        System.out.println("Тест 3: " + maxHappiness(test3));
        // Ожидается: 7

        // Тест 4: никто не совместим
        int[][] test4 = {{1, 10}, {100, 10}};
        System.out.println("Тест 4: " + maxHappiness(test4));
        // Ожидается: 10 → только один из друзей (100 >= 2*1)

        // Тест 5: граничный случай (равно 2x)
        int[][] test5 = {{2, 5}, {4, 10}};
        System.out.println("Тест 5: " + maxHappiness(test5));
        // Ожидается: 10 → только [4,10], т.к. 4 >= 2*2 (не строго меньше)

        // Тест 6: несколько групп
        int[][] test6 = {{1, 1}, {2, 5}, {3, 3}, {10, 100}};
        System.out.println("Тест 6: " + maxHappiness(test6));
        // Ожидается: 100 → либо [1,2,3] = 9, либо [10] = 100
    }
}

//Время - O(n log n) Сортировка + линейный проход двумя указателями
//Память - O(1) Только несколько переменных (сортировка in-place)

//Задача решается эффективно с помощью:
//Сортировки по достатку
//Скользящего окна, которое поддерживает инвариант: max_wealth < 2 * min_wealth
//Жадного обновления максимума суммы счастья
//Это классический пример задачи на интервальное ограничение + two pointers,
//где ключ к решению — правильно сформулировать условие совместимости и
//использовать сортировку для эффективного перебора.
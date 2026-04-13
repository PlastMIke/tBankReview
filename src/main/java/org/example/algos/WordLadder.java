package org.example;

import java.util.*;

public class WordLadder {

    /**
     * Находит длину кратчайшей цепочки преобразований
     * от start до finish, где соседние слова отличаются
     * ровно на одну букву.
     *
     * @param start начальное слово
     * @param finish конечное слово
     * @param words массив допустимых промежуточных слов
     * @return длина кратчайшей цепочки, или 0 если невозможно
     */
    public static int shortestTransformation(String start, String finish, String[] words) {
        if (start == null || finish == null || words == null) {
            return 0;
        }

        // Если start и finish одинаковы
        if (start.equals(finish)) {
            return 1;
        }

        // HashSet для O(1) проверки наличия слова в словаре
        Set<String> wordSet = new HashSet<>(Arrays.asList(words));

        // Если finish нет в словаре — невозможно достичь
        if (!wordSet.contains(finish)) {
            return 0;
        }

        // Queue для BFS: храним пары (слово, расстояние)
        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(start, 1));

        // Set для отслеживания посещённых слов
        Set<String> visited = new HashSet<>();
        visited.add(start);

        // BFS
        while (!queue.isEmpty()) {
            Pair current = queue.poll();
            String word = current.word;
            int distance = current.distance;

            // Перебираем все слова из словаря
            for (String nextWord : wordSet) {
                // Если слово ещё не посещено и отличается на 1 букву
                if (!visited.contains(nextWord) && differsByOne(word, nextWord)) {

                    // Если нашли finish — возвращаем ответ
                    if (nextWord.equals(finish)) {
                        return distance + 1;
                    }

                    // Добавляем в очередь для дальнейшего поиска
                    visited.add(nextWord);
                    queue.offer(new Pair(nextWord, distance + 1));
                }
            }
        }

        // Если finish недостижим
        return 0;
    }

    /**
     * Проверяет, отличаются ли два слова ровно на одну букву.
     * Предполагается, что слова одинаковой длины.
     */
    private static boolean differsByOne(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        int diffCount = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                diffCount++;
                if (diffCount > 1) {
                    return false; // Уже больше одной разницы
                }
            }
        }
        return diffCount == 1; // Ровно одна разница
    }

    // Вспомогательный класс для хранения слова и расстояния
    private static class Pair {
        String word;
        int distance;

        Pair(String word, int distance) {
            this.word = word;
            this.distance = distance;
        }
    }

    // ================= Тесты =================
    public static void main(String[] args) {
        // Тест 1: пример из условия
        String[] words1 = {"пик", "кот", "сок", "тик", "тир", "ток", "ком"};
        int result1 = shortestTransformation("пир", "сок", words1);
        System.out.println("Тест 1: " + result1); // Ожидается: 5
        // Цепочка: пир → тир → тик → ток → сок

        // Тест 2: start и finish соседние
        String[] words2 = {"кот", "сок"};
        int result2 = shortestTransformation("кот", "сок", words2);
        System.out.println("Тест 2: " + result2); // Ожидается: 2

        // Тест 3: невозможно преобразовать
        String[] words3 = {"кот", "дом"};
        int result3 = shortestTransformation("пир", "сок", words3);
        System.out.println("Тест 3: " + result3); // Ожидается: 0

        // Тест 4: start == finish
        String[] words4 = {"пир", "сок"};
        int result4 = shortestTransformation("пир", "пир", words4);
        System.out.println("Тест 4: " + result4); // Ожидается: 1

        // Тест 5: более длинная цепочка на английском
        String[] words5 = {"hot", "dot", "dog", "lot", "log", "cog"};
        int result5 = shortestTransformation("hit", "cog", words5);
        System.out.println("Тест 5: " + result5); // Ожидается: 5
        // hit → hot → dot → dog → cog
    }
}

//// Вместо перебора всех слов, генерируем "паттерны":
//// "пир" → "*ир", "п*р", "пи*"
//// Слова с одинаковым паттерном — соседи
//
//public static int shortestTransformationOptimized(String start, String finish, String[] words) {
//    if (start.equals(finish)) return 1;
//
//    Set<String> wordSet = new HashSet<>(Arrays.asList(words));
//    if (!wordSet.contains(finish)) return 0;
//
//    // Строим карту: паттерн → список слов
//    Map<String, List<String>> patternMap = new HashMap<>();
//    for (String word : wordSet) {
//        for (int i = 0; i < word.length(); i++) {
//            String pattern = word.substring(0, i) + "*" + word.substring(i + 1);
//            patternMap.computeIfAbsent(pattern, k -> new ArrayList<>()).add(word);
//        }
//    }
//
//    Queue<Pair> queue = new LinkedList<>();
//    queue.offer(new Pair(start, 1));
//    Set<String> visited = new HashSet<>();
//    visited.add(start);
//
//    while (!queue.isEmpty()) {
//        Pair current = queue.poll();
//        String word = current.word;
//        int dist = current.distance;
//
//        for (int i = 0; i < word.length(); i++) {
//            String pattern = word.substring(0, i) + "*" + word.substring(i + 1);
//
//            for (String next : patternMap.getOrDefault(pattern, new ArrayList<>())) {
//                if (!visited.contains(next)) {
//                    if (next.equals(finish)) return dist + 1;
//                    visited.add(next);
//                    queue.offer(new Pair(next, dist + 1));
//                }
//            }
//        }
//    }
//    return 0;
//}

//1. Базовый BFS (Маленький словарь (N < 1000))
//Время - O(N² × K)
//Память - O(N)
//
//2. С паттернами (Большой словарь, много запросов)
//Время - O(N × K²)
//Память - O(N × K)
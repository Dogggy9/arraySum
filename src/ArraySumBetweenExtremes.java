public class ArraySumBetweenExtremes {

    public static int sumNegativeBetweenExtremes(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }

        // Находим индексы максимального и минимального элементов
        int indexMax = 0;
        int indexMin = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[indexMax]) {
                indexMax = i;
            }
            if (arr[i] < arr[indexMin]) {
                indexMin = i;
            }
        }

        // Определяем границы диапазона (элементы между экстремумами)
        int left = Math.min(indexMax, indexMin) + 1;
        int right = Math.max(indexMax, indexMin);

        // Вычисляем сумму отрицательных элементов в диапазоне
        int sum = 0;
        for (int i = left; i < right; i++) {
            if (arr[i] < 0) {
                sum += arr[i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        // Пример 1: между экстремумами нет элементов
        int[] array1 = {3, -5, 2, -10, 8, -1, 4};
        System.out.println("Сумма: " + sumNegativeBetweenExtremes(array1)); // 0

        // Пример 2: между экстремумами есть отрицательные элементы
        int[] array2 = {1, -5, 10, -2, -8, 3, 0};
        System.out.println("Сумма: " + sumNegativeBetweenExtremes(array2)); // -2
    }
}
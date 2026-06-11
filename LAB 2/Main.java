public class Main {
    public static void main(String[] args) {

        // Крок 1: зчитуємо розмірність з командного рядка
        int n = Integer.parseInt(args[0]);

        // Крок 2: створюємо і заповнюємо масив випадковими числами [0;1)
        double[] array = new double[n];
        for (int i = 0; i < n; i++) {
            array[i] = Math.random();
        }

        // Крок 3: виводимо початковий масив
        System.out.println("=== Початковий масив ===");
        for (int i = 0; i < n; i++) {
            System.out.printf("array[%d] = %.4f%n", i, array[i]);
        }

        // Крок 4: піднімаємо парні індекси (0, 2, 4...) до 5-го степеня
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                array[i] = Math.pow(array[i], 5);
            }
        }

        // Крок 5: виводимо результат
        System.out.println("\n=== Результат (парні індекси в 5-му степені) ===");
        for (int i = 0; i < n; i++) {
            System.out.printf("array[%d] = %.4f%n", i, array[i]);
        }
    }
}
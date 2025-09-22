package org.example;

import java.util.Scanner;

public class StoreProject {

    // начальные запасы продуктов
    private int kartoshka = 10;
    private int luk = 8;
    private int morkov = 6;

    public boolean foodstore() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Магазин ===");
            System.out.println("1. Продать картошку");
            System.out.println("2. Продать лук");
            System.out.println("3. Продать морковь");
            System.out.println("4. Показать остатки");
            System.out.println("0. Выйти");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    sellProduct("Kartoshka");
                    break;
                case 2:
                    sellProduct("Luk");
                    break;
                case 3:
                    sellProduct("Morkov");
                    break;
                case 4:
                    showStock();
                    break;
                case 0:
                    System.out.println("Выход из программы...");
                    return false;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    // функция продажи товара
    private void sellProduct(String product) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество для продажи: ");
        int count = scanner.nextInt();

        switch (product) {
            case "Kartoshka":
                if (kartoshka >= count) {
                    kartoshka -= count;
                    System.out.println("Продано " + count + " картошки. Остаток: " + kartoshka);
                } else {
                    System.out.println("Недостаточно картошки! Остаток: " + kartoshka);
                }
                break;

            case "Luk":
                if (luk >= count) {
                    luk -= count;
                    System.out.println("Продано " + count + " лука. Остаток: " + luk);
                } else {
                    System.out.println("Недостаточно лука! Остаток: " + luk);
                }
                break;

            case "Morkov":
                if (morkov >= count) {
                    morkov -= count;
                    System.out.println("Продано " + count + " моркови. Остаток: " + morkov);
                } else {
                    System.out.println("Недостаточно моркови! Остаток: " + morkov);
                }
                break;
        }
    }

    // показать остатки товаров
    private void showStock() {
        System.out.println("\n=== Остатки на складе ===");
        System.out.println("Картошка: " + kartoshka);
        System.out.println("Лук: " + luk);
        System.out.println("Морковь: " + morkov);
    }

    // запуск программы
    public static void main(String[] args) {
        StoreProject store = new StoreProject();
        store.foodstore();
    }
}

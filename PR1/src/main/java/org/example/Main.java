package org.example;

import org.example.models.Category;
import org.example.models.Order;
import org.example.models.Product;
import org.example.service.Cart;
import org.example.service.SearchItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ласкаво просимо в StoreOnline!!!");
        Category category1 = new Category(1,"Смартфони");
        Category category2 = new Category(2,"Телевізори");
        Category category3 = new Category(3,"Аксесуари");

        Product product1 = new Product(1,"Iphone 4", 2800,"Білий, повний комплект, 8гб пам'яті",category1);
        Product product2 = new Product(2,"Iphone 5", 5300,"Білий, повний комплект, 16гб пам'яті",category1);
        Product product3 = new Product(3,"Кінескопний телевізор Sharp", 950,"Сірий, пульт в комплекті, діагональ 21 дюйм",category2);
        Product product4 = new Product(4,"Телевізор КВН49", 2000,"Коричневий, 16 радіоламп, рік випуску 1949",category2);
        Product product5 = new Product(5,"Hamilton Pulsar P1", 30000,"Неймовірний вигляд, мінімалістичний дизайн, рік випуску 1970",category3);
        Product product6 = new Product(6,"Apple iPod", 700,"Неймовірний вигляд, золотий, рік випуску 2005, 8гб пам'яті",category3);

        List<Product> allProducts = new ArrayList<>();
        allProducts.add(product1);
        allProducts.add(product2);
        allProducts.add(product3);
        allProducts.add(product4);
        allProducts.add(product5);
        allProducts.add(product6);

        Cart cart = new Cart();
        SearchItem searchProduct = new SearchItem(allProducts);
        List<Order> orderHistory = new ArrayList<>();

        while (true) {
            System.out.println();
            System.out.println("0. Вихід");
            System.out.println("1. Переглянути список товарів");
            System.out.println("2. Додати товар до кошика");
            System.out.println("3. Переглянути кошик");
            System.out.println("4. Зробити замовлення");
            System.out.println("5. Очистити кошик");
            System.out.println("6. Переглянути замовлення");
            System.out.println("7. Пошук товарів");
            System.out.println();
            System.out.print("Виберіть опцію: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "0":
                    System.out.println();
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                case "1":
                    System.out.println();
                    System.out.println(product1);
                    System.out.println(product2);
                    System.out.println(product3);
                    System.out.println(product4);
                    System.out.println(product5);
                    System.out.println(product6);
                    break;
                case "2":
                    System.out.println();
                    System.out.print("Введіть ID товару для додавання до кошика: ");

                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (id == 1) {
                        cart.addProduct(product1);
                        System.out.println("Товар додано до кошика!");
                    } else if (id == 2) {
                        cart.addProduct(product2);
                        System.out.println("Товар додано до кошика!");
                    } else if (id == 3) {
                        cart.addProduct(product3);
                        System.out.println("Товар додано до кошика!");
                    } else {
                        System.out.println("Товар з таким ID не знайдено!");
                    }

                    break;
                case "3":
                    if (cart.getProducts().isEmpty()) {
                        System.out.println();
                        System.out.println("Кошик порожній!");
                    } else {
                        System.out.println(cart);
                    }
                    break;
                case "4":
                    if (cart.getProducts().isEmpty()) {
                        System.out.println();
                        System.out.println("Додайте товари перед оформленням замовлення!");
                    } else {
                        Order order = new Order(cart);
                        orderHistory.add(order);
                        System.out.println();
                        System.out.println("Замовлення оформлено!");
                        System.out.println();
                        System.out.println(order);
                        cart.clearCart();
                    }

                    break;
                case "5":
                    if (!cart.getProducts().isEmpty()) {
                        cart.clearCart();
                        System.out.println();
                        System.out.println("Кошик було очищено!");
                    } else {
                        System.out.println();
                        System.out.println("Кошик порожній!");
                    }

                    break;
                case "6":
                    System.out.println();

                    if (orderHistory.isEmpty()) {
                        System.out.println("Історія замовлень порожня!");
                    } else {
                        System.out.println("Історія ваших замовлень: ");
                        System.out.println();

                        for (int i = 0; i < orderHistory.size(); i++) {
                            System.out.println("--------------------");
                            System.out.println("Замовлення #" + (i + 1));
                            for (Product product : orderHistory.get(i).getProducts()) {
                                System.out.println(product.toString());
                            }
                            System.out.println("Загальна вартість: " + orderHistory.get(i).getTotalPrice());
                            System.out.println("Статус: " + orderHistory.get(i).getStatus());
                            System.out.println("--------------------");
                        }
                    }

                    break;
                case "7":
                    System.out.println();
                    System.out.print("Що шукаємо? ");
                    String searchTerm = scanner.nextLine();
                    List<Product> searchResults = searchProduct.search(searchTerm);

                    if (searchResults.isEmpty()) {
                        System.out.println();
                        System.out.println("За вашим запитом '" + searchTerm + "' товарів не знайдено!");
                    } else {
                        System.out.println();
                        System.out.println("Результати пошуку за запитом '" + searchTerm + "':");
                        System.out.println("Знайдено товарів: " + searchResults.size());
                        System.out.println();

                        for (Product product : searchResults) {
                            System.out.println(product);
                        }
                    }

                    break;
                default:
                    System.out.println();
                    System.out.println("Невідома опція! Спробуйте ще раз!");
                    break;
            }
        }
    }
}

package src.CommerceSystem.domain;

import src.Category.domain.Category;
import src.Customer.domain.Customer;
import src.Product.domain.Product;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    private List<Category> categories;
    private List<Customer> customers;

    public CommerceSystem(List<Category> categories, List<Customer> customers) {
        this.categories = categories;
        this.customers = customers;
    }

    public List<Category> getCategories() { return categories; }
    public List<Customer> getCustomers() { return customers; }

    public void setCategories(List<Category> categories) { this.categories = categories; }
    public void setCustomers(List<Customer> customers) { this.customers = customers; }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMainMenu();
            int input = scanner.nextInt();

            if (isExit(input)) {
                printExitMessage(scanner);
                break;
            }

            if (isInvalidInput(input, categories.size())) {
                printInvalidInputMessage(categories.size());
                continue;
            }

            Category selectedCategory = categories.get(input - 1);
            showCategoryMenu(scanner, selectedCategory);
        }
    }

    private void printMainMenu() {
        System.out.println("\n[ 실시간 커머스 플랫폼 메인 ]");
        for (int i = 0; i < categories.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, categories.get(i).getName());
        }
        System.out.println("0. 종료      | 프로그램 종료");
        System.out.print("\n번호를 입력하세요: ");
    }

    private void showCategoryMenu(Scanner scanner, Category category) {
        while (true) {
            printCategoryMenu(category);
            int input = scanner.nextInt();

            if (isExit(input)) {
                break;
            }

            List<Product> products = category.getProducts();

            if (isInvalidInput(input, products.size())) {
                printInvalidInputMessage(products.size());
                continue;
            }

            Product selected = products.get(input - 1);
            System.out.printf("\n선택한 상품: %s | %,d원 | %s | 재고: %d개%n",
                    selected.getName(),
                    selected.getPrice(),
                    selected.getDescription(),
                    selected.getStock()
                             );
        }
    }

    private void printCategoryMenu(Category category) {
        System.out.println("\n[ " + category.getName() + " 카테고리 ]");
        List<Product> products = category.getProducts();

        if (products.isEmpty()) {
            System.out.println("등록된 상품이 없습니다.");
        } else {
            for (int i = 0; i < products.size(); i++) {
                Product product = products.get(i);
                System.out.printf("%d. %-15s | %,7d원 | %s%n",
                        i + 1,
                        product.getName(),
                        product.getPrice(),
                        product.getDescription()
                                 );
            }
        }
        System.out.println("0. 뒤로가기");
        System.out.print("\n번호를 입력하세요: ");
    }

    private void printExitMessage(Scanner scanner) {
        System.out.println("커머스 플랫폼을 종료합니다.");
        scanner.close();
    }

    private void printInvalidInputMessage(int size) {
        System.out.println("올바른 번호를 입력해주세요. (0 ~ " + size + ")");
    }

    private boolean isExit(int input) {
        return input == 0;
    }

    private boolean isInvalidInput(int input, int size) {
        return input < 1 || input > size;
    }
}
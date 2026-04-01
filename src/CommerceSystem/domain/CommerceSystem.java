package src.CommerceSystem.domain;

import src.Cart.domain.Cart;
import src.Cart.domain.CartItem;
import src.Category.domain.Category;
import src.Customer.domain.Customer;
import src.Product.domain.Product;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    private List<Category> categories;
    private List<Customer> customers;
    private Cart cart;

    public CommerceSystem(List<Category> categories, List<Customer> customers) {
        this.categories = categories;
        this.customers = customers;
        this.cart = new Cart();
    }

    public List<Category> getCategories() { return categories; }
    public List<Customer> getCustomers() { return customers; }

    public void setCategories(List<Category> categories) { this.categories = categories; }
    public void setCustomers(List<Customer>  customers) { this.customers = customers; }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMainMenu();
            int input = scanner.nextInt();

            if (isExit(input)) {
                printExitMessage(scanner);
                break;
            }

            // 장바구니가 있을 때만 4, 5번 유효 - 없을 때는
            if (input == 4) {
                if (cart.isEmpty()) {
                    System.out.println("장바구니가 비어 있습니다.");
                    continue;
                }
                showCartMenu(scanner);
                continue;
            }

            if (input == 5) {
                if (cart.isEmpty()) {
                    System.out.println("장바구니가 비어 있습니다.");
                    continue;
                }
                cancelOrder();
                continue;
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

        if (!cart.isEmpty()) {
            System.out.println("\n[ 주문 관리 ]");
            System.out.println("4. 장바구니 확인    | 장바구니를 확인 후 주문합니다.");
            System.out.println("5. 주문 취소       | 진행중인 주문을 취소합니다.");
        }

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
            printProductDetail(selected);
            showAddToCartMenu(scanner, selected);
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
                System.out.printf("%d. %-15s | %,7d원 | %s | 재고: %d개%n",
                        i + 1,
                        product.getName(),
                        product.getPrice(),
                        product.getDescription(),
                        product.getStock()
                                 );
            }
        }
        System.out.println("0. 뒤로가기");
        System.out.print("\n번호를 입력하세요: ");
    }

    private void printProductDetail(Product product) {
        System.out.printf("\n선택한 상품: %s | %,d원 | %s | 재고: %d개%n",
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                product.getStock()
                         );
    }

    private void showAddToCartMenu(Scanner scanner, Product product) {
        System.out.printf("\n\"%s | %,d원 | %s\"%n",
                product.getName(),
                product.getPrice(),
                product.getDescription()
                         );
        System.out.println("위 상품을 장바구니에 추가하시겠습니까?");
        System.out.println("1. 확인        2. 취소");
        System.out.print("\n번호를 입력하세요: ");

        int input = scanner.nextInt();

        if (input == 1) {
            cart.addItem(product);
        } else if (input == 2) {
            System.out.println("취소되었습니다.");
        } else {
            System.out.println("올바른 번호를 입력해주세요. (1 또는 2)");
        }
    }

    private void showCartMenu(Scanner scanner) {
        printCartDetail();
        System.out.println("\n1. 주문 확정      2. 메인으로 돌아가기");
        System.out.print("\n번호를 입력하세요: ");

        int input = scanner.nextInt();

        if (input == 1) {
            confirmOrder();
        } else if (input == 2) {
            System.out.println("메인 메뉴로 돌아갑니다.");
        } else {
            System.out.println("올바른 번호를 입력해주세요. (1 또는 2)");
        }
    }

    private void printCartDetail() {
        System.out.println("\n[ 장바구니 내역 ]");
        for (CartItem item : cart.getItems()) {
            System.out.printf("%s | %,d원 | %s | 수량: %d개%n",
                    item.getProduct().getName(),
                    item.getProduct().getPrice(),
                    item.getProduct().getDescription(),
                    item.getQuantity()
                             );
        }
        System.out.println("\n[ 총 주문 금액 ]");
        System.out.printf("%,d원%n", cart.getTotalPrice());
    }

    //stock 부족 제외
    private void confirmOrder() {
        int confirmedTotal = 0;

        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            int currentStock = product.getStock();
            int orderQty = item.getQuantity();

            if (currentStock < orderQty) {
                System.out.printf("%s의 재고가 부족하여 주문에서 제외됩니다. (현재 재고: %d개)%n",
                        product.getName(), currentStock);
                continue;
            }

            product.setStock(currentStock - orderQty);
            System.out.printf("%s 재고가 %d개 → %d개로 업데이트되었습니다.%n",
                    product.getName(), currentStock, product.getStock());

            confirmedTotal += item.getTotalPrice();
        }

        cart.clear();
        System.out.printf("%n주문이 완료되었습니다! 총 금액: %,d원%n", confirmedTotal);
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

    private void cancelOrder() {
        cart.clear();
        System.out.println("주문이 취소되었습니다.");
    }
}
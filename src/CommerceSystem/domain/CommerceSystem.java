package src.CommerceSystem.domain;

import src.Admin.domain.Admin;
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
    private Admin admin;

    public CommerceSystem(List<Category> categories, List<Customer> customers, Admin admin) {
        this.categories = categories;
        this.customers = customers;
        this.cart = new Cart();
        this.admin = admin;  // 내부 생성 → 외부 주입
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

            if (input == 6) {
                showAdminLogin(scanner);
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

    // ── 메인 메뉴 ───────────────────────────────────────

    private void printMainMenu() {
        System.out.println("\n[ 실시간 커머스 플랫폼 메인 ]");
        for (int i = 0; i < categories.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, categories.get(i).getName());
        }
        System.out.println("0. 종료      | 프로그램 종료");
        System.out.println("6. 관리자 모드");

        if (!cart.isEmpty()) {
            System.out.println("\n[ 주문 관리 ]");
            System.out.println("4. 장바구니 확인    | 장바구니를 확인 후 주문합니다.");
            System.out.println("5. 주문 취소       | 진행중인 주문을 취소합니다.");
        }

        System.out.print("\n번호를 입력하세요: ");
    }

    // ── 관리자 인증 ─────────────────────────────────────

    private void showAdminLogin(Scanner scanner) {
        admin.resetFailCount();

        while (!admin.isLocked()) {
            System.out.print("\n관리자 비밀번호를 입력해주세요: ");
            String input = scanner.next();

            if (admin.authenticate(input)) {
                System.out.println("관리자 인증 성공!");
                showAdminMenu(scanner);
                return;
            }

            if (admin.isLocked()) {
                System.out.println("비밀번호 입력 횟수를 초과했습니다. 메인 메뉴로 돌아갑니다.");
            } else {
                System.out.printf("비밀번호가 틀렸습니다. (%d회 실패)%n", admin.getFailCount());
            }
        }
    }

    // ── 관리자 메뉴 ─────────────────────────────────────

    private void showAdminMenu(Scanner scanner) {
        while (true) {
            printAdminMenu();
            int input = scanner.nextInt();

            if (isExit(input)) {
                System.out.println("메인 메뉴로 돌아갑니다.");
                break;
            }

            if (isInvalidInput(input, 4)) {
                System.out.println("올바른 번호를 입력해주세요. (0 ~ 4)");
                continue;
            }

            switch (input) {
                case 1 -> showAddProductMenu(scanner);
                case 2 -> showEditProductMenu(scanner);
                case 3 -> showDeleteProductMenu(scanner);
                case 4 -> printAllProducts();
            }
        }
    }

    private void printAdminMenu() {
        System.out.println("\n[ 관리자 모드 ]");
        System.out.println("1. 상품 추가");
        System.out.println("2. 상품 수정");
        System.out.println("3. 상품 삭제");
        System.out.println("4. 전체 상품 현황");
        System.out.println("0. 메인으로 돌아가기");
        System.out.print("\n번호를 입력하세요: ");
    }

    // ── 상품 추가 ────────────────────────────────────────

    private void showAddProductMenu(Scanner scanner) {
        System.out.println("\n어느 카테고리에 상품을 추가하시겠습니까?");
        for (int i = 0; i < categories.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, categories.get(i).getName());
        }
        System.out.print("\n번호를 입력하세요: ");

        int input = scanner.nextInt();
        if (isInvalidInput(input, categories.size())) {
            printInvalidInputMessage(categories.size());
            return;
        }

        Category selectedCategory = categories.get(input - 1);
        addProductToCategory(scanner, selectedCategory);
    }

    private void addProductToCategory(Scanner scanner, Category category) {
        System.out.println("\n[ " + category.getName() + " 카테고리에 상품 추가 ]");

        String name;
        while (true) {
            System.out.print("상품명을 입력해주세요: ");
            name = scanner.next();
            if (category.hasDuplicateName(name)) {
                System.out.println("이미 존재하는 상품명입니다. 다시 입력해주세요.");
            } else {
                break;
            }
        }

        int price;
        while (true) {
            System.out.print("가격을 입력해주세요: ");
            price = scanner.nextInt();
            if (price < 0) {
                System.out.println("가격은 0 이상이어야 합니다. 다시 입력해주세요.");
            } else {
                break;
            }
        }

        System.out.print("상품 설명을 입력해주세요: ");
        String description = scanner.next();

        int stock;
        while (true) {
            System.out.print("재고수량을 입력해주세요: ");
            stock = scanner.nextInt();
            if (stock < 0) {
                System.out.println("재고수량은 0 이상이어야 합니다. 다시 입력해주세요.");
            } else {
                break;
            }
        }

        System.out.printf("%n%s | %,d원 | %s | 재고: %d개%n", name, price, description, stock);
        System.out.println("위 정보로 상품을 추가하시겠습니까?");
        System.out.println("1. 확인    2. 취소");
        System.out.print("\n번호를 입력하세요: ");

        int confirm = scanner.nextInt();
        if (confirm == 1) {
            category.addProduct(new Product(name, price, description, stock));
            System.out.println("상품이 성공적으로 추가되었습니다!");
        } else {
            System.out.println("상품 추가가 취소되었습니다.");
        }
    }

    // ── 상품 수정 ────────────────────────────────────────

    private void showEditProductMenu(Scanner scanner) {
        System.out.print("\n수정할 상품명을 입력해주세요: ");
        String name = scanner.next();

        Product target = findProductByName(name);
        if (target == null) {
            System.out.println("해당 상품을 찾을 수 없습니다.");
            return;
        }

        System.out.printf("현재 상품 정보: %s | %,d원 | %s | 재고: %d개%n",
                target.getName(),
                target.getPrice(),
                target.getDescription(),
                target.getStock()
                         );

        System.out.println("\n수정할 항목을 선택해주세요:");
        System.out.println("1. 가격");
        System.out.println("2. 설명");
        System.out.println("3. 재고수량");
        System.out.print("\n번호를 입력하세요: ");

        int input = scanner.nextInt();

        switch (input) {
            case 1 -> editPrice(scanner, target);
            case 2 -> editDescription(scanner, target);
            case 3 -> editStock(scanner, target);
            default -> System.out.println("올바른 번호를 입력해주세요. (1 ~ 3)");
        }
    }

    private void editPrice(Scanner scanner, Product product) {
        int before = product.getPrice();
        int newPrice;
        while (true) {
            System.out.printf("현재 가격: %,d원%n새로운 가격을 입력해주세요: ", before);
            newPrice = scanner.nextInt();
            if (newPrice < 0) {
                System.out.println("가격은 0 이상이어야 합니다. 다시 입력해주세요.");
            } else {
                break;
            }
        }
        product.setPrice(newPrice);
        System.out.printf("%s의 가격이 %,d원 → %,d원으로 수정되었습니다.%n",
                product.getName(), before, product.getPrice());
    }

    private void editDescription(Scanner scanner, Product product) {
        String before = product.getDescription();
        System.out.printf("현재 설명: %s%n새로운 설명을 입력해주세요: ", before);
        String newDescription = scanner.next();
        product.setDescription(newDescription);
        System.out.printf("%s의 설명이 \"%s\" → \"%s\"으로 수정되었습니다.%n",
                product.getName(), before, product.getDescription());
    }

    private void editStock(Scanner scanner, Product product) {
        int before = product.getStock();
        int newStock;
        while (true) {
            System.out.printf("현재 재고수량: %d개%n새로운 재고수량을 입력해주세요: ", before);
            newStock = scanner.nextInt();
            if (newStock < 0) {
                System.out.println("재고수량은 0 이상이어야 합니다. 다시 입력해주세요.");
            } else {
                break;
            }
        }
        product.setStock(newStock);
        System.out.printf("%s의 재고수량이 %d개 → %d개로 수정되었습니다.%n",
                product.getName(), before, product.getStock());
    }

    // ── 상품 삭제 ────────────────────────────────────────

    private void showDeleteProductMenu(Scanner scanner) {
        System.out.print("\n삭제할 상품명을 입력해주세요: ");
        String name = scanner.next();

        Product target = findProductByName(name);
        if (target == null) {
            System.out.println("해당 상품을 찾을 수 없습니다.");
            return;
        }

        System.out.printf("\n%s | %,d원 | %s | 재고: %d개%n",
                target.getName(),
                target.getPrice(),
                target.getDescription(),
                target.getStock()
                         );
        System.out.println("삭제하시겠습니까?");
        System.out.println("1. 확인    2. 취소");
        System.out.print("\n번호를 입력하세요: ");

        int confirm = scanner.nextInt();
        if (confirm == 1) {
            Category category = findCategoryByProduct(target);
            if (category != null) {
                category.removeProduct(target);
            }
            cart.removeItemByProduct(target);
            System.out.println("상품이 삭제되었습니다.");
        } else {
            System.out.println("삭제가 취소되었습니다.");
        }
    }
    // ── 전체 상품 현황 ───────────────────────────────────

    private void printAllProducts() {
        System.out.println("\n[ 전체 상품 현황 ]");

        for (Category category : categories) {
            System.out.println("\n▶ " + category.getName());

            List<Product> products = category.getProducts();
            if (products.isEmpty()) {
                System.out.println("  등록된 상품이 없습니다.");
            } else {
                for (int i = 0; i < products.size(); i++) {
                    Product product = products.get(i);
                    System.out.printf("  %d. %-15s | %,7d원 | %s | 재고: %d개%n",
                            i + 1,
                            product.getName(),
                            product.getPrice(),
                            product.getDescription(),
                            product.getStock()
                                     );
                }
            }
        }
        System.out.println("\n관리자 메뉴로 돌아갑니다.");
    }

    // ── 공통 검색 유틸 ───────────────────────────────────

    private Product findProductByName(String name) {
        for (Category category : categories) {
            Product found = category.findByName(name);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private Category findCategoryByProduct(Product product) {
        for (Category category : categories) {
            if (category.getProducts().contains(product)) {
                return category;
            }
        }
        return null;
    }

    // ── 카테고리 메뉴 ────────────────────────────────────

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

    // ── 장바구니 ─────────────────────────────────────────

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

    // ── 주문 ─────────────────────────────────────────────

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

    private void cancelOrder() {
        cart.clear();
        System.out.println("주문이 취소되었습니다.");
    }

    // ── 공통 유틸 ────────────────────────────────────────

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
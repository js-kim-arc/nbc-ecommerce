package src.CommerceSystem.domain;

import src.Product.domain.Product;

import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    List<Product> products;

    public CommerceSystem(List<Product> products) {
        this.products = products;
    }

    //main 기능
    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n[ 실시간 커머스 플랫폼 - 전자제품 ]");
            for (int i = 0; i < products.size(); i++) {
                Product product = products.get(i);
                System.out.printf("%d. %-15s | %,7d원 | %s%n",
                        i + 1,
                        product.getName(),
                        product.getPrice(),
                        product.getDescription()
                                 );
            }
            System.out.println("0. 종료           | 프로그램 종료");
            System.out.print("\n번호를 입력하세요: ");

            int input = scanner.nextInt();

            if (input == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                scanner.close();
                break;
            }

            if (input < 1 || input > products.size()) {
                System.out.println("올바른 번호를 입력해주세요. (0 ~ " + products.size() + ")");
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
}

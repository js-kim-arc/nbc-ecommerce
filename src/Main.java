package src;

import src.Product.domain.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();
        products.add(new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 50));
        products.add(new Product("iPhone 16", 1350000, "Apple의 최신 스마트폰", 30));
        products.add(new Product("MacBook Pro", 2400000, "M3 칩셋이 탑재된 노트북", 20));
        products.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 100));

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n[ 실시간 커머스 플랫폼 - 전자제품 ]");
            for (int i = 0; i < products.size(); i++) {
                Product product = products.get(i);
                //io 양식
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

        scanner.close();
    }
}
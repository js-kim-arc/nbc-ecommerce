package src;

import src.Admin.domain.Admin;
import src.Category.domain.Category;
import src.CommerceSystem.domain.CommerceSystem;
import src.Customer.domain.Customer;
import src.Product.domain.Product;

import java.util.ArrayList;
import java.util.List;


//생성만
public class Main {

    public static void main(String[] args) {

        // 고객
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("김철수", "kim@example.com", "GOLD"));
        customers.add(new Customer("이영희", "lee@example.com", "SILVER"));
        customers.add(new Customer("박민준", "park@example.com", ""));  // 등급 미지정

        // 전자제품
        List<Product> electronics = new ArrayList<>();
        electronics.add(new Product("Galaxy S24", 1200000, "최신 안드로이드 스마트폰", 50));
        electronics.add(new Product("iPhone 15", 1350000, "Apple의 최신 스마트폰", 30));
        electronics.add(new Product("MacBook Pro", 2400000, "M3 칩셋이 탑재된 노트북", 20));
        electronics.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 100));

        // 의류
        List<Product> clothing = new ArrayList<>();
        clothing.add(new Product("나이키 티셔츠", 45000, "드라이핏 반팔 티셔츠", 200));
        clothing.add(new Product("리바이스 청바지", 89000, "스트레이트 데님 팬츠", 150));
        clothing.add(new Product("노스페이스 패딩", 320000, "구스다운 롱 패딩", 80));

        // 식품
        List<Product> food = new ArrayList<>();
        food.add(new Product("제주 감귤", 15000, "제주도 직송 감귤 5kg", 300));
        food.add(new Product("한우 등심", 85000, "1등급 한우 등심 500g", 50));
        food.add(new Product("유기농 달걀", 8900, "무항생제 유기농 달걀 30구", 500));

        List<Category> categories = new ArrayList<>();
        categories.add(new Category("전자제품", electronics));
        categories.add(new Category("의류", clothing));
        categories.add(new Category("식품", food));

        //수동 테스트 결과 - 외부 주입 판단
        Admin admin = new Admin("admin123");

        CommerceSystem system = new CommerceSystem(categories, customers,admin);
        system.start();
    }
}
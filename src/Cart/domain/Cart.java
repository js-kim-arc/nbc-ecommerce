package src.Cart.domain;

import src.Product.domain.Product;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<CartItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Product product) {
        if (product.getStock() == 0) {
            //Exception 처리 - system.out.print로 대체
            System.out.println("재고가 없어 장바구니에 추가할 수 없습니다.");
            return;
        }

        for (CartItem item : items) {
            if (item.getProduct() == product) {
                item.addQuantity(1);
                //Exception 처리 - system.out.print로 대체
                System.out.println(product.getName() + "이(가) 장바구니에 추가되었습니다. (수량: " + item.getQuantity() + "개)");
                return;
            }
        }

        items.add(new CartItem(product, 1));
        System.out.println(product.getName() + "이(가) 장바구니에 추가되었습니다.");
    }

    public void removeItemByProduct(Product product) {
        items.removeIf(item -> item.getProduct() == product);
    }

    public List<CartItem> getItems() { return items; }

    public boolean isEmpty() { return items.isEmpty(); }

    public void clear() { items.clear(); }

    public int getTotalPrice() {
        int total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }
}

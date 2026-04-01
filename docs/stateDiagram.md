# 상태 전이 다이어그램 - 좀 복잡했던 CommerceSystem 부분만 (필요한 부분만) 
-> 더 복잡해지면 miro 작업 예정입니다!

> 대상 BC: CommerceSystem
> Mermaid stateDiagram-v2 문법 사용

---

## 1. 전체 메뉴 흐름 (Overview)

> 어떤 메뉴에서 어떤 메뉴로 이동하는지 큰 그림
```mermaid
stateDiagram-v2
    direction TB

    [*]            --> MAIN_MENU
    MAIN_MENU      --> CATEGORY_MENU : 카테고리 선택
    MAIN_MENU      --> CART_MENU     : 장바구니 확인
    MAIN_MENU      --> TERMINATED    : 종료
    CATEGORY_MENU  --> PRODUCT_DETAIL : 상품 선택
    CATEGORY_MENU  --> MAIN_MENU      : 뒤로가기
    PRODUCT_DETAIL --> CART_CONFIRM   : 장바구니 담기 확인
    CART_CONFIRM   --> CATEGORY_MENU  : 확인 / 취소
    CART_MENU      --> MAIN_MENU      : 주문 확정 / 메인으로
    TERMINATED     --> [*]
```

---

## 2. 메인 메뉴 입력 분기

> 메인 메뉴에서 어떤 번호를 눌렀을 때 어디로 가는지
```mermaid
stateDiagram-v2
    direction LR

    [*] --> MAIN_MENU

    MAIN_MENU --> CATEGORY_MENU : 1~3 입력\n카테고리 선택
    MAIN_MENU --> CART_MENU     : 4 입력 [장바구니 있음]\n장바구니 확인
    MAIN_MENU --> MAIN_MENU     : 5 입력 [장바구니 있음]\ncart.clear()
    MAIN_MENU --> MAIN_MENU     : 범위 밖 입력\n경고 메시지
    MAIN_MENU --> TERMINATED    : 0 입력\nscanner.close()

    note right of MAIN_MENU
        장바구니 없음 → 4·5번 미출력
        장바구니 있음 → 4·5번 출력
    end note
```

---

## 3. 카테고리 → 상품 탐색 흐름

> 카테고리 진입 후 상품을 선택하는 흐름
```mermaid
stateDiagram-v2
    direction TB

    [*] --> CATEGORY_MENU : 메인에서 카테고리 선택

    CATEGORY_MENU --> PRODUCT_DETAIL : 상품 번호 입력\n(1 ~ products.size())
    CATEGORY_MENU --> MAIN_MENU      : 0 입력 / 뒤로가기
    CATEGORY_MENU --> CATEGORY_MENU  : 범위 밖 입력 / 경고

    PRODUCT_DETAIL --> CART_CONFIRM  : 상품 상세 출력 후\n장바구니 추가 여부 확인

    note right of CATEGORY_MENU
        상품명·가격·설명·재고 목록 출력
    end note

    note right of PRODUCT_DETAIL
        선택 상품 상세 정보 출력
        장바구니 추가 여부 즉시 확인
    end note
```

---

## 4. 장바구니 담기 확인 흐름

> 상품 선택 후 장바구니에 담을지 결정하는 흐름
```mermaid
stateDiagram-v2
    direction LR

    [*] --> CART_CONFIRM : 상품 상세에서 진입

    CART_CONFIRM --> CATEGORY_MENU : 1 입력 (확인)\ncart.addItem(product)
    CART_CONFIRM --> CATEGORY_MENU : 2 입력 (취소)\n카테고리로 복귀

    note right of CART_CONFIRM
        재고 0 → 추가 불가, 경고 출력
        동일 상품 재담기 → 수량 +1
    end note
```

---

## 5. 주문 확정 흐름

> 장바구니 확인 후 주문을 확정하는 흐름
```mermaid
stateDiagram-v2
    direction TB

    [*] --> CART_MENU : 메인에서 4번 입력

    CART_MENU --> ORDER_CONFIRMED : 1 입력 (주문 확정)\nconfirmOrder()
    CART_MENU --> MAIN_MENU       : 2 입력 (메인으로)\n장바구니 유지

    ORDER_CONFIRMED --> MAIN_MENU : 완료 후 메인 복귀

    note right of CART_MENU
        장바구니 내역 출력
        getTotalPrice() 합산 출력
    end note

    note right of ORDER_CONFIRMED
        재고 검증 및 차감
        cart.clear()
        총 금액 출력
    end note
```
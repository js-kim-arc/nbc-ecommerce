# 도메인 모델 요약 - (모델링이 간단하니 md로 관리하겠습니다!)

---

<details>
<summary>Product</summary>

개별 상품 정보를 표현하고 관리하는 가장 기본적인 도메인 단위를 모델링한다.

### 설명
Product는 커머스 플랫폼에서 판매 가능한 하나의 상품을 표현하며,
상품명·가격·설명·재고수량이라는 속성을 하나의 객체로 응집시켜 일관성 있게 관리하는 책임을 가진다.

### 속성
- `name`        : 상품명
- `price`       : 가격 (단위: 원)
- `description` : 상품 설명
- `stock`       : 재고 수량

### 행위
- `Product(String name, int price, String description, int stock)` : 상품 생성
- `getName()`        : 상품명 반환
- `getPrice()`       : 가격 반환
- `getDescription()` : 설명 반환
- `getStock()`       : 재고 수량 반환
- `setStock(int stock)` : 재고 수량 변경 (주문 확정·관리자 수정 시 사용)
- `setPrice(int price)` : 가격 변경 (관리자 수정 시 사용)
- `setDescription(String description)` : 설명 변경 (관리자 수정 시 사용)

### 규칙
- 상품명은 비어 있으면 안 된다.
- 가격은 0 이상의 정수여야 한다.
- 재고 수량은 0 이상의 정수여야 한다.
- `setStock()`·`setPrice()`에 음수가 전달되면 변경을 무시하고 현재 값을 유지한다.
- Product는 자신이 속한 Category를 알지 못한다. (단방향 참조: Category → Product)

### 검증
- `name`이 `null` 또는 blank이면 생성할 수 없다.
- `price`가 음수이면 생성할 수 없다.
- `stock`이 음수이면 생성할 수 없다.
- `setStock()`·`setPrice()` 호출 시 전달값이 음수이면 변경하지 않는다.

</details>

---

<details>
<summary>Category</summary>

여러 Product를 하나의 주제로 묶어 관리하는 상품 분류 단위를 모델링한다.

### 설명
Category는 전자제품·식품처럼 의미 있는 기준으로 상품을 분류하고,
CommerceSystem이 상품을 카테고리 단위로 탐색할 수 있도록 돕는 관리 역할.

### 속성
- `name`     : 카테고리 이름
- `products` : 카테고리에 속한 상품 목록 (`List<Product>`)

### 행위
- `Category(String name, List<Product> products)` : 카테고리 생성
- `getName()`     : 카테고리 이름 반환
- `getProducts()` : 상품 목록 반환
- `addProduct(Product product)` : 상품 추가
- `hasDuplicateName(String name)` : 중복 상품명 여부 반환
- `findByName(String name)` : 상품명으로 상품 검색 (없으면 `null` 반환)

### 규칙
- 카테고리 이름은 비어 있으면 안 된다.
- 상품이 없는 카테고리도 생성 가능하다. (빈 리스트 허용)
- 동일 카테고리 내에서 상품명이 중복될 수 없다.
- Category는 자신이 속한 CommerceSystem을 알지 못한다. (단방향 참조: CommerceSystem → Category)

</details>

---

<details>
<summary>Customer</summary>

고객 정보를 표현하고 관리하는 도메인 단위를 모델링한다.

### 설명
Customer는 커머스 플랫폼에서 구매 활동을 하는 주체를 표현하며,
고객명·이메일·등급을 관리하는 책임을 가진다.

현 단계에서는 필드 정의 및 객체 생성까지만 구현하며,
고객 기반 기능 확장을 위한 기반 클래스로 활용된다.

### 속성
- `name`  : 고객명
- `email` : 이메일
- `grade` : 등급 (예: BRONZE, SILVER, GOLD)

### 행위
- `Customer(String name, String email, String grade)` : 고객 생성
- `getName()`  : 고객명 반환
- `getEmail()` : 이메일 반환
- `getGrade()` : 등급 반환

### 규칙
- 고객명과 이메일은 비어 있으면 안 된다.
- `grade`는 빈 문자열도 허용한다. (등급 미지정 고객 허용)
- Customer는 현재 다른 도메인 객체를 참조하지 않는다.

### 검증
- `name`이 `null` 또는 blank이면 생성할 수 없다.
- `email`이 `null` 또는 blank이면 생성할 수 없다.
- `grade`는 `null`이면 안 되지만 빈 문자열은 허용한다.

</details>

---

<details>
<summary>Cart</summary>

사용자가 선택한 상품을 주문 전까지 임시로 보관하는 장바구니 단위를 모델링한다.

### 속성
- `items` : 장바구니에 담긴 항목 목록 (`List<CartItem>`)

### 행위
- `Cart()` : 빈 장바구니 생성
- `addItem(Product product)` : 상품 추가 (재고 검증 선행, 중복 시 수량 합산)
- `removeItemByProduct(Product product)` : 특정 상품에 해당하는 항목 제거 (상품 삭제 시 연동)
- `getItems()` : 장바구니 항목 목록 반환
- `getTotalPrice()` : 장바구니 전체 총 금액 반환
- `isEmpty()` : 장바구니가 비어 있는지 여부 반환
- `clear()` : 장바구니 전체 초기화

### 규칙
- 재고가 0인 상품은 장바구니에 추가할 수 없다.
- 동일 상품이 이미 담겨 있으면 수량을 1 증가시킨다.
- 카테고리에서 삭제된 상품은 장바구니에서도 자동 제거된다.
- Cart는 CommerceSystem이 소유하고 관리한다.
- 총 금액은 각 CartItem의 `getTotalPrice()` 합산으로 계산한다.

</details>

---

<details>
<summary>CartItem</summary>

장바구니에 담긴 개별 항목을 표현하는 도메인 단위를 모델링

### 설명
CartItem은 어떤 상품을 몇 개 담았는지를 하나의 단위로 응집시켜,
장바구니 출력·금액 계산·재고 차감의 기반 데이터를 제공한다.

### 속성
- `product`  : 담긴 상품 (`Product`)
- `quantity` : 수량

### 행위
- `CartItem(Product product, int quantity)` : 장바구니 항목 생성
- `getProduct()`      : 상품 반환
- `getQuantity()`     : 수량 반환
- `addQuantity(int amount)` : 수량 증가 (중복 추가 시 호출)
- `getTotalPrice()`   : 항목 총 금액 반환 (`price × quantity`)

### 규칙
- `quantity`는 1 이상이어야 한다.
- 수량 증가 시 결과값이 0 이하가 되면 안 된다.
- CartItem은 담긴 Product를 알지만, Product는 CartItem을 알지 못한다. (단방향 참조: CartItem → Product)

### 검증
- `product`가 `null`이면 생성할 수 없다.
- `quantity`가 1 미만이면 생성할 수 없다.

</details>

---

<details>
<summary>Admin</summary>

관리자 인증 및 관리자 모드 진입을 담당하는 도메인 단위를 모델링한다.

### 설명
Admin은 관리자 인증 시도 횟수를 추적하고, 인증 성공·실패·잠금 상태를 스스로 관리하며,
일반 사용자 흐름과 관리자 흐름을 분리하는 역할을 수행한다.

### 속성
- `password`     : 관리자 비밀번호
- `failCount`    : 현재 인증 실패 횟수
- `MAX_FAIL`     : 최대 실패 허용 횟수 (상수, 기본값 3)

### 행위
- `Admin(String password)` : 관리자 생성 (비밀번호 설정)
- `authenticate(String input)` : 입력값과 비밀번호 비교 후 성공/실패 여부 반환
- `getFailCount()` : 현재 실패 횟수 반환
- `isLocked()` : 최대 실패 횟수 초과 여부 반환
- `resetFailCount()` : 실패 횟수 초기화 (메인 메뉴 복귀 시 호출)

### 규칙
- `password`는 비어 있으면 안 된다.
- 인증 실패 시 `failCount`를 1 증가시킨다.
- `failCount`가 `MAX_FAIL`에 도달하면 `isLocked() = true`를 반환한다.
- 잠금 상태에서 메인 메뉴로 복귀 후 `resetFailCount()`를 호출해 초기화한다.
- 빈 문자열 입력은 인증 실패로 처리한다.
- Admin은 CommerceSystem이 소유하고 관리한다.

### 검증
- `password`가 `null` 또는 blank이면 생성할 수 없다.
- `input`이 `null`이면 인증 실패로 처리한다.

</details>

---

<details>
<summary>CommerceSystem</summary>

커머스 플랫폼의 비즈니스 흐름 전체를 관리하는 클래스.

### 설명
CommerceSystem은 카테고리 목록을 소유하고, 사용자 입력을 처리하며,
출력과 분기 흐름을 책임지는 **비즈니스 로직의 중심 클래스**다.

### 속성
- `categories` : 관리 대상 카테고리 목록 (`List<Category>`)
- `customers`  : 관리 대상 고객 목록 (`List<Customer>`)
- `cart`       : 장바구니 (`Cart`)
- `admin`      : 관리자 인증 객체 (`Admin`)

### 행위
- `CommerceSystem(List<Category> categories, List<Customer> customers)` : 초기화
- `start()` : 메인 메뉴 출력 → 사용자 입력 → 분기 흐름 전체를 실행
- `confirmOrder()` : 장바구니 항목별 재고 검증 → 차감 → 장바구니 초기화
- `cancelOrder()` : 장바구니 전체 초기화 → 주문 취소 메시지 출력
- `showAdminLogin()` : 관리자 비밀번호 입력 → 인증 → 관리자 메뉴 진입 또는 복귀
- `showAddProductMenu()` : 카테고리 선택 → 상품 정보 입력 → 카테고리에 추가
- `showEditProductMenu()` : 상품명 검색 → 수정 항목 선택 → 값 변경
- `showDeleteProductMenu()` : 상품명 검색 → 삭제 확인 → 카테고리·장바구니에서 제거
- `printAllProducts()` : 전체 카테고리 순회 → 카테고리별 상품 목록 출력
- `findProductByName(String name)` : 전체 카테고리를 순회하며 상품명으로 상품 검색
- `findCategoryByProduct(Product product)` : 상품이 속한 카테고리 반환

### 규칙
- `List<Category>`는 생성자를 통해 외부에서 주입받는다.
- `start()` 메서드가 입력·출력·분기의 모든 흐름을 담당한다.
- 빈 리스트로 생성되어도 예외 없이 실행되어야 한다.
- `Scanner`·`Cart`·`Admin`은 CommerceSystem이 소유하고 관리한다.
- `confirmOrder()` 내부에서 각 CartItem의 재고를 재검증한다.
- 주문 시점에 재고가 부족한 상품은 주문에서 제외하고 경고 메시지를 출력한다.
- 주문 확정 후 `cart.clear()`를 호출해 장바구니를 초기화한다.
- `2. 메인으로 돌아가기` 선택 시 장바구니를 초기화하지 않고 메인 메뉴로 복귀한다.
- `5. 주문 취소` 선택 시 `cart.clear()`를 호출하고 취소 메시지를 출력한다.
- 장바구니가 비어 있는 상태에서 `5` 입력 시 경고 메시지를 출력하고 프로그램을 종료하지 않는다.
- 주문 취소 후 메인 메뉴에서 `[ 주문 관리 ]` 섹션이 출력되지 않는다.
- `6` 입력 시 `showAdminLogin()`을 호출해 관리자 인증 흐름으로 진입한다.
- 인증 3회 실패 시 `admin.resetFailCount()` 후 메인 메뉴로 복귀한다.

</details>

---

<details>
<summary>Main</summary>

프로그램의 시작 지점으로, CommerceSystem에 초기 데이터를 주입하고 실행을 위임한다.

### 설명
Main은 도메인 객체가 아니다.
이제는 순수한 **진입점** 역할만 수행한다.

### 행위
- `main(String[] args)` : 프로그램 진입점
  - `List<Category>` 초기화 및 상품 객체 추가
  - `CommerceSystem` 객체 생성 (카테고리·고객 목록 주입)
  - `system.start()` 호출

### 규칙
- Main은 비즈니스 로직을 갖지 않는다.
- 데이터 초기화와 `start()` 호출만 포함한다.

</details>

---

<details>
<summary>책임 분리 (애그리거트, BC 관리)</summary>

## Product
- 상품 하나를 표현하는 데이터를 하나의 단위로 응집시킨다.
- 자신의 속성 값을 외부에 제공한다.
- 출력 형식 결정, 사용자 입력 처리, 재고 차감 등의 로직은 담당하지 않는다.

---

## Category
- 연관된 상품들을 하나의 분류 단위로 묶어 소유한다.
- 카테고리 이름과 상품 목록을 외부에 제공한다.
- 상품 추가 시 중복 상품명 검증을 직접 책임진다.
- CommerceSystem이 직접 Product 리스트를 보유하지 않도록 책임을 분리한다.
---

## Customer
- 고객 한 명을 표현하는 데이터를 하나의 단위로 응집시킨다.
- 자신의 속성 값을 외부에 제공한다.

---

## Cart
- 장바구니 항목(`CartItem`)을 리스트로 소유하고 관리한다.
- 상품 추가 시 재고 검증을 선행한다.
- 동일 상품 중복 추가 시 수량을 합산하여 단일 항목으로 관리한다.
- 전체 총 금액 계산을 직접 책임진다.
- 항목 목록과 비어 있음 여부를 외부에 제공한다.
- 주문 완료·취소 시 전체 초기화 책임을 가진다.

---

## CartItem
- 담긴 상품과 수량을 하나의 단위로 응집시킨다.
- 항목 총 금액 계산을 자신이 직접 책임진다.
- 출력·주문·재고 차감에 필요한 데이터를 외부에 제공한다.

---
## Admin
- 관리자 비밀번호를 보유하고 인증 시도를 처리한다.
- 실패 횟수를 추적하고 잠금 여부를 외부에 제공한다.
- 인증 성공·실패·잠금 상태를 스스로 관리한다.
- 잠금 해제(초기화) 책임을 직접 가진다.

---

## CommerceSystem
- 카테고리 목록을 필드로 소유하고 관리한다.
- 다단계 메뉴 흐름을 제어한다.
- 사용자 입력을 받아 흐름을 분기한다.
- 주문 확정 시 재고 검증·차감·장바구니 초기화를 순서대로 처리한다.
- 재고 부족 상품은 주문에서 제외하고 정상 상품만 처리한다.
- 주문 취소 시 장바구니를 초기화하고 취소 메시지를 출력한다.
- 장바구니 상태(`isEmpty()`)에 따라 주문 관리 메뉴 노출 여부를 제어한다.
- 프로그램 종료를 제어한다.

---

## Main
- 초기 카테고리·상품·고객 데이터를 구성한다.
- CommerceSystem을 생성하고 실행을 위임한다.

</details>
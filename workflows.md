# 기본 과제입니다~!!
# Epic 1. 기본 상품 목록 출력 및 Product 클래스 설계

## Epic 목표
> Java 프로그램 실행 시 상품 목록이 출력되고, 사용자 입력에 따라 분기 처리가 가능한 최초 실행 가능한 커머스 프로그램을 완성한다.

## 배경
- OOP 학습의 시작점으로, 데이터와 로직을 하나의 클래스에 담는 절차적 방식에서 객체 단위로 사고를 전환하기 위한 기반이 필요하다.
- `Product` 객체가 상품 정보를 직접 보유하게 함으로써 "데이터는 객체가 책임진다"는 원칙을 체감한다.

## Epic 수준 완료 기준 (Definition of Done)
- [ ] 기능이 배포 환경에서 동작한다
- [ ] 연결된 스토리가 모두 Done 상태다
- [ ] 터미널에서 상품 목록이 출력되고, 0 입력 시 종료 메시지가 나타난다

---

# Story 1. Product 클래스 생성

## User Story
> As a **개발자**,  
> I want **상품 정보를 하나의 객체로 표현하는 Product 클래스를 설계하고**,  
> So that **상품명·가격·설명·재고수량을 일관된 방식으로 관리할 수 있다**.

## 설명
- 상품 데이터를 낱개 변수가 아닌 객체 단위로 묶어 관리하는 첫 번째 OOP 적용 단계
- 이후 List에 담아 반복 처리하기 위한 기반 클래스

## 완료 기준 (Acceptance Criteria)

- [ ] `Product` 클래스가 `상품명(name)`, `가격(price)`, `설명(description)`, `재고수량(stock)` 필드를 갖는다
- [ ] `new Product("Galaxy S24", 1200000, "최신 스마트폰", 50)` 형태로 객체 생성이 가능하다
- [ ] 필드 값을 읽을 수 있는 메서드가 존재한다 (이후 Step 4에서 접근 제한자로 강화 예정)


---

# Story 2. main 함수에서 상품 목록 출력 및 입력 분기 처리

## User Story
> As a **개발자**,  
> I want **main 함수에서 Product 객체 리스트를 생성하고 콘솔에 출력하며 사용자 입력을 받아 분기 처리하고**,  
> So that **프로그램이 실행되면 상품 목록을 보여주고 입력에 따라 반응하는 흐름을 구현할 수 있다**.

## 설명
- `List<Product>`에 상품 객체를 담고 반복문으로 순회하며 출력
- 입력값 `0`이면 종료 메시지 출력 후 프로그램 종료

## 완료 기준 (Acceptance Criteria)

- [ ] `List<Product> products = new ArrayList<>()`를 선언하고 4개 이상의 Product 객체를 추가한다
- [ ] 반복문으로 products를 순회하며 `번호 | 상품명 | 가격 | 설명` 형식으로 출력한다
- [ ] 사용자가 `0`을 입력하면 `"커머스 플랫폼을 종료합니다."` 메시지가 출력된다
- [ ] 엣지 케이스: 목록 번호 범위를 벗어난 입력 시 프로그램이 비정상 종료되지 않는다

---
---

# Epic 2. CommerceSystem 클래스로 비즈니스 로직 분리

## Epic 목표
> main 함수에 집중된 입력 처리·반복 로직을 `CommerceSystem` 클래스로 이전하여, main은 진입점 역할만 수행하도록 책임을 분리한다.

## 배경
- main 함수가 데이터 초기화·입력 처리·출력을 모두 담당하면 단일 책임 원칙(SRP)에 위배된다.
- `CommerceSystem`이 비즈니스 흐름을 소유함으로써 역할 분리를 체감한다.

## Epic 수준 완료 기준 (Definition of Done)
- [ ] 기능이 배포 환경에서 동작한다
- [ ] 연결된 스토리가 모두 Done 상태다
- [ ] main 함수는 객체 생성 + `start()` 호출만 포함하고, 나머지 로직은 CommerceSystem 내부에 존재한다

---

# Story 3. CommerceSystem 클래스 생성 및 로직 이전

## User Story
> As a **개발자**,  
> I want **CommerceSystem 클래스를 만들어 상품 리스트 관리와 사용자 입력 흐름을 start() 메서드 안으로 옮기고**,  
> So that **main 함수는 시작 진입점 역할만 수행하도록 책임을 분리할 수 있다**.

## 설명
- `List<Product>`를 CommerceSystem 필드로 이전
- 생성자를 통해 외부에서 초기 상품 목록을 주입받음
- 이전에 main에 있던 반복문·입력·분기 로직을 `start()` 메서드로 이전

## 완료 기준 (Acceptance Criteria)

- [ ] `CommerceSystem`은 `List<Product>` 필드를 갖고, 생성자 파라미터로 값을 주입받는다
- [ ] `start()` 메서드가 존재하며, 상품 출력 → 입력 → 분기 흐름 전체를 담당한다
- [ ] main 함수는 `new CommerceSystem(products)` 생성 후 `system.start()` 호출만 포함한다
- [ ] 엣지 케이스: 빈 리스트로 CommerceSystem을 생성해도 예외 없이 실행된다


---
---

# Epic 3. Category / Customer 클래스 기반 도메인 확장

## Epic 목표
> 카테고리별 상품 분류와 고객 정보 관리를 독립 클래스로 구현하여, 다단계 메뉴(메인 → 카테고리 → 상품 상세) 흐름을 완성한다.

## 배경
- 실제 커머스 도메인에서 상품은 카테고리에 속하고, 고객은 별도의 속성을 가진다.
- `CommerceSystem`이 `List<Product>`를 직접 보유하는 것은 낮은 응집도 설계이며, `Category`가 상품 컬렉션을 소유하는 것이 도메인 모델에 적합하다.

## Epic 수준 완료 기준 (Definition of Done)
- [ ] 기능이 배포 환경에서 동작한다
- [ ] 연결된 스토리가 모두 Done 상태다
- [ ] 터미널에서 메인 메뉴 → 카테고리 선택 → 상품 선택 → 상품 상세 출력 흐름이 동작한다
- [ ] Customer 객체가 생성 가능하고 필드를 보유한다

---

# Story 4. Category 클래스 생성 및 CommerceSystem 리스트 책임 이전

## User Story
> As a **개발자**,  
> I want **Category 클래스가 Product 리스트를 소유하고 카테고리 이름을 반환하도록 구현하며**,  
> So that **CommerceSystem은 Category 단위로 상품을 관리하여 역할 분리가 명확해진다**.

## 설명
- `CommerceSystem`의 `List<Product>`를 `List<Category>`로 교체
- 각 Category는 이름과 하위 Product 리스트를 보유
- 전자제품·의류·식품 3개 카테고리 이상 구성

## 완료 기준 (Acceptance Criteria)

- [ ] `Category`는 `카테고리 이름(name)` 필드와 `List<Product>` 필드를 갖는다
- [ ] 카테고리 이름을 반환하는 메서드가 존재한다
- [ ] `CommerceSystem`은 `List<Product>` 대신 `List<Category>`를 보유한다
- [ ] 메인 메뉴에서 카테고리 목록이 출력되고, 카테고리 선택 시 해당 카테고리의 상품 목록이 출력된다
- [ ] 상품 선택 시 `상품명 | 가격 | 설명 | 재고` 형식의 상세 정보가 출력된다
- [ ] 상품 목록에서 `0` 입력 시 메인 메뉴로 돌아간다
- [ ] 엣지 케이스: 상품이 없는 카테고리를 선택해도 예외 없이 빈 목록이 출력된다

---

# Story 5. Customer 클래스 생성

## User Story
> As a **개발자**,  
> I want **고객 정보를 표현하는 Customer 클래스를 설계하고**,  
> So that **고객명·이메일·등급 데이터를 객체 단위로 관리할 수 있다**.

## 설명
- 향후 주문·할인 로직 등 고객 기반 기능 확장을 위한 도메인 클래스 기반 마련
- 이번 스텝에서는 필드 정의 및 객체 생성 가능 여부 확인까지 범위로 한정

## 완료 기준 (Acceptance Criteria)

- [ ] `Customer`는 `고객명(name)`, `이메일(email)`, `등급(grade)` 필드를 갖는다
- [ ] 생성자를 통해 세 필드를 초기화할 수 있다
- [ ] 필드 값을 반환하는 메서드가 존재한다
- [ ] 엣지 케이스: `grade`에 빈 문자열이 입력되어도 객체 생성이 가능하다


---
---

# Epic 4. 캡슐화 적용

## Epic 목표
> 모든 도메인 클래스의 필드를 `private`으로 제한하고 Getter/Setter를 통해서만 접근하도록 강제하여, 캡슐화 원칙이 적용된 구조를 완성한다.

## 배경
- 현재 필드에 직접 접근하는 방식은 객체 내부 상태를 외부에서 임의로 변경할 수 있어 데이터 무결성을 보장하기 어렵다.
- `private` 필드 + 접근자 메서드 패턴을 통해 정보 은닉의 의미와 효과를 직접 체감한다.

## Epic 수준 완료 기준 (Definition of Done)
- [ ] 기능이 배포 환경에서 동작한다
- [ ] 연결된 스토리가 모두 Done 상태다
- [ ] 4개 클래스(`Product`, `Category`, `Customer`, `CommerceSystem`) 모두 필드가 `private`으로 선언된다
- [ ] 외부에서 필드에 직접 접근하는 코드가 전부 Getter/Setter 호출로 교체된다

---

# Story 6. 전 클래스 캡슐화 적용 (private 필드 + Getter/Setter)

## User Story
> As a **개발자**,  
> I want **Product·Category·Customer·CommerceSystem 클래스의 필드를 private으로 변경하고 Getter/Setter로 접근하도록 리팩토링하고**,  
> So that **객체 내부 상태를 외부에서 직접 수정하지 못하게 보호하고 캡슐화 원칙을 코드에 적용할 수 있다**.

## 설명
- 기존 코드에서 `product.name` 같은 직접 접근 방식을 `product.getName()`으로 전환
- Setter는 유효성 검증 추가 가능성을 고려하여 선언 (현 단계에서는 단순 할당도 무방)

## 완료 기준 (Acceptance Criteria)

- [ ] `Product`의 모든 필드가 `private`이고, `getName()`, `getPrice()`, `getDescription()`, `getStock()` 메서드가 존재한다
- [ ] `Category`의 모든 필드가 `private`이고, `getCategoryName()`, `getProducts()` 메서드가 존재한다
- [ ] `Customer`의 모든 필드가 `private`이고, `getName()`, `getEmail()`, `getGrade()` 메서드가 존재한다
- [ ] `CommerceSystem`의 필드가 `private`이고, 외부 접근이 필요한 경우 Getter/Setter를 통해 처리한다
- [ ] 리팩토링 후에도 터미널 출력 결과가 Epic 3과 동일하게 동작한다
- [ ] 엣지 케이스: `setStock()`에 음수 값이 전달되어도 프로그램이 비정상 종료되지 않는다


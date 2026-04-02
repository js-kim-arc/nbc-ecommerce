# 🛒 실시간 커머스 플랫폼
---

## 주요 기능

- 카테고리별 상품 목록 조회 (전자제품 · 의류 · 식품)
- 상품 상세 정보 확인 및 장바구니 담기
- 장바구니 내역 확인 및 총 금액 계산
- 주문 확정 시 재고 자동 차감
- 주문 취소 및 장바구니 초기화

---

## 패키지 구조

```
nbc-ecommerce/
├── docs/
│   ├── stateDiagram.md          # 상태 전이 다이어그램
│   └── domain-modeling.md       # 도메인 모델 문서
│
└── src/
    ├── Cart/
    │   └── domain/
    │       ├── Cart.java         # 장바구니 (CartItem 리스트 관리, 총 금액 계산)
    │       └── CartItem.java     # 장바구니 항목 (상품 참조, 수량, 금액 계산)
    │
    ├── Category/
    │   └── domain/
    │       └── Category.java     # 카테고리 (Product 리스트 소유)
    │
    ├── CommerceSystem/
    │   └── domain/
    │       └── CommerceSystem.java  # 비즈니스 흐름 제어 (메뉴 · 입력 · 주문 처리)
    │
    ├── Customer/
    │   └── domain/
    │       └── Customer.java     # 고객 (이름 · 이메일 · 등급)
    │
    ├── Product/
    │   └── domain/
    │       └── Product.java      # 상품 (이름 · 가격 · 설명 · 재고)
    │
    └── Main.java                 # 진입점 (데이터 초기화 · CommerceSystem 실행 위임)
```



---

## 실행 흐름

```
프로그램 시작
  └── 메인 메뉴 출력
        ├── 카테고리 선택 → 상품 목록 → 상품 선택 → 장바구니 담기
        ├── 장바구니 확인 (4번) → 주문 확정 → 재고 차감 → 장바구니 초기화
        ├── 주문 취소 (5번) → 장바구니 초기화
        └── 종료 (0번)
```

---

## 설계 원칙

| 원칙 | 적용 내용 |
|---|---|
| **SRP** | 출력은 CommerceSystem, 데이터는 각 도메인 객체가 담당 |
| **캡슐화** | 모든 필드 `private`, getter/setter를 통한 접근 |
| **단방향 참조** | `CommerceSystem → Category → Product` 계층 구조 유지 |
| **책임 분리** | Cart가 재고 검증, CartItem이 금액 계산을 각자 책임 |

---

## 기술 스택

- **Language:** Java
- **IDE:** IntelliJ IDEA
- **VCS:** Git / GitHub

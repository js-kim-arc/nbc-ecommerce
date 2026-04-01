##  CommerceSystem — 메뉴 흐름 상태
```mermaid
stateDiagram-v2
    direction TB    

    %% ── 진입 ──────────────────────────────────────────
    [*] --> MAIN_MENU : start()

    %% ── 메인 메뉴 ─────────────────────────────────────
    MAIN_MENU --> CATEGORY_MENU : 카테고리 번호 입력
    MAIN_MENU --> CART_MENU     : 4 입력 [장바구니 있음]
    MAIN_MENU --> MAIN_MENU     : 5 입력 [장바구니 있음] / cart.clear()
    MAIN_MENU --> MAIN_MENU     : 범위 밖 입력
    MAIN_MENU --> TERMINATED    : 0 입력

    %% ── 카테고리 메뉴 ─────────────────────────────────
    CATEGORY_MENU --> PRODUCT_DETAIL : 상품 번호 입력
    CATEGORY_MENU --> MAIN_MENU      : 0 입력 (뒤로가기)
    CATEGORY_MENU --> CATEGORY_MENU  : 범위 밖 입력

    %% ── 상품 상세 / 장바구니 담기 ────────────────────
    PRODUCT_DETAIL --> CART_CONFIRM : 장바구니 추가 확인 메뉴 진입
    CART_CONFIRM --> CATEGORY_MENU  : 1 입력 (확인) / cart.addItem()
    CART_CONFIRM --> CATEGORY_MENU  : 2 입력 (취소)

    %% ── 장바구니 / 주문 ───────────────────────────────
    CART_MENU --> MAIN_MENU : 1 입력 (주문 확정) / confirmOrder()
    CART_MENU --> MAIN_MENU : 2 입력 (메인으로)

    %% ── 종료 ──────────────────────────────────────────
    TERMINATED --> [*]

    %% ── 노트 ──────────────────────────────────────────
    note right of MAIN_MENU
        장바구니 비어 있음 → 주문 관리 미출력
        장바구니 있음     → 주문 관리 출력
    end note

    note right of CART_MENU
        장바구니 내역 및 총 금액 출력
    end note

    note right of TERMINATED
        scanner.close() 후 프로그램 종료
    end note
```
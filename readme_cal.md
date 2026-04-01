# Calculator 프로젝트 소스 분석 가이드

이 문서는 본 저장소의 Java 소스 구조를 이해하고, 효율적으로 읽는 순서와 각 파일의 역할을 정리한 것이다.

---

## 1. 프로젝트 한눈에 보기

| 구분 | 설명 |
|------|------|
| **빌드** | Maven (`pom.xml`), Java 11 |
| **UI** | Java Swing (`JFrame`, 절대 좌표 배치) |
| **설정** | `src/main/resources/application.yaml` — 테마(색상) 목록 |
| **테스트** | JUnit 5 — `CalculatorUI#calculate`만 검증 |

데이터 흐름 요약:

```text
application.yaml  →  ThemeLoader / ThemeList / Theme  →  CalculatorUI.applyTheme()
App.main            →  CalculatorUI (창 + 버튼 + 이벤트)
```

---

## 2. 권장 분석 순서 (파일별)

처음부터 `CalculatorUI`만 읽으면 분량이 크므로, **의존 방향(바깥 → 안)** 또는 **데이터 정의 → UI** 순으로 읽는 것을 권장한다.

### 2.1 1단계: 진입점과 자원

1. **`App.java`**  
   - `main`에서 `new CalculatorUI()`만 호출한다.  
   - “프로그램이 어디서 시작하는가”만 확인하면 된다.

2. **`src/main/resources/application.yaml`**  
   - `themes` 배열: 각 항목이 한 테마(Light, Dark 등).  
   - 필드 이름이 `Theme.java`의 프로퍼티와 대응한다.  
   - 색은 **6자리 16진수 `RRGGBB`** (앞에 `#` 없음).

### 2.2 2단계: 테마 도메인 (YAML ↔ Java)

3. **`theme/properties/Theme.java`**  
   - 테마 한 벌의 색 필드(이름, 배경, 글자색, 숫자/연산자/`=` 버튼 색 등).  
   - Jackson이 YAML과 매핑하는 **POJO**로 이해하면 된다.

4. **`theme/properties/ThemeList.java`**  
   - YAML 최상위 `themes:` 리스트를 담는 래퍼.  
   - `getThemesAsMap()`: 테마 **이름 → Theme** 맵으로 바꿔 UI에서 빠르게 조회한다.

5. **`theme/ThemeLoader.java`**  
   - `ObjectMapper` + `YAMLFactory`로 `application.yaml`을 읽는다.  
   - **주의:** 경로가 `"src/main/resources/application.yaml"` **파일 상대 경로**이므로, 실행 시 **현재 작업 디렉터리가 프로젝트 루트**일 때만 동작하기 쉽다. 실패 시 빈 맵.

6. **`util/ColorUtil.java`**  
   - `Theme`의 문자열 색을 `java.awt.Color`로 변환 (`hex2Color`).  
   - 유틸 클래스 패턴( private 생성자 ).

### 2.3 3단계: UI·동작의 핵심

7. **`ui/CalculatorUI.java`** (가장 큼)  
   읽을 때 권장 순서:

   - **필드·상수:** 창 크기, `DOUBLE_OR_NUMBER_REGEX`, 상태 변수 `typedValue`, `selectedOperator`, `go`, `addToDisplay` 의미 파악.  
   - **생성자:** `ThemeLoader.loadThemes()` → `initInputScreen` → `initButtons` → `initCalculatorTypeSelector` → `initThemeSelector` 순서.  
   - **`calculate`:** 사칙연산·나머지·거듭제곱 — 단위 테스트가 이 메서드를 직접 호출한다.  
   - **`initCalculatorTypeSelector`:** Standard / Scientific 에 따른 창 크기·과학 버튼 표시.  
   - **`initThemeSelector` / `applyTheme`:** 콤보에서 테마 선택 시 전체 색 적용.  
   - **`initButtons`:** 숫자/연산자별 `ActionListener` — 패턴이 반복되므로 **한 종류(예: 숫자 하나, 연산자 하나)**만 따라가도 나머지는 동일 구조임을 알 수 있다.

### 2.4 4단계: 테스트

8. **`CalculatorUITest.java`**  
   - `@ParameterizedTest` + `@CsvSource`로 `calculate`의 입력/출력만 검증.  
   - GUI 클릭 시뮬레이션은 없음.  
   - `@BeforeEach`마다 `new CalculatorUI()` 하므로 **창이 여러 번 뜰 수 있음** — IDE/CI에서 헤드리스 이슈가 있으면 JVM 옵션(`java.awt.headless` 등)을 검토.

---

## 3. 분석 방법 제안

- **구조 파악:** `readme_cal.md`의 순서대로 파일을 열고, 각 클래스 상단 **Javadoc**을 먼저 읽는다.  
- **데이터 흐름:** `application.yaml` 한 블록을 골라 `Theme` 필드와 `applyTheme`에서 어디에 쓰이는지 대응해 본다.  
- **계산 로직:** `calculate` → 각 연산자 버튼 리스너에서 `typedValue` / `go` / `addToDisplay`가 어떻게 바뀌는지 추적한다.  
- **레이아웃:** 생성자의 `columns` / `rows` 배열과 `setBounds` 좌표를 표로 적어 보면 버튼 격자가 이해되기 쉽다.  
- **도구:** IDE에서 “Find usages”로 `ThemeLoader`, `hex2Color`, `calculate` 호출 위치를 찾으면 연결 관계가 한 번에 보인다.

---

## 4. 관련 파일(참고)

| 파일 | 용도 |
|------|------|
| `pom.xml` | 의존성(Jackson YAML, JUnit 등), `exec-maven-plugin`으로 실행 |
| `README.md` | 프로젝트 원본 설명(있다면) |

---

## 5. 문서·주석 관련

- 소스 파일에는 **클래스·핵심 메서드·상태 필드** 위주로 Javadoc/블록 주석을 추가해 두었다.  
- `CalculatorUI`는 버튼이 많아 동일 패턴의 리스너마다 줄 단위 주석을 넣지 않고, **클래스·`initButtons` 설명**으로 묶었다. 세부 동작은 해당 리스너 블록을 읽으면 된다.

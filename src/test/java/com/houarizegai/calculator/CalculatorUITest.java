package com.houarizegai.calculator;

import com.houarizegai.calculator.ui.CalculatorUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * {@link CalculatorUI#calculate(double, double, char)}의 산술 결과를 검증하는 단위 테스트.
 * <p>
 * GUI 이벤트는 다루지 않고, 공개된 계산 메서드만 파라미터화 테스트로 확인한다.
 * {@link org.junit.jupiter.api.BeforeEach}마다 새 {@link CalculatorUI}를 만들므로
 * 테스트 실행 시 Swing 창이 반복해서 뜰 수 있다(헤드리스 환경에서는 설정이 필요할 수 있음).
 * </p>
 */
class CalculatorUITest {

    private CalculatorUI calculatorUI;

    @BeforeEach
    void setUp() {
        calculatorUI = new CalculatorUI();
    }

    /**
     * CSV 한 행: firstNumber, secondNumber, operator 문자, expectedResult
     * 연산자는 {@link CalculatorUI#calculate}의 {@code switch}에 정의된 것만 유효.
     */
    @ParameterizedTest
    @CsvSource({"3,5,+,8", "2,8,-,-6", "44.5,10,*,445", "320,5,/,64", "3,5,%,3", "5,3,^,125"})
    void testCalculation(double firstNumber, double secondNumber, char operator, double expectedResult) {
        assertEquals(expectedResult, calculatorUI.calculate(firstNumber, secondNumber, operator));
    }
}

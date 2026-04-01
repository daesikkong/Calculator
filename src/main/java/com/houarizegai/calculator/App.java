package com.houarizegai.calculator;

import com.houarizegai.calculator.ui.CalculatorUI;

/**
 * 애플리케이션 진입점(Entry Point).
 * <p>
 * {@code main}은 Swing 기반 계산기 UI({@link CalculatorUI})를 생성만 하며,
 * 별도의 인자 처리나 설정 로딩은 하지 않는다.
 * </p>
 */
public class App {

    /**
     * 프로그램 시작: 계산기 창을 띄운다.
     *
     * @param args 명령줄 인자(현재 코드에서는 사용하지 않음)
     */
    public static void main(String[] args) {
        new CalculatorUI();
    }
}

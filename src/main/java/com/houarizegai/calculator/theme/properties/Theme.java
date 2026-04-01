package com.houarizegai.calculator.theme.properties;

/**
 * 계산기 UI에 적용할 색상 테마 한 세트를 담는 데이터 객체(POJO).
 * <p>
 * YAML의 {@code themes} 항목 한 블록과 1:1로 매핑되며, Jackson이 setter 또는 필드로 바인딩한다.
 * 색 값은 모두 6자리 16진 문자열({@code RRGGBB})이며, {@link com.houarizegai.calculator.util.ColorUtil#hex2Color(String)}로
 * {@link java.awt.Color}로 변환해 Swing 컴포넌트에 적용한다.
 * </p>
 */
public class Theme {

    /** 테마 식별 이름(콤보 박스 항목 및 맵의 키로 사용) */
    private String name;
    /** 창 배경, 콤보/입력란 배경 등 앱 전반 배경색 */
    private String applicationBackground;
    /** 숫자·연산자 버튼 글자색, 콤보 글자색 등 */
    private String textColor;
    /** '=' 버튼 전용 글자색(다른 버튼과 구분) */
    private String btnEqualTextColor;
    /** C, 백스페이스, %, 사칙연산, 과학 연산 등 '연산자 계열' 버튼 배경 */
    private String operatorBackground;
    /** 0~9, 소수점 등 숫자 버튼 배경 */
    private String numbersBackground;
    /** '=' 버튼 배경색 */
    private String btnEqualBackground;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getApplicationBackground() {
        return applicationBackground;
    }

    public void setApplicationBackground(String applicationBackground) {
        this.applicationBackground = applicationBackground;
    }

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public String getBtnEqualTextColor() {
        return btnEqualTextColor;
    }

    public void setBtnEqualTextColor(String btnEqualTextColor) {
        this.btnEqualTextColor = btnEqualTextColor;
    }

    public String getOperatorBackground() {
        return operatorBackground;
    }

    public void setOperatorBackground(String operatorBackground) {
        this.operatorBackground = operatorBackground;
    }

    public String getNumbersBackground() {
        return numbersBackground;
    }

    public void setNumbersBackground(String numbersBackground) {
        this.numbersBackground = numbersBackground;
    }

    public String getBtnEqualBackground() {
        return btnEqualBackground;
    }

    public void setBtnEqualBackground(String btnEqualBackground) {
        this.btnEqualBackground = btnEqualBackground;
    }
}

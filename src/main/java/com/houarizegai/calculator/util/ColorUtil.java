package com.houarizegai.calculator.util;

import java.awt.*;
import java.util.Optional;

/**
 * UI에서 사용하는 색 문자열(16진 RGB)을 {@link Color}로 바꾸는 유틸리티.
 * <p>
 * 인스턴스 생성 없이 static 메서드만 제공한다.
 * </p>
 */
public class ColorUtil {

    /**
     * 유틸리티 클래스이므로 외부에서 인스턴스화하지 못하게 막는다.
     */
    private ColorUtil() {
        throw new AssertionError("Constructor is not allowed");
    }

    /**
     * 6자리 16진 문자열(예: {@code ffffff}, {@code 0067c0})을 RGB {@link Color}로 변환한다.
     * <ul>
     *   <li>형식: {@code RRGGBB} (앞 2자리=Red, 중간=Green, 끝=Blue), 각 00~ff</li>
     *   <li>{@code null}이면 {@code null} 반환</li>
     *   <li>길이가 6이 아니면 {@link String#substring}에서 예외가 날 수 있음(호출부에서 유효한 데이터 전제)</li>
     * </ul>
     *
     * @param colorHex 6자리 16진 RGB 문자열(접두 {@code #} 없음)
     * @return 변환된 색, 인자가 null이면 null
     */
    public static Color hex2Color(String colorHex) {
        return Optional.ofNullable(colorHex)
                .map(hex -> new Color(
                        Integer.valueOf(colorHex.substring(0, 2), 16),
                        Integer.valueOf(colorHex.substring(2, 4), 16),
                        Integer.valueOf(colorHex.substring(4, 6), 16)))
                .orElse(null);
    }
}

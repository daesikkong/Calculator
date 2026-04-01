package com.houarizegai.calculator.theme.properties;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * YAML 최상위 구조와 매핑되는 래퍼: {@code themes:} 아래 리스트를 담는다.
 * <p>
 * {@link ThemeLoader}가 {@code application.yaml} 전체를 이 타입으로 읽은 뒤,
 * UI에서 이름으로 빠르게 찾기 위해 {@link #getThemesAsMap()}으로 맵으로 변환한다.
 * </p>
 */
public class ThemeList {
    /** YAML의 {@code themes} 배열에 해당하는 목록 */
    private List<Theme> themes;

    public List<Theme> getThemes() {
        return themes;
    }

    public void setThemes(List<Theme> themes) {
        this.themes = themes;
    }

    /**
     * 각 {@link Theme#getName()}을 키로 하는 맵을 만든다(이름 중복 시 예외 가능).
     *
     * @return 테마 이름 → {@link Theme}
     */
    public Map<String, Theme> getThemesAsMap() {
        return themes.stream().collect(Collectors.toMap(Theme::getName, Function.identity()));
    }
}

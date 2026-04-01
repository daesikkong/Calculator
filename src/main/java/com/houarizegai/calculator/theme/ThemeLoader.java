package com.houarizegai.calculator.theme;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.houarizegai.calculator.theme.properties.Theme;
import com.houarizegai.calculator.theme.properties.ThemeList;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/**
 * {@code application.yaml}에서 테마 목록을 읽어 {@link Theme} 맵으로 제공한다.
 * <p>
 * Jackson YAML({@link YAMLFactory})으로 역직렬화하며, 실패 시 빈 맵을 반환한다.
 * 실행 시 작업 디렉터리가 프로젝트 루트일 때 상대 경로
 * {@code src/main/resources/application.yaml}이 유효하다(JAR 실행 시에는 classpath 리소스 로딩으로 바꾸는 편이 안전함).
 * </p>
 */
public class ThemeLoader {

    /** 유틸리티 클래스: 인스턴스화 금지 */
    private ThemeLoader() {
        throw new AssertionError("Constructor is not allowed");
    }

    /**
     * YAML 파일을 읽어 테마 이름 → {@link Theme} 객체로 매핑한다.
     *
     * @return 테마 맵; 파일이 없거나 파싱 오류 시 {@link Collections#emptyMap()}
     */
    public static Map<String, Theme> loadThemes() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.findAndRegisterModules();
        try {
            ThemeList themeList = mapper.readValue(new File("src/main/resources/application.yaml"), ThemeList.class);
            return themeList.getThemesAsMap();
        } catch (IOException e) {
            return Collections.emptyMap();
        }
    }
}

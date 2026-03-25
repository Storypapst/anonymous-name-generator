package com.dreambau.nickname.language;

import com.dreambau.nickname.model.LanguageData;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class LanguageRegistry {

    private final Map<String, LanguageData> languages = new LinkedHashMap<>();

    public LanguageRegistry() {
        register(GermanData.get());
        register(EnglishData.get());
        register(FrenchData.get());
        register(SpanishData.get());
        register(RussianData.get());
        register(UkrainianData.get());
    }

    private void register(LanguageData data) {
        languages.put(data.code(), data);
    }

    public LanguageData get(String code) {
        return languages.get(code);
    }

    public List<LanguageData> all() {
        return List.copyOf(languages.values());
    }
}

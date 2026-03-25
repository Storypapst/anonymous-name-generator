package com.dreambau.nickname.controller;

import com.dreambau.nickname.language.LanguageRegistry;
import com.dreambau.nickname.model.Nickname;
import com.dreambau.nickname.service.NicknameGenerator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class NicknameController {

    private final NicknameGenerator generator;
    private final LanguageRegistry registry;

    public NicknameController(NicknameGenerator generator, LanguageRegistry registry) {
        this.generator = generator;
        this.registry = registry;
    }

    @GetMapping("/generate")
    public ResponseEntity<?> generate(
            @RequestParam String lang,
            @RequestParam(required = false, defaultValue = "") String history) {
        try {
            Set<String> historySet = new LinkedHashSet<>();
            if (!history.isBlank()) {
                historySet.addAll(Arrays.asList(history.split("\\|")));
            }
            Nickname nickname = generator.generate(lang, historySet);
            return ResponseEntity.ok(nickname);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/languages")
    public List<Map<String, String>> languages() {
        return registry.all().stream()
                .map(l -> Map.of("code", l.code(), "label", l.label()))
                .toList();
    }
}

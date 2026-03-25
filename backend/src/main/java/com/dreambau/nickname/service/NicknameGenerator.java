package com.dreambau.nickname.service;

import com.dreambau.nickname.language.LanguageRegistry;
import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;
import com.dreambau.nickname.model.Nickname;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class NicknameGenerator {

    private final LanguageRegistry registry;

    public NicknameGenerator(LanguageRegistry registry) {
        this.registry = registry;
    }

    public Nickname generate(String langCode, Set<String> history) {
        LanguageData lang = registry.get(langCode);
        if (lang == null) {
            throw new IllegalArgumentException("Unknown language: " + langCode);
        }

        for (int attempt = 0; attempt < 20; attempt++) {
            Nickname nick = buildRandom(lang);
            if (!history.contains(nick.displayName())) {
                return nick;
            }
        }
        // Fallback after 20 attempts (pool nearly exhausted)
        return buildRandom(lang);
    }

    private Nickname buildRandom(LanguageData lang) {
        GrammarGroup group = pickRandom(lang.groups());
        String adjective = pickRandom(group.adjectives());
        Animal animal = pickRandom(group.animals());
        String name = pickRandom(lang.names());
        String displayName = adjective + " " + animal.name() + " " + name;
        return new Nickname(adjective, animal.name(), name, animal.icon(), displayName, lang.code());
    }

    private <T> T pickRandom(List<T> list) {
        return list.get(ThreadLocalRandom.current().nextInt(list.size()));
    }
}

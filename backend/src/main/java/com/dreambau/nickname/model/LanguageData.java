package com.dreambau.nickname.model;

import java.util.List;

public record LanguageData(String code, String label, List<GrammarGroup> groups, List<String> names) {}

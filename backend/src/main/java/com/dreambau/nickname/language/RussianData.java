package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;

import java.util.List;

public final class RussianData {

    private RussianData() {}

    public static LanguageData get() {
        return new LanguageData("ru", "Русский", List.of(
            new GrammarGroup("feminine", FEMININE_ADJECTIVES, FEMININE_ANIMALS),
            new GrammarGroup("masculine", MASCULINE_ADJECTIVES, MASCULINE_ANIMALS)
        ), NAMES);
    }

    private static final List<String> FEMININE_ADJECTIVES = List.of(
        "спокойная", "нежная", "добрая", "тёплая", "тихая",
        "расслабленная", "внимательная", "ласковая", "любопытная", "открытая",
        "свободная", "терпеливая", "честная", "заботливая", "бережная",
        "драгоценная", "мирная", "верная", "милая", "любящая",
        "чуткая", "сострадательная", "отзывчивая", "кроткая", "искренняя",
        "прощающая"
    );

    private static final List<String> MASCULINE_ADJECTIVES = List.of(
        "спокойный", "нежный", "добрый", "тёплый", "тихий",
        "расслабленный", "внимательный", "ласковый", "любопытный", "открытый",
        "свободный", "терпеливый", "честный", "заботливый", "бережный",
        "драгоценный", "мирный", "верный", "милый", "любящий",
        "чуткий", "сострадательный", "отзывчивый", "кроткий", "искренний",
        "прощающий"
    );

    private static final List<Animal> FEMININE_ANIMALS = List.of(
        new Animal("Сова", "anon_animal=owl.svg"),
        new Animal("Кошка", "anon_animal=cat.svg"),
        new Animal("Стрекоза", "anon_animal=dragonfly.svg"),
        new Animal("Пчела", "anon_animal=bee.svg"),
        new Animal("Бабочка", "anon_animal=butterfly.svg"),
        new Animal("Черепаха", "anon_animal=turtle.svg"),
        new Animal("Выдра", "anon_animal=otter.svg"),
        new Animal("Мышь", "anon_animal=mouse.svg"),
        new Animal("Белка", "anon_animal=squirrel.svg"),
        new Animal("Антилопа", "anon_animal=antelope.svg"),
        new Animal("Форель", "anon_animal=trout.svg"),
        new Animal("Жирафа", "anon_animal=giraffe.svg"),
        new Animal("Сорока", "anon_animal=magpie.svg"),
        new Animal("Ласточка", "anon_animal=swallow.svg"),
        new Animal("Лошадь", "anon_animal=horse.svg"),
        new Animal("Зебра", "anon_animal=zebra.svg"),
        new Animal("Альпака", "anon_animal=alpaca.svg"),
        new Animal("Лягушка", "anon_animal=frog.svg"),
        new Animal("Коала", "anon_animal=koala.svg"),
        new Animal("Божья коровка", "anon_animal=ladybird.svg")
    );

    private static final List<Animal> MASCULINE_ANIMALS = List.of(
        new Animal("Хамелеон", "anon_animal=chameleon.svg"),
        new Animal("Геккон", "anon_animal=gecko.svg"),
        new Animal("Кролик", "anon_animal=rabbit.svg"),
        new Animal("Олень", "anon_animal=deer.svg"),
        new Animal("Пингвин", "anon_animal=penguin.svg"),
        new Animal("Дельфин", "anon_animal=dolphin.svg"),
        new Animal("Тюлень", "anon_animal=seal.svg"),
        new Animal("Попугай", "anon_animal=parrot.svg"),
        new Animal("Жук", "anon_animal=beetle.svg"),
        new Animal("Ёж", "anon_animal=hedgehog.svg"),
        new Animal("Аист", "anon_animal=stork.svg"),
        new Animal("Верблюд", "anon_animal=camel.svg"),
        new Animal("Окапи", "anon_animal=okapi.svg"),
        new Animal("Утконос", "anon_animal=platypus.svg"),
        new Animal("Щенок", "anon_animal=puppy.svg"),
        new Animal("Муфлон", "anon_animal=mouflon.svg"),
        new Animal("Як", "anon_animal=yak.svg"),
        new Animal("Жаворонок", "anon_animal=lark.svg")
    );

    private static final List<String> NAMES = List.of(
        "Alex", "Sam", "Sasha", "Robin", "Noa", "Noel", "Ari", "Eli",
        "Luca", "Mika", "Nico", "Jona", "Kai", "Kim", "Женя", "Валя",
        "Slava", "Nikita", "Yura", "Toni", "Dani", "Yuki", "Haru", "Rio",
        "Remy", "Cleo", "Jules", "Milan", "Bela", "Indy", "Lou", "Jo",
        "Pat", "Kaya", "Lian", "Lior", "Yael", "Rowan", "Sage", "Sky",
        "Storm", "Winter", "Nova", "Echo", "Sol", "Zen", "Ori", "Kiran",
        "Zuri", "Amari", "Noor", "Rayan", "Shai", "Aven", "Alva", "Briar",
        "Linden", "Vale", "Bo", "Jun", "An", "Elin", "Arin", "Lorin",
        "Sorin", "Tarin", "Hoa", "Lei", "Tao"
    );
}

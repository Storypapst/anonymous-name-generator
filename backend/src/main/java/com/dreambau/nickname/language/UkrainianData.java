package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;

import java.util.List;

public final class UkrainianData {

    private UkrainianData() {}

    public static LanguageData get() {
        return new LanguageData("uk", "Українська", List.of(
            new GrammarGroup("feminine", FEMININE_ADJECTIVES, FEMININE_ANIMALS),
            new GrammarGroup("masculine", MASCULINE_ADJECTIVES, MASCULINE_ANIMALS)
        ), NAMES);
    }

    private static final List<String> FEMININE_ADJECTIVES = List.of(
        "спокійна", "ніжна", "добра", "тепла", "тиха",
        "розслаблена", "уважна", "лагідна", "допитлива", "відкрита",
        "вільна", "терпляча", "чесна", "дбайлива", "обережна",
        "дорогоцінна", "мирна", "вірна", "мила", "люблячa",
        "чуйна", "співчутлива", "відгукна", "лагідна", "щира",
        "поблажлива"
    );

    private static final List<String> MASCULINE_ADJECTIVES = List.of(
        "спокійний", "ніжний", "добрий", "теплий", "тихий",
        "розслаблений", "уважний", "лагідний", "допитливий", "відкритий",
        "вільний", "терплячий", "чесний", "дбайливий", "обережний",
        "дорогоцінний", "мирний", "вірний", "милий", "люблячий",
        "чуйний", "співчутливий", "відгукний", "лагідний", "щирий",
        "поблажливий"
    );

    private static final List<Animal> FEMININE_ANIMALS = List.of(
        new Animal("Сова", "anon_animal=owl.svg"),
        new Animal("Кішка", "anon_animal=cat.svg"),
        new Animal("Бабка", "anon_animal=dragonfly.svg"),
        new Animal("Бджола", "anon_animal=bee.svg"),
        new Animal("Мурашка", "anon_animal=ant.svg"),
        new Animal("Черепаха", "anon_animal=turtle.svg"),
        new Animal("Видра", "anon_animal=otter.svg"),
        new Animal("Миша", "anon_animal=mouse.svg"),
        new Animal("Білка", "anon_animal=squirrel.svg"),
        new Animal("Антилопа", "anon_animal=antelope.svg"),
        new Animal("Форель", "anon_animal=trout.svg"),
        new Animal("Жирафа", "anon_animal=giraffe.svg"),
        new Animal("Сорока", "anon_animal=magpie.svg"),
        new Animal("Ластівка", "anon_animal=swallow.svg"),
        new Animal("Кобила", "anon_animal=horse.svg"),
        new Animal("Зебра", "anon_animal=zebra.svg"),
        new Animal("Альпака", "anon_animal=alpaca.svg"),
        new Animal("Жаба", "anon_animal=frog.svg"),
        new Animal("Коала", "anon_animal=koala.svg"),
        new Animal("Корівка", "anon_animal=ladybird.svg")
    );

    private static final List<Animal> MASCULINE_ANIMALS = List.of(
        new Animal("Хамелеон", "anon_animal=chameleon.svg"),
        new Animal("Геккон", "anon_animal=gecko.svg"),
        new Animal("Кролик", "anon_animal=rabbit.svg"),
        new Animal("Олень", "anon_animal=deer.svg"),
        new Animal("Пінгвін", "anon_animal=penguin.svg"),
        new Animal("Дельфін", "anon_animal=dolphin.svg"),
        new Animal("Тюлень", "anon_animal=seal.svg"),
        new Animal("Папуга", "anon_animal=parrot.svg"),
        new Animal("Жук", "anon_animal=beetle.svg"),
        new Animal("Їжак", "anon_animal=hedgehog.svg"),
        new Animal("Лелека", "anon_animal=stork.svg"),
        new Animal("Верблюд", "anon_animal=camel.svg"),
        new Animal("Окапі", "anon_animal=okapi.svg"),
        new Animal("Качкодзьоб", "anon_animal=platypus.svg"),
        new Animal("Муфлон", "anon_animal=mouflon.svg"),
        new Animal("Як", "anon_animal=yak.svg"),
        new Animal("Жайворонок", "anon_animal=lark.svg"),
        new Animal("Соловей", "anon_animal=Nightingale.svg"),
        new Animal("Метелик", "anon_animal=butterfly.svg"),
        new Animal("Колібрі", "anon_animal=hummingbird.svg"),
        new Animal("Заєць", "anon_animal=hare.svg")
    );

    private static final List<String> NAMES = List.of(
        "Alex", "Sam", "Sasha", "Robin", "Noa", "Noel", "Ari", "Eli",
        "Luca", "Mika", "Nico", "Jona", "Kai", "Kim", "Zhenya", "Valya",
        "Slava", "Nikita", "Toni", "Dani", "Yuki", "Haru", "Rio", "Remy",
        "Cleo", "Jules", "Milan", "Bela", "Indy", "Lou", "Jo", "Pat",
        "Kaya", "Lian", "Lior", "Yael", "Rowan", "Sage", "Sky", "Storm",
        "Winter", "Nova", "Echo", "Sol", "Zen", "Ori", "Kiran", "Zuri",
        "Amari", "Noor", "Rayan", "Shai", "Aven", "Alva", "Briar", "Linden",
        "Vale", "Bo", "Jun", "An", "Elin", "Arin", "Lorin", "Sorin",
        "Tarin", "Hoa", "Lei", "Tao"
    );
}

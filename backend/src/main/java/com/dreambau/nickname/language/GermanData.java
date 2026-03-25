package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;

import java.util.List;

public final class GermanData {

    private GermanData() {}

    public static LanguageData get() {
        return new LanguageData("de", "Deutsch", List.of(
            new GrammarGroup("feminine", FEMININE_ADJECTIVES, FEMININE_ANIMALS),
            new GrammarGroup("neuter", NEUTER_ADJECTIVES, NEUTER_ANIMALS)
        ), NAMES);
    }

    private static final List<String> FEMININE_ADJECTIVES = List.of(
        "ruhige", "sanfte", "freundliche", "warme", "leise",
        "entspannte", "achtsame", "sanftmütige", "neugierige", "offene",
        "freie", "geduldige", "ehrliche", "behutsame", "zulassende",
        "absichtslose", "kostbare", "friedliche", "beständige", "niedliche",
        "liebevolle", "zärtliche", "sorgsame", "einfühlsame", "mitfühlende",
        "fürsorgliche", "aufmerksame", "gütige", "stille", "offenherzige",
        "versöhnliche"
    );

    private static final List<String> NEUTER_ADJECTIVES = List.of(
        "ruhiges", "sanftes", "freundliches", "warmes", "leises",
        "entspanntes", "achtsames", "sanftmütiges", "neugieriges", "offenes",
        "freies", "geduldiges", "ehrliches", "behutsames", "zulassendes",
        "absichtsloses", "kostbares", "friedliches", "beständiges", "niedliches",
        "liebevolles", "zärtliches", "sorgsames", "einfühlsames", "mitfühlendes",
        "fürsorgliches", "aufmerksames", "gütiges", "stilles", "offenherziges",
        "versöhnliches"
    );

    private static final List<Animal> FEMININE_ANIMALS = List.of(
        new Animal("Eule", "anon_animal=owl.svg"),
        new Animal("Katze", "anon_animal=cat.svg"),
        new Animal("Libelle", "anon_animal=dragonfly.svg"),
        new Animal("Biene", "anon_animal=bee.svg"),
        new Animal("Ameise", "anon_animal=ant.svg"),
        new Animal("Koralle", "anon_animal=coral.svg"),
        new Animal("Schildkröte", "anon_animal=turtle.svg"),
        new Animal("Antilope", "anon_animal=antelope.svg"),
        new Animal("Forelle", "anon_animal=trout.svg"),
        new Animal("Giraffe", "anon_animal=giraffe.svg"),
        new Animal("Maus", "anon_animal=mouse.svg"),
        new Animal("Elster", "anon_animal=magpie.svg"),
        new Animal("Schwalbe", "anon_animal=swallow.svg"),
        new Animal("Nachtigall", "anon_animal=Nightingale.svg"),
        new Animal("Lerche", "anon_animal=lark.svg")
    );

    private static final List<Animal> NEUTER_ANIMALS = List.of(
        new Animal("Chamäleon", "anon_animal=chameleon.svg"),
        new Animal("Gecko", "anon_animal=gecko.svg"),
        new Animal("Panda", "anon_animal=panda.svg"),
        new Animal("Seepferdchen", "anon_animal=seahorse.svg"),
        new Animal("Eichhörnchen", "anon_animal=squirrel.svg"),
        new Animal("Kaninchen", "anon_animal=rabbit.svg"),
        new Animal("Meerschweinchen", "anon_animal=guinea-pig.svg"),
        new Animal("Lamm", "anon_animal=lamb.svg"),
        new Animal("Reh", "anon_animal=deer.svg"),
        new Animal("Pferd", "anon_animal=horse.svg"),
        new Animal("Kamel", "anon_animal=camel.svg"),
        new Animal("Zebra", "anon_animal=zebra.svg"),
        new Animal("Alpaka", "anon_animal=alpaca.svg"),
        new Animal("Känguru", "anon_animal=kangaroo.svg"),
        new Animal("Okapi", "anon_animal=okapi.svg"),
        new Animal("Schnabeltier", "anon_animal=platypus.svg"),
        new Animal("Hündchen", "anon_animal=puppy.svg"),
        new Animal("Glühwürmchen", "anon_animal=firefly.svg"),
        new Animal("Mufflon", "anon_animal=mouflon.svg"),
        new Animal("Yak", "anon_animal=yak.svg")
    );

    private static final List<String> NAMES = List.of(
        "Alex", "Sam", "Sasha", "Robin", "Noa", "Noel", "Ari", "Eli",
        "Luca", "Mika", "Nico", "Jona", "Jan", "Janne", "Kai", "Kim",
        "Toni", "Ali", "Juri", "Rene", "Andrea", "Jo", "Lou", "Chris",
        "Pat", "Eike", "Bente", "Kaya", "Lian", "Elia", "Lior", "Yael",
        "Milan", "Bela", "Rio", "Romy", "Remy", "Marlo", "Leni", "Hedi",
        "Geri", "Uli", "Indy", "Cleo", "Jules", "Sami", "Dani", "Nuri",
        "Ayan", "Eren", "Arda", "Deniz", "Yuki", "Haru", "Akira", "Ren",
        "Shin", "Asa", "Aki", "Tao", "Lei", "Bo", "Yan", "Jun", "Min",
        "An", "Hoa", "Elin", "Sorin", "Tarin", "Lorin", "Arin", "Alva",
        "Alden", "Briar", "Linden", "Rowan", "Sage", "Sky", "Storm",
        "Winter", "Nova", "Echo", "Vale", "Sol", "Zen", "Ori", "Aven",
        "Kiran", "Zuri", "Amari", "Noor", "Rayan", "Shai"
    );
}

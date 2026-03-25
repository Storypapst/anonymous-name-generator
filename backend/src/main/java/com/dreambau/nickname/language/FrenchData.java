package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;

import java.util.List;

public final class FrenchData {

    private FrenchData() {}

    public static LanguageData get() {
        return new LanguageData("fr", "Français", List.of(
            new GrammarGroup("masculine", MASCULINE_ADJECTIVES, MASCULINE_ANIMALS),
            new GrammarGroup("feminine", FEMININE_ADJECTIVES, FEMININE_ANIMALS)
        ), NAMES);
    }

    private static final List<String> MASCULINE_ADJECTIVES = List.of(
        "calme", "doux", "gentil", "chaleureux", "tranquille",
        "détendu", "attentif", "tendre", "curieux", "ouvert",
        "libre", "patient", "honnête", "prudent", "tolérant",
        "désintéressé", "précieux", "paisible", "constant", "adorable",
        "aimant", "délicat", "bienveillant", "sensible", "compatissant",
        "protecteur", "vigilant", "gracieux", "serein", "sincère",
        "indulgent"
    );

    private static final List<String> FEMININE_ADJECTIVES = List.of(
        "calme", "douce", "gentille", "chaleureuse", "tranquille",
        "détendue", "attentive", "tendre", "curieuse", "ouverte",
        "libre", "patiente", "honnête", "prudente", "tolérante",
        "désintéressée", "précieuse", "paisible", "constante", "adorable",
        "aimante", "délicate", "bienveillante", "sensible", "compatissante",
        "protectrice", "vigilante", "gracieuse", "sereine", "sincère",
        "indulgente"
    );

    private static final List<Animal> MASCULINE_ANIMALS = List.of(
        new Animal("Renard", "anon_animal=fox.svg"),
        new Animal("Loup", "anon_animal=wolf.svg"),
        new Animal("Chat", "anon_animal=cat.svg"),
        new Animal("Chien", "anon_animal=dog.svg"),
        new Animal("Aigle", "anon_animal=eagle.svg"),
        new Animal("Cygne", "anon_animal=swan.svg"),
        new Animal("Cerf", "anon_animal=deer.svg"),
        new Animal("Panda", "anon_animal=panda.svg"),
        new Animal("Dauphin", "anon_animal=dolphin.svg"),
        new Animal("Phoque", "anon_animal=seal.svg"),
        new Animal("Caméléon", "anon_animal=chameleon.svg"),
        new Animal("Gecko", "anon_animal=gecko.svg"),
        new Animal("Scarabée", "anon_animal=beetle.svg"),
        new Animal("Colibri", "anon_animal=hummingbird.svg"),
        new Animal("Perroquet", "anon_animal=parrot.svg"),
        new Animal("Canard", "anon_animal=duck.svg"),
        new Animal("Agneau", "anon_animal=lamb.svg"),
        new Animal("Hérisson", "anon_animal=hedgehog.svg"),
        new Animal("Moineau", "anon_animal=sparrow.svg"),
        new Animal("Corbeau", "anon_animal=raven.svg"),
        new Animal("Faucon", "anon_animal=hawk.svg"),
        new Animal("Lièvre", "anon_animal=hare.svg"),
        new Animal("Hippocampe", "anon_animal=seahorse.svg"),
        new Animal("Ornithorynque", "anon_animal=platypus.svg"),
        new Animal("Chiot", "anon_animal=puppy.svg"),
        new Animal("Mouflon", "anon_animal=mouflon.svg"),
        new Animal("Yak", "anon_animal=yak.svg"),
        new Animal("Koala", "anon_animal=koala.svg"),
        new Animal("Zèbre", "anon_animal=zebra.svg"),
        new Animal("Kangourou", "anon_animal=kangaroo.svg"),
        new Animal("Okapi", "anon_animal=okapi.svg"),
        new Animal("Chameau", "anon_animal=camel.svg"),
        new Animal("Cheval", "anon_animal=horse.svg")
    );

    private static final List<Animal> FEMININE_ANIMALS = List.of(
        new Animal("Chouette", "anon_animal=owl.svg"),
        new Animal("Libellule", "anon_animal=dragonfly.svg"),
        new Animal("Abeille", "anon_animal=bee.svg"),
        new Animal("Fourmi", "anon_animal=ant.svg"),
        new Animal("Coccinelle", "anon_animal=ladybird.svg"),
        new Animal("Tortue", "anon_animal=turtle.svg"),
        new Animal("Loutre", "anon_animal=otter.svg"),
        new Animal("Souris", "anon_animal=mouse.svg"),
        new Animal("Cigogne", "anon_animal=stork.svg"),
        new Animal("Corail", "anon_animal=coral.svg"),
        new Animal("Antilope", "anon_animal=antelope.svg"),
        new Animal("Truite", "anon_animal=trout.svg"),
        new Animal("Girafe", "anon_animal=giraffe.svg"),
        new Animal("Pie", "anon_animal=magpie.svg"),
        new Animal("Hirondelle", "anon_animal=swallow.svg"),
        new Animal("Rossignol", "anon_animal=Nightingale.svg"),
        new Animal("Alouette", "anon_animal=lark.svg"),
        new Animal("Alpaga", "anon_animal=alpaca.svg"),
        new Animal("Luciole", "anon_animal=firefly.svg"),
        new Animal("Grenouille", "anon_animal=frog.svg")
    );

    private static final List<String> NAMES = List.of(
        "Camille", "Dominique", "Claude", "Morgan", "Alix",
        "Maxime", "Sacha", "Andrea", "Lou", "Noa",
        "Eden", "Charlie", "Ange", "Louison", "Yael",
        "Maël", "Robin", "Ariel", "Céleste", "Marin",
        "Alex", "Sam", "Jules", "Remy", "Kim",
        "Nico", "Luca", "Eli", "Ari", "Jo",
        "Lior", "Nour", "Sami", "Nuri", "Dani",
        "Chris", "Pat", "Toni", "Bela", "Rio",
        "Cleo", "Indy", "Milan", "Leni", "Mika",
        "Jona", "Kai", "Lian", "Elia", "Kaya",
        "Ayan", "Eren", "Deniz", "Yuki", "Haru",
        "Akira", "Ren", "Tao", "Jun", "An",
        "Elin", "Alva", "Rowan", "Sage", "Sky",
        "Nova", "Echo", "Sol", "Zen", "Ori",
        "Kiran", "Zuri", "Amari", "Noor", "Rayan",
        "Shai", "Briar", "Linden", "Storm", "Vale"
    );
}

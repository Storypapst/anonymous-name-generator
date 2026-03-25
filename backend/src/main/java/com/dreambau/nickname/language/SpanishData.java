package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;

import java.util.List;

public final class SpanishData {

    private SpanishData() {}

    public static LanguageData get() {
        return new LanguageData("es", "Español", List.of(
            new GrammarGroup("masculine", MASCULINE_ADJECTIVES, MASCULINE_ANIMALS),
            new GrammarGroup("feminine", FEMININE_ADJECTIVES, FEMININE_ANIMALS)
        ), NAMES);
    }

    private static final List<String> MASCULINE_ADJECTIVES = List.of(
        "tranquilo", "gentil", "amable", "cálido", "callado",
        "relajado", "atento", "tierno", "curioso", "abierto",
        "libre", "paciente", "honesto", "cuidadoso", "tolerante",
        "desinteresado", "precioso", "pacífico", "constante", "dulce",
        "amoroso", "delicado", "bondadoso", "sensible", "compasivo",
        "protector", "vigilante", "gracioso", "sereno", "sincero",
        "indulgente"
    );

    private static final List<String> FEMININE_ADJECTIVES = List.of(
        "tranquila", "gentil", "amable", "cálida", "callada",
        "relajada", "atenta", "tierna", "curiosa", "abierta",
        "libre", "paciente", "honesta", "cuidadosa", "tolerante",
        "desinteresada", "preciosa", "pacífica", "constante", "dulce",
        "amorosa", "delicada", "bondadosa", "sensible", "compasiva",
        "protectora", "vigilante", "graciosa", "serena", "sincera",
        "indulgente"
    );

    private static final List<Animal> MASCULINE_ANIMALS = List.of(
        new Animal("Zorro", "anon_animal=fox.svg"),
        new Animal("Lobo", "anon_animal=wolf.svg"),
        new Animal("Gato", "anon_animal=cat.svg"),
        new Animal("Perro", "anon_animal=dog.svg"),
        new Animal("Búho", "anon_animal=owl.svg"),
        new Animal("Cisne", "anon_animal=swan.svg"),
        new Animal("Ciervo", "anon_animal=deer.svg"),
        new Animal("Panda", "anon_animal=panda.svg"),
        new Animal("Delfín", "anon_animal=dolphin.svg"),
        new Animal("Camaleón", "anon_animal=chameleon.svg"),
        new Animal("Gecko", "anon_animal=gecko.svg"),
        new Animal("Escarabajo", "anon_animal=beetle.svg"),
        new Animal("Colibrí", "anon_animal=hummingbird.svg"),
        new Animal("Loro", "anon_animal=parrot.svg"),
        new Animal("Pato", "anon_animal=duck.svg"),
        new Animal("Cordero", "anon_animal=lamb.svg"),
        new Animal("Conejo", "anon_animal=rabbit.svg"),
        new Animal("Erizo", "anon_animal=hedgehog.svg"),
        new Animal("Pingüino", "anon_animal=penguin.svg"),
        new Animal("Cuervo", "anon_animal=raven.svg"),
        new Animal("Pez", "anon_animal=fish.svg"),
        new Animal("Caballo", "anon_animal=horse.svg"),
        new Animal("Camello", "anon_animal=camel.svg"),
        new Animal("Canguro", "anon_animal=kangaroo.svg"),
        new Animal("Okapi", "anon_animal=okapi.svg"),
        new Animal("Ornitorrinco", "anon_animal=platypus.svg"),
        new Animal("Cachorro", "anon_animal=puppy.svg"),
        new Animal("Muflón", "anon_animal=mouflon.svg"),
        new Animal("Yak", "anon_animal=yak.svg"),
        new Animal("Koala", "anon_animal=koala.svg"),
        new Animal("Sapo", "anon_animal=frog.svg"),
        new Animal("Ruiseñor", "anon_animal=Nightingale.svg")
    );

    private static final List<Animal> FEMININE_ANIMALS = List.of(
        new Animal("Lechuza", "anon_animal=owl.svg"),
        new Animal("Libélula", "anon_animal=dragonfly.svg"),
        new Animal("Abeja", "anon_animal=bee.svg"),
        new Animal("Hormiga", "anon_animal=ant.svg"),
        new Animal("Mariquita", "anon_animal=ladybird.svg"),
        new Animal("Tortuga", "anon_animal=turtle.svg"),
        new Animal("Nutria", "anon_animal=otter.svg"),
        new Animal("Ardilla", "anon_animal=squirrel.svg"),
        new Animal("Cigüeña", "anon_animal=stork.svg"),
        new Animal("Foca", "anon_animal=seal.svg"),
        new Animal("Liebre", "anon_animal=hare.svg"),
        new Animal("Mariposa", "anon_animal=butterfly.svg"),
        new Animal("Alpaca", "anon_animal=alpaca.svg"),
        new Animal("Cobaya", "anon_animal=guinea-pig.svg"),
        new Animal("Trucha", "anon_animal=trout.svg"),
        new Animal("Jirafa", "anon_animal=giraffe.svg"),
        new Animal("Urraca", "anon_animal=magpie.svg"),
        new Animal("Golondrina", "anon_animal=swallow.svg"),
        new Animal("Alondra", "anon_animal=lark.svg"),
        new Animal("Cebra", "anon_animal=zebra.svg"),
        new Animal("Luciérnaga", "anon_animal=firefly.svg"),
        new Animal("Corala", "anon_animal=coral.svg")
    );

    private static final List<String> NAMES = List.of(
        "Álex", "Cris", "Mar", "Ari", "Sol", "Noa", "Luca", "Mika",
        "Nico", "Dani", "Sami", "Rubi", "Eli", "Lou", "Kim", "Kai",
        "Joss", "Jules", "Robin", "Sasha", "Noel", "Remy", "Val", "Paz",
        "Ren", "Rio", "Yael", "Lior", "Bo", "Jun", "Tao", "An",
        "Min", "Haru", "Yuki", "Akira", "Shin", "Lei", "Yan", "Asa",
        "Aven", "Sage", "Sky", "Nova", "Echo", "Ori", "Zen", "Briar",
        "Rowan", "Alva", "Linden", "Storm", "Winter", "Vale", "Kiran", "Zuri",
        "Amari", "Noor", "Rayan", "Shai", "Erin", "Quinn", "Ariel", "Cruz",
        "Lux", "Cleo", "Isa", "Neri", "Toni", "Rafa", "Javi", "Edu",
        "Gabi", "Quique", "Adri", "Áuri", "Pau", "Ona", "Neus", "Iker"
    );
}

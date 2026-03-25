package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;

import java.util.List;

public final class EnglishData {

    private EnglishData() {}

    public static LanguageData get() {
        return new LanguageData("en", "English", List.of(
            new GrammarGroup("default", ADJECTIVES, ANIMALS)
        ), NAMES);
    }

    private static final List<String> ADJECTIVES = List.of(
        "calm", "kind", "gentle", "smart", "bright", "free", "clear",
        "awake", "strong", "light", "soft", "warm", "cool", "open",
        "honest", "playful", "curious", "tender", "caring", "patient",
        "steady", "precious", "peaceful", "sweet", "loving", "mindful",
        "attentive", "gracious", "quiet", "sincere", "devoted"
    );

    private static final List<Animal> ANIMALS = List.of(
        new Animal("Fox", "anon_animal=fox.svg"),
        new Animal("Wolf", "anon_animal=wolf.svg"),
        new Animal("Cat", "anon_animal=cat.svg"),
        new Animal("Dog", "anon_animal=dog.svg"),
        new Animal("Owl", "anon_animal=owl.svg"),
        new Animal("Hawk", "anon_animal=hawk.svg"),
        new Animal("Eagle", "anon_animal=eagle.svg"),
        new Animal("Sparrow", "anon_animal=sparrow.svg"),
        new Animal("Raven", "anon_animal=raven.svg"),
        new Animal("Swan", "anon_animal=swan.svg"),
        new Animal("Deer", "anon_animal=deer.svg"),
        new Animal("Hare", "anon_animal=hare.svg"),
        new Animal("Otter", "anon_animal=otter.svg"),
        new Animal("Mouse", "anon_animal=mouse.svg"),
        new Animal("Squirrel", "anon_animal=squirrel.svg"),
        new Animal("Hedgehog", "anon_animal=hedgehog.svg"),
        new Animal("Panda", "anon_animal=panda.svg"),
        new Animal("Penguin", "anon_animal=penguin.svg"),
        new Animal("Dolphin", "anon_animal=dolphin.svg"),
        new Animal("Fish", "anon_animal=fish.svg"),
        new Animal("Seal", "anon_animal=seal.svg"),
        new Animal("Chameleon", "anon_animal=chameleon.svg"),
        new Animal("Gecko", "anon_animal=gecko.svg"),
        new Animal("Dragonfly", "anon_animal=dragonfly.svg"),
        new Animal("Butterfly", "anon_animal=butterfly.svg"),
        new Animal("Bee", "anon_animal=bee.svg"),
        new Animal("Beetle", "anon_animal=beetle.svg"),
        new Animal("Ant", "anon_animal=ant.svg"),
        new Animal("Ladybird", "anon_animal=ladybird.svg"),
        new Animal("Hummingbird", "anon_animal=hummingbird.svg"),
        new Animal("Parrot", "anon_animal=parrot.svg"),
        new Animal("Stork", "anon_animal=stork.svg"),
        new Animal("Alpaca", "anon_animal=alpaca.svg"),
        new Animal("Lamb", "anon_animal=lamb.svg"),
        new Animal("Duck", "anon_animal=duck.svg"),
        new Animal("Guinea Pig", "anon_animal=guinea-pig.svg"),
        new Animal("Turtle", "anon_animal=turtle.svg"),
        new Animal("Seahorse", "anon_animal=seahorse.svg"),
        new Animal("Rabbit", "anon_animal=rabbit.svg"),
        new Animal("Antelope", "anon_animal=antelope.svg"),
        new Animal("Trout", "anon_animal=trout.svg"),
        new Animal("Giraffe", "anon_animal=giraffe.svg"),
        new Animal("Magpie", "anon_animal=magpie.svg"),
        new Animal("Swallow", "anon_animal=swallow.svg"),
        new Animal("Nightingale", "anon_animal=Nightingale.svg"),
        new Animal("Lark", "anon_animal=lark.svg"),
        new Animal("Horse", "anon_animal=horse.svg"),
        new Animal("Camel", "anon_animal=camel.svg"),
        new Animal("Zebra", "anon_animal=zebra.svg"),
        new Animal("Kangaroo", "anon_animal=kangaroo.svg"),
        new Animal("Okapi", "anon_animal=okapi.svg"),
        new Animal("Platypus", "anon_animal=platypus.svg"),
        new Animal("Puppy", "anon_animal=puppy.svg"),
        new Animal("Firefly", "anon_animal=firefly.svg"),
        new Animal("Mouflon", "anon_animal=mouflon.svg"),
        new Animal("Yak", "anon_animal=yak.svg"),
        new Animal("Koala", "anon_animal=koala.svg"),
        new Animal("Frog", "anon_animal=frog.svg")
    );

    private static final List<String> NAMES = List.of(
        "Alex", "Sam", "Sasha", "Robin", "Charlie", "Jamie", "Taylor",
        "Jordan", "Casey", "Riley", "Avery", "Quinn", "Reese", "Morgan",
        "Cameron", "Drew", "Skyler", "Rowan", "Parker", "Dakota",
        "Emerson", "Finley", "Harper", "Kai", "Noel", "Jesse", "Terry",
        "Kris", "Lee", "Pat", "Tracy", "Dana", "Kim", "Andy", "Ali",
        "Jo", "Nico", "Mika", "Luca", "Eli", "Noa", "Ari", "Jan",
        "Jona", "Toni", "Uli", "Geri", "Bela", "Leni", "Marlo", "Remy",
        "Sandy", "Shawn", "Addison", "Arden", "Arlo", "Ash", "Ashton",
        "Ariel", "Bailey", "Blair", "Bobby", "Billie", "Brett", "Brook",
        "Cary", "Charly", "Cleo", "Cory", "Dallas", "Devon", "Eden",
        "Elliot", "Ellis", "Frankie", "Georgie", "Glenn", "Gray",
        "Hollis", "Indy", "Jaden", "Jay", "Jules", "Justice", "Kerry",
        "Kaya", "Kendall", "Kenny", "Lane", "Logan", "Lou", "Lior",
        "Lynn", "Marlowe", "Max", "Milan", "Nikita", "Ocean", "Paris",
        "Peyton", "Phoenix", "René", "Rio", "Romy", "Sage", "Shiloh",
        "Sidney", "Sky", "Stevie", "Storm", "Tatum", "Val", "Winter",
        "Yael"
    );
}

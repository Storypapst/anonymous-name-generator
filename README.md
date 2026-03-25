# Anonymous Name Generator

A simple, multilingual display-name picker for products where users need anonymous identities. No AI, no scoring, no ranking — just curated word tables and one random pick.

**Format:** `adjective + animal + gender-neutral name`

**Examples:**
- `freundliche Katze Mika` (German)
- `calm Owl Alex` (English)
- `douce Chouette Noa` (French)
- `tranquila Tortuga Sol` (Spanish)
- `нежная Сова Саша` (Russian)
- `ніжна Сова Саша` (Ukrainian)

Each name comes with a matching animal SVG icon displayed in a colored circle avatar.

---

## How It Works

The system uses **grammar groups** — pre-curated tables of adjectives and animals grouped by grammatical gender. The code does not understand grammar; it only knows which table to pick from.

```
User clicks dice
  -> pick a random grammar group (e.g. "feminine" or "neuter")
  -> pick a random adjective from that group (pre-inflected)
  -> pick a random animal from that group
  -> pick a random gender-neutral name
  -> combine: "adjective Animal Name"
  -> display with animal SVG icon in colored circle
```

Grammar is solved entirely in the data. Adding a new language means adding one Java file with word lists — zero code changes.

### Grammar Groups per Language

| Language   | Groups              | Example                                         |
|------------|---------------------|-------------------------------------------------|
| German     | feminine, neuter    | "ruhig**e** Eule" vs "ruhig**es** Reh"         |
| English    | 1 group (no gender) | "calm Fox"                                       |
| French     | masculine, feminine | "**doux** Renard" vs "**douce** Chouette"       |
| Spanish    | masculine, feminine | "**tranquilo** Zorro" vs "**tranquila** Tortuga"|
| Russian    | masculine, feminine | "**спокойный** Кролик" vs "**спокойная** Сова"  |
| Ukrainian  | masculine, feminine | "**спокійний** Кролик" vs "**спокійна** Сова"   |

---

## Prerequisites

- **Java 21** or higher
- **Maven 3.9+**

### macOS (Homebrew)

```bash
brew install openjdk@21 maven
```

### Ubuntu / Debian

```bash
sudo apt install openjdk-21-jdk maven
```

### Windows

Download and install:
- [JDK 21](https://adoptium.net/)
- [Maven](https://maven.apache.org/download.cgi)

---

## Installation and Running

```bash
# Clone the repository
git clone https://github.com/Storypapst/anonymous-name-generator.git
cd anonymous-name-generator

# Build and run
cd backend
mvn spring-boot:run
```

Open **http://localhost:8080** in your browser.

The demo page shows:
- A language selector (Deutsch, English, Francais, Espanol, Russkij, Ukrainska)
- An animal avatar in a colored circle
- The generated nickname
- A dice button to reroll
- A mock form field showing how the widget would look embedded

### Production Build

```bash
cd backend
mvn clean package
java -jar target/nickname-generator-1.0.0.jar
```

---

## Embedding the Widget

The widget is a self-contained vanilla JavaScript component. To embed it in any HTML page:

```html
<link rel="stylesheet" href="/nickname-widget.css">
<script src="/nickname-widget.js"></script>

<div id="nickname-picker"></div>

<script>
  NicknameWidget.init('#nickname-picker', {
    lang: 'de',           // default language
    apiBase: '/api',       // backend API base URL
    svgBase: '/animals-svg', // path to animal SVG icons
    onGenerate: function(nickname) {
      console.log(nickname.displayName); // "ruhige Eule Mika"
      console.log(nickname.icon);        // "anon_animal=owl.svg"
      console.log(nickname.animal);      // "Eule"
    }
  });
</script>
```

### API Response Format

```json
{
  "adjective": "ruhige",
  "animal": "Eule",
  "name": "Mika",
  "icon": "anon_animal=owl.svg",
  "displayName": "ruhige Eule Mika",
  "lang": "de"
}
```

### REST Endpoints

| Method | Path              | Parameters                                          | Response              |
|--------|-------------------|-----------------------------------------------------|-----------------------|
| GET    | `/api/generate`   | `lang` (required), `history` (optional, pipe-separated) | Nickname JSON      |
| GET    | `/api/languages`  | none                                                | `[{code, label}]`    |

The `history` parameter accepts previously shown display names separated by `|`. The backend will avoid generating any name that appears in the history.

---

## Project Structure

```
anonymous-name-generator/
  animals-svg/                          # Original SVG source files
  backend/
    pom.xml                             # Maven config (Spring Boot 3.4, Java 21)
    src/main/java/com/dreambau/nickname/
      NicknameApplication.java          # Spring Boot entry point
      model/
        Animal.java                     # record(name, icon)
        GrammarGroup.java               # record(label, adjectives, animals)
        LanguageData.java               # record(code, label, groups, names)
        Nickname.java                   # record(adjective, animal, name, icon, displayName, lang)
      language/
        GermanData.java                 # German word tables
        EnglishData.java                # English word tables
        FrenchData.java                 # French word tables
        SpanishData.java                # Spanish word tables
        RussianData.java                # Russian word tables
        UkrainianData.java             # Ukrainian word tables
        LanguageRegistry.java           # Registers all languages
      service/
        NicknameGenerator.java          # Core random-pick logic
      controller/
        NicknameController.java         # REST API endpoints
    src/main/resources/
      application.properties
      static/
        index.html                      # Demo page
        nickname-widget.js              # Embeddable widget (vanilla JS)
        nickname-widget.css             # Widget styles
        animals-svg/                    # SVG icons served to browser
```

---

## Editing Names per Language

Each language is a single Java file in `backend/src/main/java/com/dreambau/nickname/language/`. You do **not** need to touch any other code to add, remove, or change words.

### File Location

```
backend/src/main/java/com/dreambau/nickname/language/
  GermanData.java
  EnglishData.java
  FrenchData.java
  SpanishData.java
  RussianData.java
  UkrainianData.java
```

### Structure of a Language File

Every language file follows the same pattern:

```java
public final class GermanData {

    public static LanguageData get() {
        return new LanguageData("de", "Deutsch", List.of(
            new GrammarGroup("feminine", FEMININE_ADJECTIVES, FEMININE_ANIMALS),
            new GrammarGroup("neuter", NEUTER_ADJECTIVES, NEUTER_ANIMALS)
        ), NAMES);
    }

    private static final List<String> FEMININE_ADJECTIVES = List.of(
        "ruhige", "sanfte", "freundliche", ...
    );

    private static final List<String> NEUTER_ADJECTIVES = List.of(
        "ruhiges", "sanftes", "freundliches", ...
    );

    private static final List<Animal> FEMININE_ANIMALS = List.of(
        new Animal("Eule", "anon_animal=owl.svg"),
        new Animal("Katze", "anon_animal=cat.svg"),
        ...
    );

    private static final List<Animal> NEUTER_ANIMALS = List.of(
        new Animal("Reh", "anon_animal=deer.svg"),
        new Animal("Lamm", "anon_animal=lamb.svg"),
        ...
    );

    private static final List<String> NAMES = List.of(
        "Alex", "Sam", "Noa", "Mika", ...
    );
}
```

### How to Edit

#### Adding a new adjective

Add it to the correct list. **Important:** adjectives must be pre-inflected (the correct grammatical form for their group).

```java
// German feminine: adjectives end in -e
private static final List<String> FEMININE_ADJECTIVES = List.of(
    "ruhige", "sanfte", "freundliche",
    "mutige"  // <-- new adjective, feminine form
);

// German neuter: adjectives end in -es
private static final List<String> NEUTER_ADJECTIVES = List.of(
    "ruhiges", "sanftes", "freundliches",
    "mutiges"  // <-- same adjective, neuter form
);
```

#### Adding a new animal

1. Make sure you have an SVG icon in `backend/src/main/resources/static/animals-svg/`
2. Add the animal to the correct grammar group:

```java
// German: "Taube" is feminine
private static final List<Animal> FEMININE_ANIMALS = List.of(
    new Animal("Eule", "anon_animal=owl.svg"),
    new Animal("Taube", "anon_animal=dove.svg")  // <-- new
);
```

The SVG filename must match exactly (case-sensitive).

#### Adding a new name

Names are gender-neutral and shared across all grammar groups:

```java
private static final List<String> NAMES = List.of(
    "Alex", "Sam", "Noa", "Mika",
    "Sunny"  // <-- new name
);
```

#### Removing a word

Simply delete the line from the list. No other changes needed.

### Grammar Rules Cheat Sheet

When adding adjectives, use the correct inflected form:

| Language | Masculine | Feminine | Neuter |
|----------|-----------|----------|--------|
| German   | not used | ending `-e` (ruhig**e**) | ending `-es` (ruhig**es**) |
| English  | no change | no change | not used |
| French   | base form (doux) | feminine form (douce) | not used |
| Spanish  | ending `-o` (tranquil**o**) | ending `-a` (tranquil**a**) | not used |
| Russian  | ending `-ый/-ий` (спокойн**ый**) | ending `-ая/-яя` (спокойн**ая**) | not used |
| Ukrainian| ending `-ий/-ій` (спокійн**ий**) | ending `-а/-я` (спокійн**а**) | not used |

**Rule:** If grammar is tricky, solve it in the table, not in code.

---

## Adding a New Language

1. Create a new file, e.g. `TurkishData.java`:

```java
package com.dreambau.nickname.language;

import com.dreambau.nickname.model.Animal;
import com.dreambau.nickname.model.GrammarGroup;
import com.dreambau.nickname.model.LanguageData;
import java.util.List;

public final class TurkishData {

    private TurkishData() {}

    public static LanguageData get() {
        // Turkish has no grammatical gender - one group is enough
        return new LanguageData("tr", "Turkce", List.of(
            new GrammarGroup("default", ADJECTIVES, ANIMALS)
        ), NAMES);
    }

    private static final List<String> ADJECTIVES = List.of(
        "sakin", "nazik", "yumusak"
    );

    private static final List<Animal> ANIMALS = List.of(
        new Animal("Tilki", "anon_animal=fox.svg"),
        new Animal("Baykus", "anon_animal=owl.svg")
    );

    private static final List<String> NAMES = List.of(
        "Alex", "Deniz", "Eren"
    );
}
```

2. Register it in `LanguageRegistry.java`:

```java
public LanguageRegistry() {
    register(GermanData.get());
    register(EnglishData.get());
    register(FrenchData.get());
    register(SpanishData.get());
    register(RussianData.get());
    register(UkrainianData.get());
    register(TurkishData.get());  // <-- add this line
}
```

3. Rebuild and run: `mvn spring-boot:run`

That is it. The language will automatically appear in the dropdown.

---

## Animal Icons (SVGs)

The project includes 60+ animal SVG icons in `backend/src/main/resources/static/animals-svg/`. All icons follow the naming convention `anon_animal=<name>.svg`.

### Icon Color Handling

The widget automatically adjusts icon colors for contrast:
- Each roll generates a random pastel background color for the avatar circle
- If the background is **dark**: icon lines become **white**
- If the background is **light**: icon lines become **dark gray**

This works by recoloring all `fill` and `stroke` attributes in the SVG at runtime.

### Adding a New Icon

1. Place the SVG file in `backend/src/main/resources/static/animals-svg/`
2. Name it `anon_animal=<animal-name>.svg` (e.g. `anon_animal=dove.svg`)
3. The SVG should use simple `path`/`circle`/`rect` elements with `fill` or `stroke` attributes
4. Reference it in the language data file: `new Animal("Dove", "anon_animal=dove.svg")`

---

## Combination Space

With the current data, the number of possible unique nicknames per language:

| Language  | Adjectives | Animals | Names | Combinations |
|-----------|-----------|---------|-------|--------------|
| German    | 31 x 2    | 15 + 20 | 91    | ~195,000+    |
| English   | 31        | 55      | 107   | ~182,000+    |
| French    | 31 x 2    | 33 + 20 | 80    | ~131,000+    |
| Spanish   | 31 x 2    | 32 + 22 | 80    | ~133,000+    |
| Russian   | 26 x 2    | 18 + 20 | 69    | ~68,000+     |
| Ukrainian | 26 x 2    | 21 + 20 | 68    | ~72,000+     |

The widget tracks session history to ensure no name is shown twice.

---

## License

See [LICENSE](LICENSE) file.

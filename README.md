# Decode Minecraft — Learn Java by Building a Minecraft Character

This repo is taught in **three branches** so you add ideas a little at a time:

| Branch | What you focus on |
|--------|-------------------|
| **`lesson1`** | Classes, fields, `String` / `int` / `boolean`, constructor, `toString` — **console only** |
| **`lesson2`** (you are here) | Enums (`ArmorType`, `BasicColor`), more fields and methods on `Character` — **still console only** |
| **`lesson3`** / **`main`** | HTML template, `CharacterViewer`, writing `my-character.html` |

```bash
git checkout lesson1   # simplest code
git checkout lesson2
git checkout main      # full project (same as lesson3)
```

---

## Getting Started

### 1. Clone and use this branch

```bash
git clone <your-repo-url-here>
cd decode-minecraft
git checkout lesson2
```

### 2. Open in Android Studio

1. **File → Open** → select this folder  
2. Wait for Gradle sync  
3. Open `src/main/java/adventure/Main.java` → **Run 'Main.main()'**  
4. Read the character summary in the **Run** console

---

## Lesson 2 — customize your character

Open `Main.java` and edit the `new Character(...)` call:

```java
Character steve = new Character(
    "Steve",              // name
    20,                   // health (max is 20)
    ArmorType.LEATHER,    // armor tier
    3,                    // skin tone: 1 = lightest ... 6 = darkest
    BasicColor.BLUE,      // eye color — pick from BasicColor
    true                  // hasSword
);
```

You do **not** type hex codes in `Main.java`. Names like `BasicColor.RED` and `ArmorType.DIAMOND` map to colors inside `BasicColor.java` and `ArmorType.java`.

**Torso and leg colors** in the console follow the armor you pick (Steve's shirt and jeans only when you use `ArmorType.NONE`).

---

## What You're Learning (Lesson 2)

| Concept | What it means | Where |
|--------|----------------|--------|
| **enum** | A fixed list of named choices | `ArmorType`, `BasicColor` |
| **Method** | Behavior or a computed value | `getArmorProtection()`, `getHex()` |
| **Type** | What kind of data something is | `ArmorType`, `BasicColor` |
| **switch** on enum | Pick the right branch for each choice | `ArmorType` color methods |

---

## Project structure (Lesson 2)

```
src/main/java/adventure/
├── Main.java
├── Character.java
├── ArmorType.java
└── BasicColor.java
```

---

## Terminal

```bash
./gradlew run
```

---

## Next

Check out **`main`** or **`lesson3`** to generate the HTML character sheet and open it in a browser.

# Decode Minecraft — Learn Java by Building a Minecraft Character

This repo is taught in **three branches** so you add ideas a little at a time:

| Branch | What you focus on |
|--------|-------------------|
| **`lesson1`** | Classes, fields, `String` / `int` / `boolean`, constructor, `toString` — **console only** |
| **`lesson2`** | Enums (`ArmorType`, `BasicColor`), more fields and methods on `Character` — **still console only** |
| **`lesson3`** (same as **`main`**) | HTML template, `CharacterViewer`, writing `my-character.html` |

```bash
git checkout lesson1   # simplest code
git checkout lesson2
git checkout main      # full project (same as lesson3)
```

---

## Getting Started

### 1. Clone and pick a lesson branch

```bash
git clone <your-repo-url-here>
cd decode-minecraft
git checkout lesson1
```

### 2. Open in Android Studio

1. **File → Open** → select this folder  
2. Wait for Gradle sync  
3. Open `src/main/java/adventure/Main.java` → **Run 'Main.main()'**

### 3. Lesson 1 — try this first

Edit the values in `Main.java` and run again. You should see your character in the **Run** console.

---

## What You're Learning (Lesson 1)

| Concept | What it means | Where |
|--------|----------------|--------|
| **Class** | Blueprint for one kind of thing | `Character.java` |
| **Object** | One instance built from the class | `new Character(...)` |
| **Field** | Data the object remembers | `name`, `health`, `hasSword` |
| **Constructor** | Code that runs when you use `new` | `public Character(...)` |
| **`toString`** | Text summary for printing | `Character.toString()` |
| **Types** | What kind of value fits | `String`, `int`, `boolean` |

---

## Project structure (Lesson 1)

```
src/main/java/adventure/
├── Main.java       ← start here
└── Character.java  ← the model
```

---

## Terminal

```bash
./gradlew run
```

On Windows: `gradlew.bat run`

---

## Next

Check out **`lesson2`** for armor, skin tone, eye color, and enums. Then **`main`** / **`lesson3`** for the HTML character sheet.

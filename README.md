# Decode Minecraft — Learn Java by Building a Minecraft Character

Welcome! In this project you learn Java by programming your own Minecraft character.
The same project is split into **three branches** so you add concepts gradually:

| Branch | What you focus on |
|--------|-------------------|
| **`lesson1`** | Classes, fields, `String` / `int` / `boolean`, constructor, `toString` — **console only** |
| **`lesson2`** | Enums (`ArmorType`, `BasicColor`), full `Character` — **still console only** |
| **`lesson3`** / **`main`** (this branch) | HTML template, `CharacterViewer`, `my-character.html` |

```bash
git checkout lesson1   # smallest codebase
git checkout lesson2
git checkout main      # full project — same commit as lesson3
```

---

## Getting Started

### 1. Clone This Repo

```bash
git clone <your-repo-url-here>
cd decode-minecraft
```

Use **`main`** (or `lesson3`) for the full experience.

### 2. Open in Android Studio

1. Open **Android Studio**
2. Click **File → Open**
3. Navigate to the `decode-minecraft` folder and click **Open**
4. Wait for Gradle to finish syncing

### 3. Run the Program

1. In the left sidebar: `src → main → java → adventure → Main`
2. Right-click **Main.java** → **Run 'Main.main()'**
3. Read the console output — then open the generated HTML (see below)

### 4. View Your Character Sheet

After running, **`my-character.html`** is written to the project folder (git-ignored).
The **Run** console prints the **full path** and a **`file://...` URL** — copy either into
your browser. You can also open the file from the project tree.

---

## Customize (Lesson 3)

Open `Main.java` and edit the `new Character(...)` call:

```java
Character steve = new Character(
    "Steve",
    20,
    ArmorType.LEATHER,
    3,
    BasicColor.BLUE,
    true
);
```

You do **not** type hex color codes in `Main.java`. Use names like `BasicColor.RED` and
`ArmorType.DIAMOND`; colors are defined in `BasicColor.java` and `ArmorType.java`.

**Torso and leg colors** follow the armor (`ArmorType.NONE` uses Steve's shirt and jeans).
The **pixel sprite** and the **page background** come from `CharacterViewer` and
`character-template.html` — see `DEFAULT_SCENE_IMAGE_URL` in `CharacterViewer.java`
to change the landscape image.

---

## What You're Learning

| Concept | What it means | Where |
|--------|----------------|--------|
| **Class** | Blueprint for creating things | `Character.java` |
| **Object** | A specific instance from a class | `new Character(...)` |
| **Field** | Data that belongs to an object | `name`, `health`, `armorType`, … |
| **Constructor** | Code that runs when you use `new` | `public Character(...)` |
| **Method** | Behavior or computed values | `getArmorProtection()`, … |
| **enum** | Fixed list of named choices | `ArmorType`, `BasicColor` |
| **Template** | HTML with `{{PLACEHOLDERS}}` filled by Java | `character-template.html`, `CharacterViewer` |

---

## Project Structure

```
decode-minecraft/
├── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
├── README.md
├── src/main/java/adventure/
│   ├── Main.java
│   ├── Character.java
│   ├── CharacterViewer.java
│   ├── ArmorType.java
│   └── BasicColor.java
└── src/main/resources/
    └── character-template.html
```

---

## Terminal

```bash
./gradlew run
```

On Windows: `gradlew.bat run`

---

## Bonus Ideas

- Rename `steve` to your own variable; update every use.
- Create a second `Character` and call `CharacterViewer.generateHTML` with a different filename.
- Skim `CharacterViewer.buildPixelGrid` — how does armor flip shirt cells to armor cells?

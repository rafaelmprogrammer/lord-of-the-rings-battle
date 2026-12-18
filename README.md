# 🧙‍♂️ Lord of the Rings: Battle for Middle-Earth

[![Build and test](https://github.com/rafaelmprogrammer/lord-of-the-rings-battle/actions/workflows/build.yml/badge.svg)](https://github.com/rafaelmprogrammer/lord-of-the-rings-battle/actions/workflows/build.yml)
![Java 21](https://img.shields.io/badge/Java-21-orange)
![JavaFX 21](https://img.shields.io/badge/JavaFX-21-blue)
[![Latest release](https://img.shields.io/github/v/release/rafaelmprogrammer/lord-of-the-rings-battle)](https://github.com/rafaelmprogrammer/lord-of-the-rings-battle/releases/latest)
[![License: All rights reserved](https://img.shields.io/badge/License-All%20rights%20reserved-lightgrey.svg)](LICENSE)

A turn-based battle simulator set in J. R. R. Tolkien's Middle-earth, built as the final project of the **Java Programming (OCP certification)** course at Tokio School. Two armies, Heroes and Beasts, fight duel by duel following racial rules and dice mechanics. It runs as a desktop app (JavaFX) or in the terminal.

![Demo: choose a mode, recruit both armies, run the battle with reduced motion, read the result and open the keyboard shortcuts](docs/lotr-demo.gif)

*A 40-second tour. [Watch it in full quality (MP4)](docs/lotr-demo.mp4).*

## 🚀 Key Features

*   **Two ways to play:** a **Graphic Mode** (JavaFX window) or a **Console Mode** (terminal), chosen at start-up.
*   **Army recruitment:** create Elves, Humans and Hobbits against Orcs and Trolls, with validation of every value.
*   **Combat engine:** round-based duels, dynamic damage and permanent death (survivors move up to fill the gap).
*   **Readable battle log:** hero strikes in green, beast strikes in red, and the result written in plain words.
*   **Accessible by design:** keyboard-only play, sufficient contrast, labelled fields and a reduce-motion option (see [Accessibility](#-accessibility)).

## 📸 Screenshots

| Mode selector | Armies recruited |
|---|---|
| ![Start-up window asking whether to play in Graphic Mode or Console Mode](docs/screenshots/0-mode-selector.png) | ![Heroes and beasts recruited, listed in the battle log](docs/screenshots/1-armies.png) |
| **Battle in progress** | **Result** |
| ![Battle log with hero strikes in green and beast strikes in red, Reduce motion on](docs/screenshots/2-battle.png) | ![End of the battle with the result written in words: the Heroes won](docs/screenshots/3-result.png) |
| **Keyboard shortcuts (F1)** | |
| ![Help dialog listing every keyboard shortcut](docs/screenshots/4-keyboard-shortcuts.png) | |

## 💻 Tech Stack

| Technology         | Purpose                                                |
|--------------------|--------------------------------------------------------|
| **Java 21**        | Core language (LTS), with switch expressions.          |
| **JavaFX 21**      | Graphical user interface and animations.               |
| **Maven**          | Build and dependencies, with the Maven Wrapper.        |
| **Lombok**         | Less boilerplate (getters and setters).                |
| **JUnit 5**        | Unit and integration tests.                            |
| **GitHub Actions** | Runs the tests on every push.                          |

## ⚔️ Game Mechanics

### Combat Logic
For each duel between a Hero and a Beast:
1.  **Attack power:**
    *   **Heroes:** roll two dice (0–100) and keep the highest.
    *   **Beasts:** roll a single die (0–90).
2.  **Damage:** `Damage = Attack Power - Target Armour`, only when the attack is higher than the armour.
3.  **Casualties:** a character at 0 HP leaves the army and the others move up one position.
4.  **End of battle:** when one army is wiped out. As a safety net, a battle that reaches **500 rounds** ends as a draw.

### Special Racial Rules
*   🧝 **Elves:** **+10 attack** when fighting Orcs.
*   👣 **Hobbits:** **-5 attack** when facing Trolls, out of fear.
*   👹 **Orcs:** **reduce the opponent's armour by 10%** during their strike.

### Armour Limits
Armour must stay below the opponent's highest roll, otherwise that character could never be hurt: **0–89 for Heroes** (Beasts roll up to 90) and **0–99 for Beasts** (Heroes roll up to 100). The form shows the range and explains the error.

## ♿ Accessibility

The graphic mode follows **WCAG 2.2** principles, adapted to a desktop app:

*   **Contrast:** all text meets at least **4.5:1** (for example, the battle button went from 2.87:1 to 5.09:1).
*   **Keyboard only:** every action works without a mouse, with a clearly visible focus outline.
*   **Labelled fields:** each input has a visible label linked to it, so screen readers announce it; placeholders were not enough.
*   **Clear errors:** messages say which field is wrong and why, and put the cursor back in it.
*   **Motion under control:** the animation can be skipped, and **Reduce motion** shows the whole battle at once without flashing.
*   **Readable dialogs:** help and error windows use plain black text on white, with a thick black focus outline.
*   **Not colour alone:** the outcome is written in words ("Result: the Heroes won.") and receives focus, so it is read out.

### ⌨️ Keyboard shortcuts

| Keys | Action |
|---|---|
| `Tab` / `Shift+Tab` | Next / previous field or button |
| `Enter` (in a field) | Add the recruit |
| `Alt+B` | Start the battle |
| `Alt+S` | Skip the animation |
| `Alt+R` | Reduce motion |
| `Alt+N` | New battle (clears both armies) |
| `Alt+M` | Back to the main menu |
| `Alt+H` or `F1` | Show these shortcuts |

## 🛠️ Architecture & Best Practices

*   **Polymorphism:** the `Fightable` interface lets the battle engine handle any character the same way.
*   **Inheritance:** `Character` → `Hero` / `Beast` → `Elf`, `Human`, `Hobbit`, `Orc`, `Troll`.
*   **Encapsulation:** private fields, unmodifiable lists for the armies and setters that protect the data.
*   **MVC:** game logic (`model`), orchestration (`controller`) and the two interfaces (`view`) are kept apart.
*   **Singleton:** `GameController` is the single source of truth shared by both modes.
*   **Testable view logic:** the colouring rules of the battle log live in `LogLineClassifier`, a plain Java class tested without JavaFX.

## 🧪 Tests

34 JUnit 5 tests, run automatically by GitHub Actions on every push:

*   **CharacterTest:** racial bonuses (Elf +10, Hobbit -5) and dice ranges.
*   **CharacterIntegrityTest:** HP and armour never drop below zero.
*   **ArmyTest:** survivors move forward when a character dies.
*   **BattleFlowTest:** complete battles, including one nobody can win, which must end as a draw at the round limit.
*   **GameControllerTest:** input validation, armour limits and resetting the armies.
*   **LogLineClassifierTest:** each log line gets the right colour, based on who attacks.

## 💻 How to Run

### Download and play (Windows, no Java needed)

1. Open the [latest release](https://github.com/rafaelmprogrammer/lord-of-the-rings-battle/releases/latest) and download `LOTR-Battle-<version>-windows.zip`.
2. Unzip it and run `LOTR Battle.exe`. Java is bundled inside, so nothing else has to be installed.

The app is not code-signed, so Windows may warn you:

* **SmartScreen warning:** choose **More info › Run anyway**.
* **Still blocked:** right-click the `.zip` › **Properties** › tick **Unblock** › **OK**, extract it again and try `LOTR Battle.exe` or `Play LOTR Battle.bat`.
* **Smart App Control turned on (Windows 11):** it blocks every unsigned app and offers no way to run it. Use the source code instead (below); code signing is on the list of future improvements.

### From the source code

You only need **Java 21**. The Maven Wrapper downloads the right Maven version on first use.

```bash
# Run the tests
./mvnw test            # Windows: mvnw.cmd test

# Start the game (opens the mode selector)
./mvnw javafx:run      # Windows: mvnw.cmd javafx:run
```

In **IntelliJ IDEA**: open the folder, let Maven load the dependencies and run `Plugins › javafx › javafx:run` from the Maven panel.

## 🎮 Graphic Mode vs Console Mode

When the game starts, a small window asks which mode to play. Both modes use the same rules and battle engine, but they offer a different experience:

| | Graphic Mode | Console Mode |
|---|---|---|
| **Where it runs** | In its own window | In the terminal where the game was started (in IntelliJ, the Run panel). A message says where to look. |
| **Armies** | You recruit both armies: name, HP, armour and race | A fixed sample battle: Legolas, Aragorn and Frodo against Lurtz and a Cave Troll |
| **Battle pace** | One line every 0.6 s, with **Skip animation** and **Reduce motion** | One line every 0.6 s, no way to skip (`Ctrl+C` stops it) |
| **Colours** | Hero strikes in green, beast strikes in red, result in words | The same colours, using ANSI codes. The old Windows console (`cmd.exe`) may show the codes instead; Windows Terminal and IntelliJ show colours. |
| **End of the battle** | Result written under the controls; **New battle** or **Main menu** | Report of the survivors and their HP; the program ends |
| **Accessibility** | Full keyboard control, labelled fields, visible focus, help (`F1`) | Plain text that screen readers can read; no controls during the battle |

## 📂 Project Structure

```text
lord-of-the-rings-battle/
├── .github/workflows/build.yml   # Runs the tests on every push
├── .github/workflows/release.yml # Builds the Windows app for each release
├── docs/screenshots/             # Images used in this README
├── src/
│   ├── main/
│   │   ├── java/pt/com/game/
│   │   │   ├── controller/       # GameController (orchestration, validation)
│   │   │   ├── exception/        # Custom exceptions
│   │   │   ├── model/            # Characters, armies and the battle engine
│   │   │   ├── util/             # Dice
│   │   │   ├── view/             # Console and JavaFX interfaces, log classifier, icons
│   │   │   ├── App.java          # Console entry point
│   │   │   ├── AppGUI.java       # Graphic entry point
│   │   │   └── Launcher.java     # Mode selector
│   │   └── resources/
│   │       ├── icons/            # Window icon (crossed swords)
│   │       └── style.css         # Parchment and leather theme
│   └── test/java/                # JUnit 5 tests
├── mvnw, mvnw.cmd                # Maven Wrapper
└── pom.xml
```

## 🔮 Future Improvements

### Gameplay
1.  **Player-chosen colours** for each character, from a palette of pre-checked accessible colours, with the side also shown in text.
2.  **Saving and loading armies** (JSON).
3.  **Survival mode** (endless waves of beasts) and **tournament mode** (bracket between several armies).
4.  **Randomised initiative**, **recovery between rounds** and **critical hits**.

### Graphic Mode: user experience
1.  **Edit or remove recruits:** change or remove a character already added, before the battle starts.
2.  **Random army button:** fill both armies with valid random characters, for a quick game.
3.  **How to play:** the game rules (racial bonuses, armour limits, round limit) in the help window, and a tooltip on each race with its special rule.
4.  **Battle controls:** pause and resume, adjustable animation speed and a round counter.
5.  **Richer end of battle:** survivors with their HP, number of rounds and total damage per army.
6.  **Remember preferences:** keep **Reduce motion** and the chosen speed for the next game.

### Console Mode
1.  **Random battle:** different armies every time, instead of always the same sample battle.
2.  **Recruit your own characters**, as in the Graphic Mode, with the same validation and clear error messages.
3.  **Rules explained at the start:** dice, racial bonuses, armour limits and how the battle ends.
4.  **Menu at the end:** play again, recruit new armies or quit.
5.  **Skip the animation:** press Enter to show the rest of the battle at once.
6.  **Option without colours**, for terminals that do not support ANSI codes.

### Accessibility
1.  **Show each line's side in text or with an icon**, not only by colour.
2.  **Announce each round to screen readers** during the battle (limited support in JavaFX, needs research).

### Interface
1.  **Health bars** instead of HP numbers.
2.  **Portraits** for each race in the recruit panels.
3.  **Portuguese and English** interface.

### Code and Delivery
1.  **Replace the Singleton with dependency injection**, to make testing easier.
2.  **Signed Windows installer** (`.msi`) and builds for macOS and Linux. A portable Windows version is already published on every release.

## 📄 License

**All rights reserved.** The code is public so it can be read and evaluated (for example, by recruiters), but it may not be copied, modified, reused or submitted as someone else's work without my written permission. See [LICENSE](LICENSE).

## 👥 Credits

*   **Developer:** Rafael Matos
*   **Academic context:** final project of the **Java Programming: OCP Certification** course at Tokio School.
*   **Requirements and concept:** Professor Arthur Esteves.
*   **Inspiration:** the fantasy world created by J. R. R. Tolkien. This is a non-commercial study project.

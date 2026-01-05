# 🧙‍♂️ Lord of the Rings: Battle for Middle-Earth

This project is a turn-based battle simulator based on J. R. R. Tolkien's legendarium, developed as a final project for the Java Programming course. The application allows the creation of two opposing armies (Heroes and Beasts) that fight, according to specific racial rules and dice mechanics.

## 🚀 Key Features

*   **Dual Execution Mode:** Choose between **Console Mode (Terminal)** for automated execution or **Graphic Mode (JavaFX)** for an interactive user experience.
*   **Army Management:** Dynamic character creation with real-time stat validation (Name, HP, and Armor).
*   **Combat Engine:** Turn-based system featuring dynamic damage calculation and permanent death logic (automatic list shifting upon casualty).
*   **Immersive Visuals:** JavaFX interface with a custom "parchment and leather" theme and color-coded logs for enhanced readability.

## 💻 Tech Stack

| Technology    | Purpose                                             |
|---------------|-----------------------------------------------------|
| **Java 21**   | Core language (LTS) with modern switch expressions. |
| **JavaFX 21** | Graphical User Interface and animations.            |
| **Maven**     | Dependency management and build lifecycle.          |
| **Lombok**    | Boilerplate reduction (Getters, Setters, Slf4j).    |
| **JUnit 5**   | Unit and Integration testing suite.                 |


## ⚔️ Game Mechanics

### Combat Logic
For each duel between a Hero and a Beast:
1.  **Attack Power Calculation:**
    *   **Heroes:** Roll two dice (0–100) and select the highest value.
    *   **Beasts:** Roll a single die (0–90).
2.  **Damage Calculation:**
    *   `Damage = Attack Power - Target Armor`.
    *   Damage is only applied if `Attack Power > Target Armor`.
3.  **Casualty Management:** When a character's HP reaches 0, they are removed from the army. Per requirements, all following units move up one position to "fill the gap."

### Special Racial Rules
*   🧝 **Elves:** Gain a **+10 offensive bonus** when fighting Orcs.
*   👣 **Hobbits:** Suffer a **-5 power penalty** when facing Trolls due to fear.
*   👹 **Orcs:** Possess overwhelming strength that **reduces opponent armor by 10%** during their strike (temporary effect).

## 🛠️ Architecture & Best Practices (S.O.L.I.D.)

The project adheres to core-Object-Oriented Programming principles:

*   **Polymorphism:** Leveraged the `Fightable` interface to allow the battle engine to process any character generically.
*   **Inheritance:** Clear hierarchical structure: `Character` -> `Hero`/`Beast` -> Specific Subclasses.
*   **Strict Encapsulation:** Private attributes, use of `Unmodifiable Lists` to protect internal collections, and data integrity enforced via custom Setters.
*   **Design Patterns:**
    *   **Singleton:** `GameController` ensures a single point of truth across both UI modes.
    *   **MVC:** Strict decoupling between Business Logic, Presentation (Console/GUI), and Orchestration.
*   **Lombok:** Used to reduce boilerplate code and improve maintainability.
*   **Unit Testing:** Full JUnit 5 test suite ensuring the integrity of combat logic and special rules.

## 🧪 Test Suite Details

The project includes 100% coverage of core business rules:
*   **CharacterTest:** Validates racial bonuses (Elf +10, Hobbit -5) and dice ranges.
*   **CharacterIntegrityTest:** Ensures HP/Armor never drops below zero.
*   **ArmyTest:** Confirms the "shift forward" logic when a character dies.
*   **BattleFlowTest:** Validates the complete battle loop from start to victory.
*   **GameControllerTest:** Tests the Singleton integrity and data validation.

## 📖 Documentation
The source code is fully documented using **Standard Javadoc** conventions.
Each class and public method contains descriptions of its purpose, parameters, and return values, ensuring high maintainability and readability.

## 📂 Project Structure

```text
senhor-dos-aneis-batalha/
├── src/
│   ├── main/
│   │   ├── java/pt/com/game/
│   │   │   ├── controller/      # GameController (Orchestration & Singleton)
│   │   │   ├── exception/       # Custom exceptions (Data Integrity & Logic)
│   │   │   ├── model/           # Core logic (Characters, Armies, Battle Engine)
│   │   │   ├── util/            # Dice & Math utilities
│   │   │   ├── view/            # UI implementations (Console & JavaFX)
│   │   │   ├── App.java         # Console Entry Point
│   │   │   ├── AppGUI.java      # Graphic Entry Point
│   │   │   └── Launcher.java    # Main JAR Launcher (Mode Selector)
│   │   └── resources/
│   │       └── style.css        # Themed parchment stylesheet
│   └── test/java/               # Unit & Integration tests (JUnit 5)
├── pom.xml                      # Maven configuration
└── README.md                    # Project documentation
```

## 📋 System Requirements

*   **Java SDK:** 21 or higher.
*   **Build Tool:** Maven 3.9+.
*   **Dependencies:** JavaFX, Lombok, JUnit 5.

## 💻 How to Run

### Via IDE (IntelliJ IDEA)
1. Open the project and let Maven download dependencies.
2. Run the `pt.com.game.Launcher` class.
3. Select the desired mode in the selector window.

### Via Maven (Command Line)
To launch the Graphic Mode directly:
```bash
mvn javafx:run
```

## 🔮 Future Roadmap
### New Game Modes
1. Survival Mode: Fight endless waves of beasts with a fixed hero army.
2. Tournament Mode: Bracket-style elimination between multiple armies.

### Gameplay & Logic Enhancements
1. Randomized Initiative: Initiative decided every turn instead of fixed order.
2. Post-Combat Recovery: Characters regenerate a percentage of health after each shift.
3. Critical Hits: Chance to double damage based on a third dice roll.

### Interface Improvements
1. Dynamic Health Bars: Visual progress bars for HP instead of text numbers.
2. Character Portraits: Visual icons for each race in the recruit panels.****


## 👥 Credits & Acknowledgments

*   **Developer:** Rafael Matos
*   **Academic Context:** Final Project for the **Java Programming: OCP Certification** course by Tokio School.
*   **Requirements & Concept:** Provided by **Professor Arthur Esteves**.
*   **Inspiration:** Based on the fantasy universe created by **J.R.R. Tolkien**.
*   **Support Tools:** Developed using IntelliJ IDEA, Maven, and JavaFX.
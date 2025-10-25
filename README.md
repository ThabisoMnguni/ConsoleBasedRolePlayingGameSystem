# ConsoleBasedRolePlayingGameSystem
This project is a text-based, menu-driven RPG built in Java. It features a persistent player save/load system using .txt files, a dynamic quest system where players can accept and complete quests, and a basic leveling/EXP system. All game quests are loaded dynamically from external data files, demonstrating a clean separation of game logic and game data.

# Java Text-Based RPG

This project is a text-based, menu-driven Role-Playing Game written in Java. It was built as a first mini-project to practice core Java concepts, object-oriented design, and file I/O.

The game features a persistent player save/load system, a dynamic quest system, and a basic leveling system.

## Features

* **Player Creation:** Create a new player and save their profile.
* **Save/Load System:** All progress (stats and active quests) is saved to a `.txt` file in the `/saves` directory. Players can load their character by name.
* **Dynamic Quest Loading:** The game loads all available quests from an external `data/main_quests.txt` file, making it easy to add or change quests without recompiling the code.
* **Quest System:** Players can view available quests, accept them into an "active" list, and complete them to earn rewards.
* **Player Stats:** Players have a level and an EXP bar, which increases upon quest completion, triggering a level-up.
* **Object-Oriented Design:** The code is logically separated into:
    * `Game.java`: The main game loop and menu logic.
    * `Player.java`: Handles all player data, stats, and quest management.
    * `Quest.java`: A base class for quest data.
    * `StoryQuest.java`: An extended class for quests that are part of the main story.

## How to Run

To run this project, you will need to have the Java Development Kit (JDK) installed.

1.  **Download the Code:**
    Clone this repository or download the `.java` files (`Game.java`, `Player.java`, `Quest.java`, `StoryQuest.java`) into a single directory.

2.  **Create the Quest Data File:**
    The game *requires* a data file to load quests.
    * Create a folder named `data` in the main directory.
    * Inside the `data` folder, create a file named `main_quests.txt`.
    * Add your quests to this file using the format specified below.

3.  **Compile the Code:**
    Open a terminal or command prompt, navigate to your project directory, and run:
    ```bash
    javac *.java
    ```

4.  **Run the Game:**
    After compiling, run the main `Game` class:
    ```bash
    java Game
    ```
    The game will start, and the `saves/` directory will be created automatically when you create your first player.

## Data File Format

The `data/main_quests.txt` file must use a specific format, with each piece of data separated by a pipe `|` character.

**Format:**
`ID|Title|Description|EXP_Reward|Item_Reward|Chapter_Number`

**Example `main_quests.txt`:**
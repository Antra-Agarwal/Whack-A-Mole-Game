# 🎯 Whack-A-Mole Game

A desktop-based **Whack-A-Mole** game developed in **Java Swing** that challenges players to score as many points as possible within a limited time. The game features normal moles, bonus moles, bombs, and a persistent high-score system, demonstrating key concepts of Object-Oriented Programming and Java GUI development.

---

## 📌 Features

- 🎮 Interactive Java Swing graphical user interface
- 🕹️ Random spawning of moles, bonus moles, and bombs
- ⏱️ 30-second countdown timer
- 🏆 High-score tracking using file serialization
- 💥 Bombs that reduce the player's score
- ⭐ Bonus moles for extra points
- 🧵 Separate game engine using multithreading
- ⚠️ Custom exception handling
- 🏗️ Object-Oriented Design using inheritance and abstraction

---

## 🛠️ Technologies Used

- Java
- Java Swing
- Object-Oriented Programming (OOP)
- Multithreading
- File Handling
- Java Serialization
- Collections Framework

---

## 📂 Project Structure

```text
whackamole/
│
├── Bomb.java
├── BonusMole.java
├── GameEngine.java
├── HighScoreException.java
├── HighScoreManager.java
├── HoleOccupant.java
├── InvalidGameStateException.java
├── Mole.java
├── PlayerScore.java
├── WhackAMoleGame.java
│
├── images/
│   ├── bomb.png
│   ├── bonus_mole.png
│   └── mole.png
│
├── scores.dat
├── Technical Documentation.pdf
└── uml_whackamole.png
```

---

## 🎯 Gameplay

- Click **Normal Moles** to earn points.
- Click **Bonus Moles** for a higher score.
- Avoid clicking **Bombs**, as they decrease your score.
- Try to achieve the highest score before the timer reaches zero.

---

## 🏗️ Object-Oriented Design

The project follows a modular Object-Oriented architecture.

```
HoleOccupant (Abstract Class)
│
├── Mole
├── BonusMole
└── Bomb
```

Other major components include:

- **GameEngine** – Controls game logic and timing.
- **WhackAMoleGame** – Manages the graphical user interface.
- **HighScoreManager** – Handles saving and loading high scores.
- **PlayerScore** – Stores player information.
- **Custom Exceptions** – Handles exceptional game conditions.

---

## 📄 Documentation

The repository also includes:

- **Technical Documentation.pdf** – Detailed project documentation.
- **uml_whackamole.png** – UML class diagram of the application.

---

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone https://github.com/Antra-Agarwal/Whack-A-Mole-Game.git
```

### 2. Open the project

Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, NetBeans, or VS Code).

### 3. Compile the project

Compile all Java source files.

### 4. Run the application

Run:

```text
WhackAMoleGame.java
```

---

## 📚 Concepts Demonstrated

- Object-Oriented Programming
- Inheritance
- Abstraction
- Polymorphism
- Exception Handling
- Java Swing GUI Development
- Event-Driven Programming
- Multithreading
- File Handling
- Serialization

---

## 🔮 Future Enhancements

- Multiple difficulty levels
- Sound effects and background music
- Animated gameplay
- Pause and resume functionality
- Leaderboard with Top 10 scores
- Improved graphics and themes

---

## 👩‍💻 Author

**Antra Agarwal**

B.Tech Computer Science Engineering

---

## 📜 License

This project is developed for educational purposes.
# **Space Invaders**


## LDTS_<12><02> - Space Invaders

## Description
Our group is developing a game titled Space Invaders. In this game, the player controls a spaceship, represented by the character 'A', which must avoid or destroy incoming asteroids, represented by the character 'M'. The spaceship can move horizontally, while the asteroids descend vertically. The player is given five lives, and each collision with an asteroid results in the loss of one life. The final score is determined by the number of asteroids the player successfully destroys. This game was developed by João Gomes(up202306716@up.pt), Afonso Araujo(up202306547@up.pt) e Pedro Meireles(up202306104@up.pt)

### IMPLEMENTED FEATURES

- Final Boss ('F')
       - An hostile ship that fires in your direction that leaves the bullet on the bottom of the screen making it impossible to touch that part of the screen without losing 1 life
- Power ups ('P', 'L')
       - Special meteors that give you diferent powers, including an extra life and bonus points for your score
- Leaderboard
       - display that shows the players with the best scores in that session, organised by highest to lowest score
- Menu
       - Interactive menu with the options to play, exit and access the leaderboard
       

### PLANNED FEATURES

- Difficulties
    - We were intended to have the choice in the main menu to do different difficulties wich would change the amount of points you would recieve for destroing meteors and final bosses, the avalability of powerups for players, the amount and the speed of each meteor
  
- Pause Menu
     - we were supposed to introduce a pause menu

### Design

#### The game in general

**Problem in context:**
We needed clarity, scalability, and ease of maintenance for our game

**Implementation:** 
These classes can be found in the following files:
[Model](space_invader/src/main/Java/com/Space_Invader/Model)
[Viewer](space_invader/src/main/Java/com/Space_Invader/Viewer)
[Controller](/space_invader/src/main/Java/com/Space_Invader/Controller)

**Consequences:**
MVC architecture is responsible for how we organized our code. This pattern divides our game into three parts: Viewer, Model and Controller.

#### Switching from the menu to the leaderboard to the game

**Problem in context:** 
We needed a design pattern that would allign with game's need for managing multiple states cleanly and efficiently.

**Implementation:**
These classes can be found in the following files: [States](space_invader/src/main/Java/com/Space_Invader/States)

**Consequences:**
- Clarity: Each state is self-contained and has well-defined responsibilities.
- Flexibility: Adding or modifying states is simple and low-risk.
- Code Reuse: State-specific behavior can be reused in different parts of the game lifecycle.
- Simplified Testing: Each state can be tested independently to ensure its behavior is correct.

#### Making different states with a lot of similarities 

**Problem in context:**
We had 3 similar states (LeaderboardState, GameState, MenuState) and we wanted flexibility for costumizing each one of them. Besides that, we wanted to reuse code to save time

**Implementation:**
[State.java](space_invader/src/main/Java/com/Space_Invader/States/State.java)
[Viewer.java](space_invader/src/main/Java/com/Space_Invader/Viewer/Viewer.java)
[Position.java](space_invader/src/main/Java/com/Space_Invader/Model/Position.java)
[Controller.java](space_invader/src/main/Java/com/Space_Invader/Controller)

**Consequences:**

- Improved Code Organization
- Flexibility
- Encapsulation of State-Specific Logic
- Reusability
- Consistency
- Ease of Testing





### DESIGN

### Mockups

![Captura de ecrã 2024-12-21 172020](https://github.com/user-attachments/assets/c3bc3629-8be0-4b44-93f5-c0e2ee9e5220)

 ![Captura de ecrã 2024-12-21 172418](https://github.com/user-attachments/assets/8872e946-6889-4edc-a2ee-77ae9f51bb83)

![Captura de ecrã 2024-12-21 175414](https://github.com/user-attachments/assets/70afba01-3f5a-4fec-b629-c69bf8159ef9)



### Features

 - Menu:
    - Simple menu that allows the player to navigate between the gameplay, the leaderboard and exit te game
    - Design pattern used: State pattern, MVC architecture
 - Leaderboard:
    - A leaderboard where you can see the top 5 score results and the name of the players that reached that score
    - Design pattern used: State pattern, MVC architecture
 - Power Ups:
    - There are two power ups in this game: Extra-life ('L') and Extra-Points ('P'). The player need to collide with these power ups so he can have them
    - Design pattern used: MVC architecture
 - Final Boss:
    - He stays around the middle of the arena and he shoots at you. He has 3 lifes, and he only goes away when you kill him. After you kill him, you receive 500 points, and another final boss is spawned.
    - Design pattern used: MVC architecture

### Patterns used and consequences

 - Factory Method
    - Factory method pattern eliminates the need to bind application-specific classes into our code. The code only needs to deal with the Product interface; therefore it can work with any user-defined ConcreteProduct classes.
 - State
    - State pattern localizes and partitions behavior for different states and makes state transitions explicit.
 - MVC Architecture
    - MVC architecture is responsible for how we organized our code. This pattern divides our game into three parts: Viewer, Model and Controller.


 ### UML Class Diagram

![space_invader_UML drawio](https://github.com/user-attachments/assets/acf70344-d33f-4676-b177-42d1f21dc6a9)

### UML Communication Diagram

#### MenuState Communication

![UML_communication_1 drawio](https://github.com/user-attachments/assets/b7b53570-79b1-421f-ade4-3d1f5d49b2cd)

#### GameState Communication

![UML_communication2 drawio](https://github.com/user-attachments/assets/90b7b4d7-ef47-4ef9-8688-d155932db8c1)

#### LeaderboardState Communication

![UML_communication3 drawio](https://github.com/user-attachments/assets/2f174ea5-b587-49a6-a49a-b333916929a6)

### Smells found in the code 

  - Duplicated code in "BulletControler" and "EnemyBulletController", this bad practice makes the code more likely to have bugs, reduces maintainability and makes testing more complex
  
  - Cases of "Magic numbers", for example in the class "Controller" there are hard-coded values this code smell makes the code harder to read, makes debugging harder and makes global adjustements 

  - The classes "BulletController" and "EnemyBulletController" also have too many dependencies making the code hard to maintain and reuse and also making it more likely to have code duplication



### TESTING

![Captura de ecrã 2024-12-24 091908](https://github.com/user-attachments/assets/d3427783-4fd1-4564-a87d-aff8bed64d33)

[mutation testin report](Documentos/index.html)





### Self Evaluation
----

-Pedro 25%

-Afonso 25%

-João 50%

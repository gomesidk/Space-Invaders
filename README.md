# **Space Invaders**

## Description

### General description

O jogo que o nosso grupo vai fazer chama-se "Space Invaders". Este consiste no jogador controlar uma nave ('A') que se tem que esquivar dos asteróides ('M') que se movem na sua direção ou disparar contra eles. A nave apenas se move horizontalmente, enquanto que os asteróides se movem verticalmente. O jogador tem apenas cinco vidas e cada colisão com um asteróide resulta na perda de uma vida. A pontuação final baseia-se na quantidade de asteróides que o jogador destruiu.

### List of features

-Final Boss ('F')
-Power ups ('P', 'L')
-Leaderboard
-Menu

### Mockups

![Captura de ecrã 2024-12-21 172020](https://github.com/user-attachments/assets/c3bc3629-8be0-4b44-93f5-c0e2ee9e5220)

 ![Captura de ecrã 2024-12-21 172418](https://github.com/user-attachments/assets/8872e946-6889-4edc-a2ee-77ae9f51bb83)

![Captura de ecrã 2024-12-21 175414](https://github.com/user-attachments/assets/70afba01-3f5a-4fec-b629-c69bf8159ef9)

## Documentation

### Problems

We tried to implement difficulties into our game using the Factory design pattern. Unfortunetly, we had trouble making the difficulty selected in the menu translate to Game State (it was passed as "easy" difficulty, no matter the difficulty selected on the menu). Also, we tried to implement a pause menu with the state pattern we already had implemented. The problem here was resuming back to how the game was. When we were on pause, and we tried to go back to the game, the game would start all over again.

### Features

 - Menu:
    - Simple menu that allows the player to navigate between the gameplay, the leaderboard and exit te game
    - Design pattern used: State pattern ,MVC architecture
 - Leaderboard:
    - A leaderboard where you can see the top 5 score results and the name of the players that reached that score
    - Design pattern used: State pattern, MVC architecture
 - Power Ups:
    - There are two power ups in this game: Extra-life ('L') and Extra-Points ('P'). The player need to collide with these power ups so he can have them
    - Design pattern used: MVC architecture
 - Final Boss:
    - He stays around the middle of the arena and he shoots at you. He has 3 lifes, and he only goes away when you kill him. After you kill him, you receive 500 points, and another final boss is spawned.
    - Design pattern used: MVC architecture
    


## Patterns used:
    - Features:
        - Clock : Observer Pattern -> Ao usar o "Observer Pattern" para criar um "clock" atribuimos uma independência a esta classe, isto é, facilita o acesso e as alterações às restantes entidades do jogo sem necessitar de alterar a lógica do "clock".

        - Power-ups : Factory Method Pattern -> Ao usar o "Factory Method Pattern" beneficiamos da sua flexibilidade e da capacidade de desacoplamento, estas características ajudam a evitar ter de instanciar diretamente todas as classes específicas e facilita também a criação de novas classes a partir de uma classe base 

    

## Mockups

![Captura de ecrã 2024-12-21 172020](https://github.com/user-attachments/assets/c3bc3629-8be0-4b44-93f5-c0e2ee9e5220)


 ![Captura de ecrã 2024-12-21 172418](https://github.com/user-attachments/assets/8872e946-6889-4edc-a2ee-77ae9f51bb83)

![Captura de ecrã 2024-12-21 172041](https://github.com/user-attachments/assets/c5cdf582-ad07-4497-b429-cce213592020)

## UML

[space_invader_UML.drawio.pdf](https://github.com/user-attachments/files/18005603/space_invader_UML.drawio.pdf)





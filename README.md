# **Space Invaders**

## Description

### General description

O jogo que o nosso grupo vai fazer chama-se "Space Invaders". Este consiste no jogador controlar uma nave ('A') que se tem que esquivar dos asteróides ('M') que se movem na sua direção ou disparar contra eles. A nave apenas se move horizontalmente, enquanto que os asteróides se movem verticalmente. O jogador tem apenas cinco vidas e cada colisão com um asteróide resulta na perda de uma vida. A pontuação final baseia-se na quantidade de asteróides que o jogador destruiu.

### List of features

-Final Boss ('F'): Fica no meio da arena, dispara contra ti e tem 3 vidas. Apenas desaparece quando o destruíres. Quando o destruíres, recebes 500 pontos, e logo a seguir aparece outro final boss para o destruíres.
-Power ups ('P', 'L'): Para os conseguires, precisas de colidir com eles. O 'P' dá-te 200 pontos extra e o 'L' dá-te uma vida extra. 
-Leaderboard: Lista das cinco melhor pontuações e o nome dos jogadores que as conseguiram.
-Menu: Menu simples que te permite navegar entre o jogo e a leaderboard e saíres do jogo
-

### Mockups

![Captura de ecrã 2024-12-21 172020](https://github.com/user-attachments/assets/c3bc3629-8be0-4b44-93f5-c0e2ee9e5220)

 ![Captura de ecrã 2024-12-21 172418](https://github.com/user-attachments/assets/8872e946-6889-4edc-a2ee-77ae9f51bb83)

![Captura de ecrã 2024-12-21 175414](https://github.com/user-attachments/assets/70afba01-3f5a-4fec-b629-c69bf8159ef9)

## Documentation


    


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





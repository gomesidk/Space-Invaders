# **Space Invaders**

## Description
O jogo que o nosso grupo vai fazer chama-se "Space Invaders". Este consiste no jogador controlar uma nave que se tem que esquivar dos asteróides que se movem na sua direção ou disparar contra eles. A nave apenas se vai mover horizontalmente, e os asteróides verticalmente (de cima para baixo). A pontuação do jogo vai ser baseada no número de naves que o jogador destruir. Como features, o jogo vai ter uma leaderboard com as 3 melhores pontuações e o nome de cada jogador que as fez, irá ter também "power-ups", que vão cair em direção do jogador. Tal como os asteróides, os power-ups vão ter que colidir com o jogador para os coletar. Como power-ups, o nosso grupo pensou em um "escudo" (por um certo período de tempo, o jogador está imune das colisões dos asteróides), "vida extra", "duplos pontos" e talvez o "disparar mais rápido".

## Features
#### Usamos clock para:
    - definir quando a velocidade e a quantidade de asteróides aumenta

### Power ups possiveis:
    - Vida extra
    - Tiros multiplos
    - Escudo protetor, ativo por tempo 
    - Multiplicador de pontos 
    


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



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
    

### Diferentes niveis de dificuldade:
#### Fácil:
    -3 Vidas
    - asteróides começam ligeiramente mais lentos
    - asteróides aceleram mais tarde no jogo
    - multiplicador de pontos = 0.5
    - power up de multiplicador de pontos duplica os pontos ganhos enquanto estiver ativo
     
#### Intermedio:
    - 2 Vidas
    - asteróides começam a uma velocidade "default"
    - asteróides aceleram no tempo "default"
    - multiplicador de pontos = x1
    - power up de multiplicador de pontos = 1.5 * pontos ganhos enquanto o power up tiver ativo
        
#### Difícil:
    - 1 Vida
    - asteróides começam ligeiramente mais rápidos
    -asteróides aceleram mais cedo
    -multiplicador de pontos por tempo = x2
    - Nenhum powerup pode ser adquirido


## Patterns used:
    - Features:
        - Clock : Observer Pattern -> Ao usar o "Observer Pattern" para criar um "clock" atribuimos uma independência a esta classe, isto é, facilita o acesso e as alterações às restantes entidades do jogo sem necessitar de alterar a lógica do "clock".

        - Power-ups : Factory Method Pattern -> Ao usar o "Factory Method Pattern" beneficiamos da sua flexibilidade e da capacidade de desacoplamento, estas características ajudam a evitar ter de instanciar diretamente todas as classes específicas e facilita também a criação de novas classes a partir de uma classe base

        - Níveis Dificuldade: Strategy Pattern -> Ao usar o "Strategy Pattern" beneficiamos da sua fléxivel e da sua capacidade de reutilização que permite aos seus objetos alterar o seu comportamento dinamicamente ao encapsular algoritmos alternativos permitindo ,posteriormente , uma escolha durante o processo de runtime 

    

## Mockups


![space_invader_menu_mockup](https://github.com/user-attachments/assets/2f3bf7b0-c014-4cc0-be36-5c61e80a82f8)

 
![Captura de ecrã 2024-11-25 040258](https://github.com/user-attachments/assets/bd106132-96ca-4fde-849f-5367752312a7)

## UML

[space_invader_UML.drawio.pdf](https://github.com/user-attachments/files/18005603/space_invader_UML.drawio.pdf)



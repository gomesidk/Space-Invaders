# **Space Invaders**

## Description
O jogo que o nosso grupo vai fazer chama-se "Space Invaders". Ele consiste no jogador controlar uma nave que se tem que esquivar dos asteróides em direção dela ou disparar contra eles. A nave apenas se vai mover horizontalmente, e os asteróides apenas se vão mexer verticalmente (de cima para baixo). A pontuação do jogo vai ser baseada no número de naves que o jogador destruir. Como features, o jogo vai ter uma leaderboard com as 3 melhores pontuações e o nome de cada jogador que as fez, power-ups, que vão cair em direção ao jogador, tal como os asteróides e as power-ups vão ter que colidir com o jogador para ele as conseguir ter. Como power-ups, o nosso grupo pensou em escudo (por um certo período de tempo, o jogador está imune das colisões dos asteróides), vida extra, duplos pontos e talvez o disparar mais rápido. Para além disso, caso tudo corra bem e o nosso grupo ainda tenha tempo, também pensámos em fazer certos checkpoints, em que a cada determinado número de tempo, aparecesse-se um "final boss", no qual seria uma nave inimiga capaz de disparar contra ti, e apenas um tiro não chegaria para a destruir. Também esperamos conseguir fazer 3 dificuldades diferentes, em que haveria mais asteróides, menos vidas por jogo, e as naves inimigas (o "final boss") seriam mais difíceis de destruir.

## Features
#### Usamos clock para:
    - calcular a pontuação
    - defenir checkpoints para possivel "Bosses"
    - defenir quando a velocidade e quantidade dos astroids aumenta e por quanto aumenta

### Power ups possiveis:
    - Vida extra
    - Tiros multiplos
    - Escudo protetor, ativo por tempo ou ate algum astroid/ tiro(dos bosses) atingir a nossa nave
    - Multiplicador de pontos 
    

### Diferentes niveis de dificuldade:
#### Fácil:
    -3 Vidas
    - cada minuto aparece um boss
    - astroids começam ligeiramente menos veloses
    - astroids aceleram mais tarde no jogo
    - multiplicador de pontos por tempo = 0.5
    - power up de multiplicador de pontos duplica os pontos ganhos enquanto o power up tiver ativo
    - Todos os power ups estam disponiveis para obter atraves da destruicao de um astroid especial(mesmo com as 3 vidas, se uma vida extra for conseguida atraves de um power up, a nave ganhará 1 vida ficando com 4 no total com um maximo de 5 vidas)
     
#### Intermedio:
    - 2 Vidas
    - A cada 45 segundos aparece um boss
    - astroids começam a uma velocidade "default"
    - astroids aceleram no tempo "default"
    - multiplicador de pontos por tempo = x1
    - power up de multiplicador de pontos = 1.5 * pontos ganhos enquanto o power up tiver ativo
    - Todos os power ups estam disponiveis para obter atraves da destruicao de um astroid especial (mesmo com as 2 vidas, se uma vida extra for conseguida atraves de um power up, a nave ganhará 1 vida ficando com 3 no total com um maximo de 3 vidas)
    
    
            
#### Difícil:
    - 1 Vida
    - A cada 30 segundos aparece um boss
    - astroids começa, ligeiramente mais veloses
    -astroid aceleram mais cedo
    -multiplicador de pontos por tempo = x2
    - Nenhum powerup pode ser adequirido


## Patterns used:
    - Features:
        - Clock : Observer Pattern -> Desvantagens: 1) Dependência implícita entre "Subjects" e "Observers"
                                                    2) Problemas de Desempenho em sistemas com muitos "Observers"

        - Power-ups : Factory Method Pattern -> Desvantagens: 1) Aumento da complexidade do código
                                                              2) Dificuldade em lidar com lógico complexa de criação

        - Níveis Dificuldade: Strategy Pattern -> Desvantagens: 1) Aumento do número de Classes
                                                                2) Dificuldade em garantir a compatibilidade entre estratégias e o contexto
    







## Implementações usadas e o porque de as escolhermos?
Para o desenvolvimento do jogo Space Invaders em Java, uma combinação de princípios de programação orientada a objetos (OOP), padrões de design e boas práticas de desenvolvimento de jogos é ideal para garantir um código organizado e escalável. Diagramas UML devem ser usados na fase de planejamento para visualizar as relações entre as classes, como Player, Alien, Bullet e Game, garantindo que o design seja claro. Conceitos de OOP, como herança e polimorfismo, permitem a gestão eficiente de comportamentos compartilhados entre os objetos do jogo, enquanto a encapsulação garante que o estado interno de cada objeto seja protegido. O padrão Singleton é útil para a classe Game, garantindo que haja apenas uma instância do jogo, e o padrão Factory pode ser usado para criar diferentes tipos de aliens. Um loop de jogo com programação orientada a eventos facilitará a atualização em tempo real do jogo e o tratamento de entradas do usuário, enquanto a detecção de colisões será essencial para determinar as interações entre objetos, como tiros e aliens. Usar Javadoc para documentação vai melhorar a legibilidade e manutenção do código. Para renderização e animação, Java Swing ou JavaFX são ferramentas adequadas para gerenciar gráficos. Implementar testes unitários para a lógica do jogo, como detecção de colisões e movimento, garantirá que as funcionalidades principais funcionem corretamente. Essa combinação de abordagens garante uma arquitetura de jogo limpa, eficiente e fácil de expandir no futuro.

## Mockups


![space_invader_menu_mockup](https://github.com/user-attachments/assets/2f3bf7b0-c014-4cc0-be36-5c61e80a82f8)

 
![Captura de ecrã 2024-11-25 040258](https://github.com/user-attachments/assets/bd106132-96ca-4fde-849f-5367752312a7)

## UML
Por favor abrir com o draw.io

https://drive.google.com/file/d/1LEke5UG6oC-gtU3c5pZQKvpV9cl9EcI5/view?usp=sharing

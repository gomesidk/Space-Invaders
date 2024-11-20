# **Space Invaders**
 .   *     .       *    .🌙      *    .  *    *     *   ☄️.    *      *    .      🌍*      .     .    *   💫 *    .      *      .     .  *.       ✨ *    .  *     🌑       .    *    ☄️     *    .  *     🌕  .    *    .  *  .      *    .      *.    *     *   .  . *
## Description
O jogo que o nosso grupo vai fazer chama-se "Space Invaders". Ele consiste no jogador controlar uma nave que se tem que esquivar dos asteróides em direção dela ou disparar contra eles. A nave apenas se vai mover horizontalmente, e os asteróides apenas se vão mexer verticalmente (de cima para baixo). A pontuação do jogo vai ser baseada no tempo que o jogador esteve vivo. Como features, o jogo vai ter uma leaderboard com as 3 melhores pontuações e o nome de cada jogador que as fez, power-ups, que vão cair em direção ao jogador, tal como os asteróides e as power-ups vão ter que colidir com o jogador para ele as conseguir ter. Como power-ups, o nosso grupo pensou em escudo (por um certo período de tempo, o jogador está imune das colisões dos asteróides), vida extra, duplos pontos e talvez o disparar mais rápido. Para além disso, caso tudo corra bem e o nosso grup ainda tenha tempo, também pensámos em fazer certos checkpoints, em que a cada determinado número de tempo, aparecesse-se um "final boss", no qual seria uma nave inimiga capaz de disparar contra ti, e apenas um tiro não chegaria para a destruir. Também esperamos conseguir fazer 3 dificuldades diferentes, em que haveria mais asteróides, menos vidas por jogo, e as naves inimigas (o "final boss") seriam mais difíceis de destruir.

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


### Patterns used:

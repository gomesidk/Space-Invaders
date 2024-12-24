# **Space Invaders**


## LDTS_<12><02> - Space Invaders

## Descricao
O jogo que o nosso grupo vai fazer chama-se "Space Invaders". Este consiste no jogador controlar uma nave ('A') que se tem que esquivar dos asteróides ('M') que se movem na sua direção ou disparar contra eles. A nave apenas se move horizontalmente, enquanto que os asteróides se movem verticalmente. O jogador tem apenas cinco vidas e cada colisão com um asteróide resulta na perda de uma vida. A pontuação final baseia-se na quantidade de asteróides que o jogador destruiu. Este jogo foi desenvolvido por João Gomes(email), Afonso Araujo(email)

### IMPLEMENTED FEATURES

- Final Boss ('F')
- Power ups ('P', 'L')
- Leaderboard
- Menu

### PLANNED FEATURES

> This section is similar to the previous one but should list the features that are not yet implemented. Instead of screenshots you should include GUI mock-ups for the planned features.


### DESIGN

### Mockups

![Captura de ecrã 2024-12-21 172020](https://github.com/user-attachments/assets/c3bc3629-8be0-4b44-93f5-c0e2ee9e5220)

 ![Captura de ecrã 2024-12-21 172418](https://github.com/user-attachments/assets/8872e946-6889-4edc-a2ee-77ae9f51bb83)

![Captura de ecrã 2024-12-21 175414](https://github.com/user-attachments/assets/70afba01-3f5a-4fec-b629-c69bf8159ef9)



### Problems
- Difficulties
   - We tried to have three different difficulties: easy, medium and hard. The problem was passing the value of the difficulty from the menu state to the game state
   - Design pattern used: Factory method pattern
- Pause Menu
   - We tried to have a pause menu, but we had trouble resuming the game state the same way it was when the player paused the game
   - Design pattern use: State pattern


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

- Screenshot of coverage report.
- Link to mutation testing report.
- [mutation testin report](Documentos/index.html)
[Uploading index.html…]()<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html;charset=UTF-8">
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>

<h1>Pit Test Coverage Report</h1>

<h3>Project Summary</h3>
<table>
    <thead>
        <tr>
            <th>Number of Classes</th>
            <th>Line Coverage</th>
            <th>Mutation Coverage</th>
            <th>Test Strength</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>38</td>
 <td>55% <div class="coverage_bar"><div class="coverage_complete width-55"></div><div class="coverage_legend">351/638</div></div></td>
            <td>36% <div class="coverage_bar"><div class="coverage_complete width-36"></div><div class="coverage_legend">133/368</div></div></td>
            <td>79% <div class="coverage_bar"><div class="coverage_complete width-79"></div><div class="coverage_legend">133/168</div></div></td>
        </tr>
    </tbody>
</table>


<h3>Breakdown by Package</h3>
<table>
    <thead>
        <tr>
            <th>Name</th>
            <th>Number of Classes</th>
            <th>Line Coverage</th>
            <th>Mutation Coverage</th>
            <th>Test Strength</th>
        </tr>
    </thead>
    <tbody>

        <tr>
            <td><a href="./com.Space_Invader/index.html">com.Space_Invader</a></td>
            <td>1</td>
 <td><div class="coverage_percentage">15% </div><div class="coverage_bar"><div class="coverage_complete width-15"></div><div class="coverage_legend">4/27</div></div></td>
            <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/14</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">0/0</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Controller/index.html">com.Space_Invader.Controller</a></td>
            <td>1</td>
 <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">4/4</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">1/1</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">1/1</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Controller.Game/index.html">com.Space_Invader.Controller.Game</a></td>
            <td>8</td>
 <td><div class="coverage_percentage">63% </div><div class="coverage_bar"><div class="coverage_complete width-63"></div><div class="coverage_legend">172/273</div></div></td>
            <td><div class="coverage_percentage">45% </div><div class="coverage_bar"><div class="coverage_complete width-45"></div><div class="coverage_legend">70/154</div></div></td>
            <td><div class="coverage_percentage">70% </div><div class="coverage_bar"><div class="coverage_complete width-70"></div><div class="coverage_legend">70/100</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Controller.Menu/index.html">com.Space_Invader.Controller.Menu</a></td>
            <td>2</td>
 <td><div class="coverage_percentage">19% </div><div class="coverage_bar"><div class="coverage_complete width-19"></div><div class="coverage_legend">4/21</div></div></td>
            <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/15</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">0/0</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Gui/index.html">com.Space_Invader.Gui</a></td>
            <td>1</td>
 <td><div class="coverage_percentage">52% </div><div class="coverage_bar"><div class="coverage_complete width-52"></div><div class="coverage_legend">30/58</div></div></td>
            <td><div class="coverage_percentage">18% </div><div class="coverage_bar"><div class="coverage_complete width-18"></div><div class="coverage_legend">7/38</div></div></td>
            <td><div class="coverage_percentage">88% </div><div class="coverage_bar"><div class="coverage_complete width-88"></div><div class="coverage_legend">7/8</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Model/index.html">com.Space_Invader.Model</a></td>
            <td>2</td>
 <td><div class="coverage_percentage">55% </div><div class="coverage_bar"><div class="coverage_complete width-55"></div><div class="coverage_legend">18/33</div></div></td>
            <td><div class="coverage_percentage">57% </div><div class="coverage_bar"><div class="coverage_complete width-57"></div><div class="coverage_legend">16/28</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">16/16</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Model.Game.Arena/index.html">com.Space_Invader.Model.Game.Arena</a></td>
            <td>3</td>
 <td><div class="coverage_percentage">47% </div><div class="coverage_bar"><div class="coverage_complete width-47"></div><div class="coverage_legend">37/79</div></div></td>
            <td><div class="coverage_percentage">28% </div><div class="coverage_bar"><div class="coverage_complete width-28"></div><div class="coverage_legend">12/43</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">12/12</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Model.Game.Elements/index.html">com.Space_Invader.Model.Game.Elements</a></td>
            <td>3</td>
 <td><div class="coverage_percentage">97% </div><div class="coverage_bar"><div class="coverage_complete width-97"></div><div class="coverage_legend">28/29</div></div></td>
            <td><div class="coverage_percentage">88% </div><div class="coverage_bar"><div class="coverage_complete width-88"></div><div class="coverage_legend">7/8</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">7/7</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Model.Menu/index.html">com.Space_Invader.Model.Menu</a></td>
            <td>1</td>
 <td><div class="coverage_percentage">22% </div><div class="coverage_bar"><div class="coverage_complete width-22"></div><div class="coverage_legend">4/18</div></div></td>
            <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/18</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">0/0</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.States/index.html">com.Space_Invader.States</a></td>
            <td>4</td>
 <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/25</div></div></td>
            <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/12</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">0/0</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Viewer/index.html">com.Space_Invader.Viewer</a></td>
            <td>1</td>
 <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">8/8</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">4/4</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">4/4</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Viewer.Game/index.html">com.Space_Invader.Viewer.Game</a></td>
            <td>9</td>
 <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">42/42</div></div></td>
            <td><div class="coverage_percentage">80% </div><div class="coverage_bar"><div class="coverage_complete width-80"></div><div class="coverage_legend">16/20</div></div></td>
            <td><div class="coverage_percentage">80% </div><div class="coverage_bar"><div class="coverage_complete width-80"></div><div class="coverage_legend">16/20</div></div></td>
        </tr>

        <tr>
            <td><a href="./com.Space_Invader.Viewer.Menu/index.html">com.Space_Invader.Viewer.Menu</a></td>
            <td>2</td>
 <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/21</div></div></td>
            <td><div class="coverage_percentage">0% </div><div class="coverage_bar"><div class="coverage_complete width-0"></div><div class="coverage_legend">0/13</div></div></td>
            <td><div class="coverage_percentage">100% </div><div class="coverage_bar"><div class="coverage_complete width-100"></div><div class="coverage_legend">0/0</div></div></td>
        </tr>

     </tbody>
</table>
<br/>



<hr/>

Report generated by <a href='https://pitest.org'>PIT</a> 1.15.0

<br/>
<br/>

Enhanced functionality available at <a href='https://www.arcmutate.com/'>arcmutate.com</a>

</body>
</html>

falta isto


### Self Evaluation
----

-Pedro %
-Afonso %
-João %

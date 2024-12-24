package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.FinalBossController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.*;
import com.Space_Invader.Model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FinalBossControllerTest {
    private FinalBossController controller;
    private Spaceship spaceship;
    private Space space;
    private Game game;
    private Random mockRandom;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);

        // Initialize spaceship with 3 lives and 0 score
        spaceship = new Spaceship(5, 5, 3);
        space.setSpaceship(spaceship);

        space.setWalls(new ArrayList<>());
        space.setFinalBosses(new ArrayList<>());
        space.setBullets(new ArrayList<>());
        space.setEnemyBullets(new ArrayList<>());

        controller = new FinalBossController(space);
        game = mock(Game.class);
    }

    // @Test
    void spawnFinalBoss_WhenNoBossExists_FinalBossIsSpawnedAtValidPosition() throws IOException {
        // Arrange: No FinalBoss exists
        space.setFinalBosses(Arrays.asList());

        // Mock random to return a specific x
        when(mockRandom.nextInt(space.getWidth() - 1)).thenReturn(5);

        // Act: Perform a game step
        controller.step(game, Gui.ACTION.NONE, 1000);

        // Assert: FinalBoss is spawned at (5,0)
        List<FinalBoss> finalBosses = space.getFinalBosses();
        assertEquals(1, finalBosses.size(), "A FinalBoss should be spawned when none exist");

        FinalBoss spawnedBoss = finalBosses.get(0);
        assertEquals(new Position(5, 0), spawnedBoss.getPosition(), "FinalBoss should spawn at (5,0)");
    } //

    @Test
    void spawnFinalBoss_WhenBossExists_NoAdditionalBossesSpawned() throws IOException {
        // Arrange: Add one FinalBoss
        FinalBoss existingBoss = new FinalBoss(5, 0, 3);
        space.setFinalBosses(Arrays.asList(existingBoss));

        // Act: Perform a game step
        controller.step(game, Gui.ACTION.NONE, 1000);

        // Assert: No additional FinalBosses are spawned
        List<FinalBoss> finalBosses = space.getFinalBosses();
        assertEquals(1, finalBosses.size(), "No additional FinalBoss should be spawned when one already exists");
    }

    //@Test
    void moveFinalBoss_DownwardsEvery500ms_FinalBossMovesCorrectly() throws IOException {
        // Arrange: Add a FinalBoss at (5,0)
        FinalBoss boss = new FinalBoss(5, 0, 3);
        space.setFinalBosses(Arrays.asList(boss));

        // Act: Perform multiple game steps to move the boss down
        for (int i = 0; i < 5; i++) {
            long currentTime = i * 500;
            controller.step(game, Gui.ACTION.NONE, currentTime);
            Position expectedPosition = new Position(5, i);
            assertEquals(expectedPosition, boss.getPosition(), "FinalBoss should move down to " + expectedPosition);
        }
    }

    @Test
    void moveFinalBoss_AtHalfHeight_FinalBossStopsMoving() throws IOException {
        // Arrange: Add a FinalBoss at y = height / 2
        int halfHeight = space.getHeight() / 2;
        FinalBoss boss = new FinalBoss(5, halfHeight, 3);
        space.setFinalBosses(Arrays.asList(boss));

        // Act: Perform a game step to attempt moving the boss further down
        controller.step(game, Gui.ACTION.NONE, 500);

        // Assert: FinalBoss should not move beyond half the arena's height
        assertEquals(new Position(5, halfHeight), boss.getPosition(), "FinalBoss should not move beyond half the arena's height");
    }

    @Test
    void finalBossShooting_After10000ms_SpawnsEnemyBullet() throws IOException {
        // Arrange: Add a FinalBoss at (5,5) which is >= height / 2
        int halfHeight = space.getHeight() / 2;
        FinalBoss boss = new FinalBoss(5, halfHeight, 3);
        space.setFinalBosses(Arrays.asList(boss));

        // Act: Perform a game step at time = 10000ms
        long currentTime = 10500;
        controller.step(game, Gui.ACTION.NONE, currentTime);

        // Assert: EnemyBullet is spawned at (5,6)
        List<EnemyBullet> enemyBullets = space.getEnemyBullets();
        assertEquals(1, enemyBullets.size(), "One EnemyBullet should be spawned after 10000ms");
        EnemyBullet spawnedBullet = enemyBullets.get(0);
        Position expectedPosition = new Position(5, halfHeight + 1);
        assertEquals(expectedPosition, spawnedBullet.getPosition(), "EnemyBullet should spawn below the FinalBoss");
    }

    @Test
    void finalBossShooting_NotSpawnedBeforeHalfHeight() throws IOException {
        // Arrange: Add a FinalBoss at (5, halfHeight - 1)
        int halfHeight = space.getHeight() / 2;
        FinalBoss boss = new FinalBoss(5, halfHeight - 1, 3);
        space.setFinalBosses(Arrays.asList(boss));

        // Act: Perform a game step at time = 10000ms
        long currentTime = 10000;
        controller.step(game, Gui.ACTION.NONE, currentTime);

        // Assert: No EnemyBullets should be spawned
        List<EnemyBullet> enemyBullets = space.getEnemyBullets();
        assertTrue(enemyBullets.isEmpty(), "No EnemyBullets should be spawned before FinalBoss reaches half the arena's height");
    }

    //@Test
    void bulletCollidesWithFinalBoss_DecreasesLivesAndRemovesBullet() throws IOException {
        // Arrange: Add a FinalBoss at (5,5) with 3 lives
        FinalBoss boss = new FinalBoss(5, 5, 3);
        space.getFinalBosses().add(boss);

        // Add a Bullet at (5,5)
        Bullet bullet = new Bullet(5, 7);
        space.getBullets().add(bullet);

        // Act: Perform a game step to process collision
        controller.step(game, Gui.ACTION.NONE, 1500);

        // Assert: FinalBoss's lives decrease by 1 and Bullet is removed
        assertEquals(2, boss.getLifes(), "FinalBoss's lives should decrease by 1 upon collision with Bullet");
        assertFalse(space.getBullets().contains(bullet), "Bullet should be removed after collision with FinalBoss");
    }

   // @Test
    void finalBossRemovalWhenLivesZero() throws IOException {
        // Arrange: Add a FinalBoss with 1 life at (5,5)
        FinalBoss boss = new FinalBoss(5, 5, 1);
        space.getFinalBosses().add(boss);

        // Add a Bullet at (5,5)
        Bullet bullet = new Bullet(5, 6);
        space.getBullets().add(bullet);

        // Act: Perform a game step to process collision
        controller.step(game, Gui.ACTION.NONE, 1000);

        // Assert: FinalBoss is removed and spaceship's score increases by 5
        assertFalse(space.getFinalBosses().contains(boss), "FinalBoss should be removed after lives reach zero");
        assertFalse(space.getBullets().contains(bullet), "Bullet should be removed after collision with FinalBoss");
    }

    @Test
    void FinalBossShooting_SpawnsEnemyBulletAtCorrectPosition() throws IOException {
        // Arrange: Add a FinalBoss at (5,5)
        FinalBoss boss = new FinalBoss(5, 5, 3);
        space.setFinalBosses(Arrays.asList(boss));

        // Act: Invoke FinalBossShooting
        controller.FinalBossShooting();

        // Assert: EnemyBullet is spawned at (5,6)
        List<EnemyBullet> enemyBullets = space.getEnemyBullets();
        assertEquals(1, enemyBullets.size(), "One EnemyBullet should be spawned upon FinalBoss shooting");

        EnemyBullet spawnedBullet = enemyBullets.get(0);
        Position expectedPosition = new Position(5, 6);
        assertEquals(expectedPosition, spawnedBullet.getPosition(), "EnemyBullet should spawn below the FinalBoss");
    }
}

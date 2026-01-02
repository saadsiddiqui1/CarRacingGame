/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carracinggame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


/**
 *
 * @author LAPTOP
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.imageio.ImageIO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.imageio.ImageIO;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    public static Image playerCarImg;
    public static Image[] enemyImages = new Image[3];
    private Random rand = new Random();
    
    

    private javax.swing.Timer timer;                  
    private PlayerCar player;
    private ArrayList<EnemyCar> enemies = new ArrayList<>();
    private int score = 0;

    private PriorityQueue<Integer> ranking = new PriorityQueue<>(Collections.reverseOrder());

    int lineOffset = 0;
    int[] lanes = {80, 150, 220, 290};

    private int enemySpawnTimer = 0;
    private static final int SPAWN_DELAY = 100;
  

    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);

        player = new PlayerCar(150, 500);
        loadImages();

        timer = new javax.swing.Timer(20, this);      
        timer.start();

        spawnMultipleEnemies(3);
    }

    private void loadImages() {
        try {
            playerCarImg = ImageIO.read(getClass().getResourceAsStream("/player_car.png"));

            enemyImages = new Image[3];
            enemyImages[0] = ImageIO.read(getClass().getResourceAsStream("/enemy1.png"));
            enemyImages[1] = ImageIO.read(getClass().getResourceAsStream("/enemy2.png"));
            enemyImages[2] = ImageIO.read(getClass().getResourceAsStream("/enemy3.png"));

        } catch (Exception e) {
            System.out.println("Image load error: " + e.getMessage());
            e.printStackTrace();
        }
    }

private void spawnMultipleEnemies(int count) {
    ArrayList<Integer> usedLanes = new ArrayList<>();

    for (int i = 0; i < count; i++) {
        ArrayList<Integer> availableLanes = new ArrayList<>();

        // Safe lanes dhundho
        for (int lane : lanes) {
            if (usedLanes.contains(lane)) continue;

            boolean tooClose = false;
            for (EnemyCar e : enemies) {
                if (Math.abs(e.x - lane) < 90 && e.y > -600 && e.y < 800) {
                    tooClose = true;
                    break;
                }
            }
            if (!tooClose) {
                availableLanes.add(lane);
            }
        }

      
        if (availableLanes.isEmpty()) continue;

      
        int chosenLane = availableLanes.get(rand.nextInt(availableLanes.size()));
        usedLanes.add(chosenLane);

        Image img = enemyImages[rand.nextInt(enemyImages.length)];

        int yOffset = i * 220;
        enemies.add(new EnemyCar(chosenLane, -200 - yOffset, img));
    }
}

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.GRAY);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.DARK_GRAY);
        g.fillRect(50, 0, 300, 700);

        // Road lines animation
        g.setColor(Color.WHITE);
        lineOffset += 5;
        if (lineOffset > 40) lineOffset = 0;
        for (int y = -40 + lineOffset; y < 700; y += 80) {
            g.fillRect(195, y, 10, 40);
        }

        player.draw(g);
        for (EnemyCar e : enemies) {
            e.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 22));
        g.drawString("Score: " + score, 130, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.move();

        Iterator<EnemyCar> it = enemies.iterator();
        while (it.hasNext()) {
            EnemyCar ec = it.next();
            ec.move();

            if (player.collides(ec)) {
                timer.stop();
                ranking.add(score);
                showGameOver();
                return;
            }

            if (ec.y > getHeight() + 200) {
                it.remove();
                score++;
            }
        }

        enemySpawnTimer++;
        if (enemySpawnTimer >= SPAWN_DELAY) {
            enemySpawnTimer = 0;
          int carsInWave = 2 + rand.nextInt(3);
            spawnMultipleEnemies(carsInWave);
        }

        repaint();
    }

    void showGameOver() {
        String msg = "GAME OVER!\nScore: " + score + "\n\nTop 5 Scores:\n";
        int rank = 0;
        for (int s : ranking) {
            msg += (++rank) + ". " + s + "\n";
            if (rank == 5) break;
        }
        JOptionPane.showMessageDialog(this, msg, "Game Over", JOptionPane.PLAIN_MESSAGE);
        System.exit(0);
    }

    // Key Listeners
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:  player.left = true;   break;
            case KeyEvent.VK_RIGHT: player.right = true;  break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:        player.up = true;     break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:     player.down = true;    break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:  player.left = false;  break;
            case KeyEvent.VK_RIGHT: player.right = false; break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:     player.up = false;    break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:     player.down = false;   break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}







/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carracinggame;

import com.mycompany.carracinggame.EnemyCar;
import java.awt.*;

class PlayerCar extends Car {

    boolean left = false;
    boolean right = false;
    boolean up = false;
    boolean down = false;

    int speed = 5;

    PlayerCar(int x, int y) {
        super(x, y);
        this.width = 80;
        this.height = 140;
    }


@Override
void draw(Graphics g) {
    g.drawImage(GamePanel.playerCarImg, x, y, width, height, null);
}

    void move() {

        // Move left-right
        if (left && x > 60) x -= speed;
        if (right && x < 300) x += speed;

        if (up && y > 0) y -= speed;       // move up
        if (down && y < 600) y += speed;  // move down
   
}

boolean collides(EnemyCar e) {
    double playerCenterX = x + width / 2.0;
    double playerCenterY = y + height / 2.0;
    double enemyCenterX = e.x + e.width / 2.0;
    double enemyCenterY = e.y + e.height / 2.0;
    
    double dx = Math.abs(playerCenterX - enemyCenterX);
    double dy = Math.abs(playerCenterY - enemyCenterY);
    
    if (dx > 50 || dy > 120) {
        return false;
    }
    
   
    int paddingX = 32;  
    int paddingY = 25;  
    
    Rectangle playerHitbox = new Rectangle(
        x + paddingX, 
        y + paddingY, 
        width - (2 * paddingX), 
        height - (2 * paddingY)
    );
    
    Rectangle enemyHitbox = new Rectangle(
        e.x + paddingX, 
        e.y + paddingY, 
        e.width - (2 * paddingX), 
        e.height - (2 * paddingY)
    );
    
    boolean hit = playerHitbox.intersects(enemyHitbox);
    
    if (hit) {
        System.out.println("REAL CRASH! Player center: (" + playerCenterX + "," + playerCenterY + ") Enemy center: (" + enemyCenterX + "," + enemyCenterY + ")");
    }
    
if (dx < 60) {
    System.out.println("Close call! dx=" + dx + " dy=" + dy);
}
    
    return hit;
}

}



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

import java.awt.Image;

public class EnemyCar {

    int x, y;
    int width = 100, height = 200;
    int speed = 5;  

    Image img;

    public EnemyCar(int x, int y, Image img) {
        this.x = x;
        this.y = y;
        this.img = img;
    }

    public void move() {
        y += speed;
    }

    public void draw(Graphics g) {
        g.drawImage(img, x, y, width, height, null);
    }
}





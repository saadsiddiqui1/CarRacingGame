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
abstract class Car {
int x, y;
int width = 40, height = 70;


Car(int x, int y) {
this.x = x;
this.y = y;
}


abstract void draw(Graphics g);
}
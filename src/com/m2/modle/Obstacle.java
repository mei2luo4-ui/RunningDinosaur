package com.m2.modle;

import com.m2.view.BackgroundImage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

public class Obstacle {
    public int x, y;
    public BufferedImage image;
    private BufferedImage stone;
    private BufferedImage cacti;
    private int speed;

    public Obstacle(){
        try{
            stone = ImageIO.read(new File("image/石头.png"));
            cacti = ImageIO.read(new File("image/仙人掌.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Random r = new Random();
        if(r.nextInt(2) == 1){
            image = stone;
        }
        else{
            image = cacti;
        }

        x = 800;
        y = 200 - image.getHeight();
        speed = BackgroundImage.SPEED;
    }

    public void move(){
        x -= speed;
    }

    public boolean isAlive(){
        return x > -image.getWidth();
    }

    public Rectangle getBounds(){
        if(image == cacti){
            return new Rectangle(x + 7, y, 15, image.getHeight());
        }
        else{
            return new Rectangle(x + 5, y + 4, 23, 21);
        }
    }
}

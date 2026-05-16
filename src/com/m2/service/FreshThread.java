package com.m2.service;

import com.m2.view.GamePanel;
import com.m2.view.MainFrame;
import com.m2.view.ScoreDialog;

import java.awt.*;

public class FreshThread extends Thread{

    public static final int FRESH = 20;
    GamePanel p;

    public FreshThread(GamePanel p){
        this.p = p;
    }

    public void run(){
        while(!p.isFinish()) {
            p.repaint();
            try{
                Thread.sleep(FRESH);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        Container c = p.getParent();
        while(!(c instanceof MainFrame)){
            c = c.getParent();
        }
        MainFrame frame = (MainFrame) c;
        new ScoreDialog(frame);
        frame.restart();
    }
}

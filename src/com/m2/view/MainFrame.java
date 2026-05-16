package com.m2.view;

import com.m2.service.ScoreRecorder;
import com.m2.service.Sound;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainFrame extends JFrame {

    public MainFrame(){
        restart();
        setBounds(340,150,820,260);
        setTitle("奔跑吧！小恐龙！");
        Sound.background();
        ScoreRecorder.init();
        addListener();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void restart(){
        Container c = getContentPane();
        c.removeAll();
        GamePanel panel = new GamePanel();
        c.add(panel);
        addKeyListener(panel);
        c.validate();
    }

    private void addListener(){
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                ScoreRecorder.saveScore();
            }
        });
    }

}

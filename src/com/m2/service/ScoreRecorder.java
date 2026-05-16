package com.m2.service;

import java.awt.image.BufferedImage;
import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class ScoreRecorder {
    private static final String SCOREFILE = "data/source";
    private static int scores[] = new int[3];

    public static void init(){
        File f = new File(SCOREFILE);
        if(!f.exists()){
            try{
                f.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return;
        }
        FileInputStream fis = null;
        InputStreamReader isr = null;
        BufferedReader br = null;
        try{
            fis = new FileInputStream(f);
            isr = new InputStreamReader(fis);
            br = new BufferedReader(isr);
            String value = br.readLine();
            if(!(value == null || "".equals(value))){
                String vs[] = value.split(",");
                if(vs.length < 3){
                    Arrays.fill(scores, 0);
                }
                else{
                    for(int i = 0; i < 3; i++){
                        scores[i] = Integer.parseInt(vs[i]);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            try{
                if(br != null) br.close();
                else if(isr != null) isr.close();
                else if(fis != null) fis.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void saveScore(){
        String value = scores[0] + "," + scores[1] + "," + scores[2];
        FileOutputStream fos = null;
        OutputStreamWriter osw = null;
        BufferedWriter bw = null;
        try{
            fos = new FileOutputStream(SCOREFILE);
            osw = new OutputStreamWriter(fos);
            bw = new BufferedWriter(osw);
            bw.write(value);
            bw.flush();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally{
            try{
                if(bw != null) bw.close();
                else if(osw != null) osw.close();
                else if(fos != null) fos.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void addNewScore(int score){
        int tmp[] = Arrays.copyOf(scores, 4);
        tmp[3] = score;
        Arrays.sort(tmp);
        scores = Arrays.copyOfRange(tmp, 1, 4);
    }

    public static int[] getScores(){
        return scores;
    }
}

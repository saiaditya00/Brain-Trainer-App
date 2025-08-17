package com.example.braintrainerapp;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
   Button button0,button1,button2,button3,reset;
    TextView sumText;
    TextView textCorrect,textScore,textTimer;



    int Location;
    int score=0;
    int numberOfGames=0;



    List list = new ArrayList();

    public void chooseAnswer(View view){

        if(view.getTag().toString().equals(String.valueOf(Location))){
            textCorrect.setText("Correct!!");
            score++;
        }else{
            textCorrect.setText("Wrong!!");

        }
        numberOfGames++;

        textScore.setText(score + "/" + numberOfGames);

        newQuestion();

    }

    public void reset(View view){
        score = 0;
        numberOfGames = 0;
        textTimer.setText("30s");
        textScore.setText(score + "/" + numberOfGames);
        newQuestion();
        reset.setVisibility(View.INVISIBLE);

        CountDownTimer countDownTimer = new CountDownTimer(30100,1000) {
            @Override
            public void onFinish() {
                textCorrect.setText("Done");
                reset.setVisibility(View.VISIBLE);
                button0.setEnabled(false);
                button1.setEnabled(false);
                button2.setEnabled(false);
                button3.setEnabled(false);


            }

            @Override
            public void onTick(long millisUntilFinished) {
                textTimer.setText(String.valueOf(millisUntilFinished/1000)+"s");
                button0.setEnabled(true);
                button1.setEnabled(true);
                button2.setEnabled(true);
                button3.setEnabled(true);


            }
        }.start();


    }


    public void newQuestion(){
        Random random = new Random();
        int number1 = random.nextInt(21);
        int number2 = random.nextInt(21);
        sumText.setText(number1 + " + " + number2);
        Location = random.nextInt(4);
        list.clear();


        for(int i=0; i <= 4;i++){
            int corrct = number1 + number2;
            if(i == Location){
                list.add(corrct);


            }else {
                int wrong = random.nextInt(41);
                while(wrong == number1+number2){
                    wrong = random.nextInt(41);
                }
                list.add(wrong);


            }
        }
        button0.setText(list.get(0).toString());
        button1.setText(list.get(1).toString());
        button2.setText(list.get(2).toString());
        button3.setText(list.get(3).toString());

    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        sumText = findViewById(R.id.sumText);
        button0 = findViewById(R.id.btn0);
        button1 = findViewById(R.id.btn1);
        button2 = findViewById(R.id.btn2);
        button3 = findViewById(R.id.btn3);
        textCorrect = findViewById(R.id.textCorrect);
        textScore = findViewById(R.id.textScore);
        textTimer = findViewById(R.id.textTimer);
        reset = findViewById(R.id.reset);

        reset(findViewById(R.id.textScore));












    }
}
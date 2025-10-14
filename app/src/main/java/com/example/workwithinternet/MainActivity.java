package com.example.workwithinternet;

import static com.example.workwithinternet.CelebrityImg.getImgLink;
import static com.example.workwithinternet.CelebrityRepo.getNames;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.workwithinternet.CelebrityRepo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {
    String url = "https://theplace.ru/photos";
    ArrayList<String> names = new ArrayList<>(); //В листе имена знаменитостей в строковом формате
    ArrayList<String> img = new ArrayList<>(); //В листе ссылки на картинки знаменитостей в строковом формате
    ArrayList<String> namesToButtons = new ArrayList<>();
    ArrayList<String> namesCopy;
    String correctName;
    int count = 0;
    Button guessCelebrity1;
    Button guessCelebrity2;
    Button guessCelebrity3;
    Button guessCelebrity4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        guessCelebrity1 = findViewById(R.id.buttonGuessCelebrity1);
        guessCelebrity2 = findViewById(R.id.buttonGuessCelebrity2);
        guessCelebrity3 = findViewById(R.id.buttonGuessCelebrity3);
        guessCelebrity4 = findViewById(R.id.buttonGuessCelebrity4);



        //Получаем имена знаменитостей

           names = getNames();
           namesCopy = new ArrayList<>(names); //Копируем лист для перемешивания в будущем

//
        //Получаем ссылки на картинки знаменитост ей

            img = getImgLink();
//

        Collections.shuffle(namesCopy);

        namesToButtons = buttonGetNames();
        guessCelebrity1.setText(namesToButtons.get(0));
        guessCelebrity2.setText(namesToButtons.get(1));
        guessCelebrity3.setText(namesToButtons.get(2));
        guessCelebrity4.setText(namesToButtons.get(3));



    }


    public ArrayList<String> buttonGetNames(){
        correctName = names.get(count);
        ArrayList<String> incorrectNames = new ArrayList<>(names);
        incorrectNames.remove(correctName);
        ArrayList<String> resultNames = new ArrayList<>();
        resultNames.add(correctName);
        for(int i = 0; i < 3; i ++){
            resultNames.add(incorrectNames.get(i));
        }
        //


        return resultNames;
    }

    public void onClickMakeGuess1(View view) {
        buttonGetNames();
        if(guessCelebrity1.getText().equals(correctName)){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
    }
    public void onClickMakeGuess2(View view) {
        buttonGetNames();
        if( guessCelebrity2.getText().equals(correctName)    ){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
    }
    public void onClickMakeGuess3(View view) {
        buttonGetNames();
            if ( guessCelebrity3.getText().equals(correctName)    ){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
    }
    public void onClickMakeGuess4(View view) {
        buttonGetNames();
        if( guessCelebrity4.getText().equals(correctName)    ){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
    }
}
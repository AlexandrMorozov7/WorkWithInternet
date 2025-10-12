package com.example.workwithinternet;

import static com.example.workwithinternet.CelebrityImg.getImgLink;
import static com.example.workwithinternet.CelebrityRepo.getNames;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.workwithinternet.CelebrityRepo;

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
    ArrayList<String> namesCopy;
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

        buttonGetNames();


    }


    public ArrayList<String> buttonGetNames(){
        String correctName = names.get(count);
        ArrayList<String> incorrectNames = new ArrayList<>();
        for(int i = 0; i < 3; i++){
            String incorrectName = namesCopy.get((int)(Math.random() * namesCopy.size()));
            if( !incorrectName.equals(correctName)  ){
                incorrectNames.add(incorrectName);
            }   else if (incorrectName.equals(correctName) && i == 0){
                i = 0;
            }
        }
        ArrayList<String> resultNames = new ArrayList<>();
        resultNames.add(correctName);
        for(int i = 0; i < 3; i ++){
            resultNames.add(incorrectNames.get(i));
        }
        count++;
        return resultNames;
    }

    public void onClickMakeGuess1(View view) {
    }
    public void onClickMakeGuess2(View view) {
    }
    public void onClickMakeGuess3(View view) {
    }
    public void onClickMakeGuess4(View view) {
    }
}
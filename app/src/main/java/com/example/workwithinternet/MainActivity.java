package com.example.workwithinternet;

import static com.example.workwithinternet.CelebrityImg.getImgLink;
import static com.example.workwithinternet.CelebrityRepo.getNames;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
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

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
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


        public void updateImageCelebrity(){
        DownloadImageTask task = new DownloadImageTask();
        Bitmap bitmap = null;
        task.execute(url);
        
        }



    //Метод для получения картинки по ссылке
    private static class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {
        @Override
        protected Bitmap doInBackground(String... strings) {
            URL url = null;
            HttpURLConnection urlConnection = null;
            StringBuilder result = new StringBuilder();
            try {
                url = new URL(strings[0]);
                try {
                    urlConnection = (HttpURLConnection) url.openConnection();
                    InputStream inputStream = urlConnection.getInputStream();
                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                    return bitmap;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } finally {
                if(urlConnection != null){
                    urlConnection.disconnect();
                }
            }
        }
    }




    //Главный метод для получения имён и заполнения листа
    public ArrayList<String> buttonGetNames(){
        correctName = names.get(count);
        ArrayList<String> incorrectNames = new ArrayList<>(namesCopy);
        incorrectNames.remove(correctName);
        Collections.shuffle(incorrectNames);
        ArrayList<String> resultNames = new ArrayList<>();
        resultNames.add(correctName);
        for(int i = 0; i < 3; i ++){
            resultNames.add(incorrectNames.get(i));
        }
        //
        Collections.shuffle(resultNames);

        return resultNames;
    }


    //Обновление имён при нажатии на кнопку для перехода к следующему вопросу о знаменитости
    public void updateButtons(){
        namesToButtons = buttonGetNames();

        guessCelebrity1.setText(namesToButtons.get(0));
        guessCelebrity2.setText(namesToButtons.get(1));
        guessCelebrity3.setText(namesToButtons.get(2));
        guessCelebrity4.setText(namesToButtons.get(3));

    }




    // Обработка ответов при нажатии на кнопку

    public void onClickMakeGuess1(View view) {
        if(guessCelebrity1.getText().equals(correctName)){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
        updateButtons();
    }
    public void onClickMakeGuess2(View view) {
        if( guessCelebrity2.getText().equals(correctName)    ){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
        updateButtons();
    }
    public void onClickMakeGuess3(View view) {
            if ( guessCelebrity3.getText().equals(correctName)    ){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else {
                Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
        updateButtons();
    }
    public void onClickMakeGuess4(View view) {
        if( guessCelebrity4.getText().equals(correctName)    ){
            Toast.makeText(getApplicationContext(), "Правильный ответ", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(getApplicationContext(), "Неправильный ответ", Toast.LENGTH_SHORT).show();
        }
        count++;
        updateButtons();
    }
}
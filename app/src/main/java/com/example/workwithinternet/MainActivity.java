package com.example.workwithinternet;

import static com.example.workwithinternet.CelebrityImg.getImgLink;
import static com.example.workwithinternet.CelebrityRepo.getNames;

import android.os.Bundle;
import android.util.Log;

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
    int count = 0;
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

        //Получаем имена знаменитостей

           ArrayList<String> names = new ArrayList<>();

           names = getNames();

           ArrayList<String> namesCopy = new ArrayList<>(names);

//
        //Получаем ссылки на картинки знаменитост ей

            ArrayList<String> img = new ArrayList<>();
            img = getImgLink();
//

        Collections.shuffle(namesCopy); 



    }
}
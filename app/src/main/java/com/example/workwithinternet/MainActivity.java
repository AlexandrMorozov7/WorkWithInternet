package com.example.workwithinternet;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.workwithinternet.CelebrityRepo;

import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {
    String url = "https://theplace.ru/photos";
    int count = 0;
    ArrayList<String> celebrityName = new ArrayList<>();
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
        CelebrityRepo.DownloadInfo task = new CelebrityRepo.DownloadInfo();
        try {
            String result = task.execute(url).get();
            Pattern pattern = Pattern.compile("class=\"model-card__body__title\">(.*?)</a>");
            Matcher matcher = pattern.matcher(result);
            while(matcher.find() && count < 4){
                celebrityName.add(matcher.group(1));
                Log.i("namesCeleb ", matcher.group(1));
            }
            Log.i("URL", result);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        CelebrityRepo repo = new CelebrityRepo();

    }
}
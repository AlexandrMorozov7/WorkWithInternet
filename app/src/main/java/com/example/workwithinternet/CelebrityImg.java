package com.example.workwithinternet;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CelebrityImg {

        private ImageView imageView;
        private static String url = "https://theplace.ru/photos";
        private Bitmap bitmap = null;


        public static ArrayList<String> getImgLink() {
            ArrayList<String> arrayOfImg = new ArrayList<>();
            DownloadInfo downloadInfo = new DownloadInfo();
            String result;
            try {
                result = downloadInfo.execute(url).get();
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            Pattern pattern = Pattern.compile("<img src=\"(.*?)\" class=\"model-card__card-img-top \"");
            Matcher matcher = pattern.matcher(result);
            while (matcher.find()) {
                arrayOfImg.add(matcher.group(1));
            }
            return arrayOfImg;
        }

    public static class DownloadInfo extends AsyncTask<String, Void, String>{
        @Override
        protected String doInBackground(String... strings) {
            URL url = null;
            StringBuilder result = new StringBuilder();
            HttpURLConnection urlConnection = null;
            try {
                url = new URL(strings[0]); //Создали URL и присвоили строку с ссылки
                urlConnection = (HttpURLConnection) url.openConnection(); //Открыли соединение
                InputStream in = urlConnection.getInputStream(); //Создали поток ввода
                InputStreamReader reader = new InputStreamReader(in); //Реализовали чтение данных
                BufferedReader bufferedReader = new BufferedReader(reader); //Сделали буфер, т.к обычное чтение осуществляется по одному символу
                String line = bufferedReader.readLine(); //Записали строку в переменную
                while (line != null) {
                    result.append(line);
                    line = bufferedReader.readLine();
                }

            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                if (urlConnection != null) {
                    urlConnection.disconnect();
                }
            }
            return result.toString();
        }

    }




}

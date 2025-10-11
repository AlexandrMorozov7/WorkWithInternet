package com.example.workwithinternet;

import android.os.AsyncTask;
import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CelebrityRepo {
    private String url = "https://theplace.ru/photos";
    private int count = 0;

    public class DownloadInfo extends AsyncTask<String, Void, String>{
        @Override
        protected String doInBackground(String... strings) {
            URL url = null;
            StringBuilder result = new StringBuilder();
            ArrayList<String> celebrityName = new ArrayList<>();
            HttpURLConnection urlConnection = null;
            try {
                url = new URL(strings[0]); //Создали URL и присвоили строку с mailRu
                urlConnection = (HttpURLConnection) url.openConnection(); //Открыли соединение
                InputStream in = urlConnection.getInputStream(); //Создали поток ввода
                InputStreamReader reader = new InputStreamReader(in); //Реализовали чтение данных
                BufferedReader bufferedReader = new BufferedReader(reader); //Сделали буфер, т.к обычное чтение осуществляется по одному символу
                String line = bufferedReader.readLine(); //Записали строку в переменную
                while (line != null) {
                    result.append(line);
                    line = bufferedReader.readLine();
                }

                    Pattern pattern = Pattern.compile("class=\"model-card__body__title\">(.*?)</a>");
                    Matcher matcher = pattern.matcher(result);
                    while(matcher.find() && count < 4){
                        celebrityName.add(matcher.group(1));
                        Log.i("namesCeleb ", matcher.group(1));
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


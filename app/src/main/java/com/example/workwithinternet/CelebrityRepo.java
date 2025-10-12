package com.example.workwithinternet;

import android.os.AsyncTask;
import android.util.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CelebrityRepo {
    private static int count = 0;
    static String url = "https://theplace.ru/photos";

    public static ArrayList<String> getNames(){
        DownloadInfo downloadInfo = new DownloadInfo();
        ArrayList<String>  arrayOfNames = new ArrayList<>();
        String result;
        try {
            result = downloadInfo.execute(url).get();
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Pattern pattern = Pattern.compile("class=\"model-card__body__title\">(.*?)</a>");
        Matcher matcher = pattern.matcher(result);
        while(matcher.find()){
            arrayOfNames.add(matcher.group(1));
        }


        return arrayOfNames;
    }

    public static class DownloadInfo extends AsyncTask<String, Void, String>{
        @Override
        protected String doInBackground(String... strings) {
            URL url = null;
            StringBuilder result = new StringBuilder();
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


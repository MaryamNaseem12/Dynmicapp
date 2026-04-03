package com.example.dynmicapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONArrayRequestListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> arrNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // INIT FAST ANDROID NETWORKING
        AndroidNetworking.initialize(getApplicationContext());

        String url = "https://jsonplaceholder.typicode.com/users";

        listView = findViewById(R.id.listView);
        arrNames = new ArrayList<>();

        AndroidNetworking.get(url)
                .setPriority(Priority.HIGH)
                .build()
                .getAsJSONArray(new JSONArrayRequestListener() {
                    @Override
                    public void onResponse(JSONArray response) {

                        Log.d("API_RESPONSE", response.toString());

                        // parsing (SAME AS PIC)
                        try {
                            for (int i = 0; i < response.length(); i++) {

                                JSONObject objResult = response.getJSONObject(i);
                                String name = objResult.getString("name");

                                arrNames.add(name);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        // set adapter
                        ArrayAdapter<String> adapter =
                                new ArrayAdapter<>(MainActivity.this,
                                        android.R.layout.simple_list_item_1,
                                        arrNames);

                        listView.setAdapter(adapter);
                    }

                    @Override
                    public void onError(ANError anError) {
                        Log.e("API_ERROR", anError.toString());
                    }
                });
    }
}

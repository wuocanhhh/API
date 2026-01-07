package com.example.appi;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appi.ApiService;
import com.example.appi.Thing;
import com.example.appi.HistoricalStation;


import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ThingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Khởi tạo Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://103.221.220.183:8088/") // Đường dẫn API
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        apiService.getThings().enqueue(new Callback<List<Thing>>() {
            @Override
            public void onResponse(Call<List<Thing>> call, Response<List<Thing>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Thing> things = response.body();
                    for (Thing thing : things) {
                        Log.d("API", "Thing ID: " + thing.getThingId());
                        Log.d("API", "Geo Parameters: " + thing.getGeoParameters());
                        Log.d("API", "Historical Stations: " + Arrays.toString(thing.getHistoricalStations()));
                    }
                    adapter = new ThingAdapter(things);
                    recyclerView.setAdapter(adapter);
                }
            }


            @Override
            public void onFailure(Call<List<Thing>> call, Throwable t) {
                // Xử lý lỗi
            }
        });
    }
}

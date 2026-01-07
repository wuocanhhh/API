package com.example.appi;

import retrofit2.Call;
import retrofit2.http.GET;
import java.util.List;

public interface ApiService {
    @GET("ctu/geo/things")
    Call<List<Thing>> getThings();
}
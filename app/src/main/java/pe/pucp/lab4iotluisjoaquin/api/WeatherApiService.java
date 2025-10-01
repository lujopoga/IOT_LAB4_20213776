package pe.pucp.lab4iotluisjoaquin.api;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherApiService {

    // Se buscan las locaciones
    @GET("search.json")
    Call<JsonArray> searchLocations(
            @Query("key") String apiKey,
            @Query("q") String query
    );

    // Se obtienen los pronósticos
    @GET("forecast.json")
    Call<JsonObject> getForecast(
            @Query("key") String apiKey,
            @Query("q") String locationId,
            @Query("days") int days
    );

    // Se obtienen deportes
    @GET("sports.json")
    Call<JsonObject> getSports(
            @Query("key") String apiKey,
            @Query("q") String location
    );
}
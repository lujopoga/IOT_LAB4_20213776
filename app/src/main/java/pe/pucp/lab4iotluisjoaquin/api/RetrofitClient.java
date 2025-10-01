package pe.pucp.lab4iotluisjoaquin.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static final String BASE_URL = "https://api.weatherapi.com/v1/";
    public static final String API_KEY = "30a2c3275bc3456ba38160745250305";

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static WeatherApiService getApiService() {
        return getClient().create(WeatherApiService.class);
    }
}
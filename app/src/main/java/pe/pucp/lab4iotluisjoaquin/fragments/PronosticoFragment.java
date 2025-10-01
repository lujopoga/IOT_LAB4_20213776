package pe.pucp.lab4iotluisjoaquin.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import pe.pucp.lab4iotluisjoaquin.adapters.ForecastAdapter;
import pe.pucp.lab4iotluisjoaquin.api.RetrofitClient;
import pe.pucp.lab4iotluisjoaquin.databinding.FragmentPronosticoBinding;
import pe.pucp.lab4iotluisjoaquin.models.Forecast;

public class PronosticoFragment extends Fragment {

    private FragmentPronosticoBinding binding;
    private ForecastAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPronosticoBinding.inflate(inflater, container, false);

        setupRecyclerView();

        Bundle args = getArguments();
        if (args != null && args.getInt("locationId", 0) != 0) {
            int locationId = args.getInt("locationId");
            binding.etLocation.setText(String.valueOf(locationId));
            getForecasts("id:" + locationId, 7);
        }

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String locationId = binding.etLocation.getText().toString().trim();
                String daysStr = binding.etDays.getText().toString().trim();

                if (locationId.isEmpty()) {
                    Toast.makeText(getContext(), "Ingrese un ID de location", Toast.LENGTH_SHORT).show();
                    return;
                }

                int days = 7;
                if (!daysStr.isEmpty()) {
                    days = Integer.parseInt(daysStr);
                    if (days < 1 || days > 14) {
                        Toast.makeText(getContext(), "Los días deben estar entre 1 y 14", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                if (!locationId.startsWith("id:")) {
                    locationId = "id:" + locationId;
                }

                getForecasts(locationId, days);
            }
        });

        return binding.getRoot();
    }

    private void setupRecyclerView() {
        adapter = new ForecastAdapter();
        binding.recyclerViewPronosticos.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewPronosticos.setAdapter(adapter);
    }

    private void getForecasts(String locationId, int days) {
        Call<JsonObject> call = RetrofitClient.getApiService().getForecast(
                RetrofitClient.API_KEY,
                locationId,
                days
        );

        call.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Forecast> forecasts = parseForecasts(response.body());
                    adapter.setForecasts(forecasts);
                } else {
                    Toast.makeText(getContext(), "Error al obtener pronósticos",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private List<Forecast> parseForecasts(JsonObject jsonObject) {
        List<Forecast> forecasts = new ArrayList<>();

        JsonObject location = jsonObject.getAsJsonObject("location");
        String locationName = location.get("name").getAsString();
        int locationId = location.get("id").getAsInt();

        JsonArray forecastDays = jsonObject.getAsJsonObject("forecast")
                .getAsJsonArray("forecastday");

        for (int i = 0; i < forecastDays.size(); i++) {
            JsonObject dayObj = forecastDays.get(i).getAsJsonObject();
            JsonObject dayData = dayObj.getAsJsonObject("day");

            Forecast forecast = new Forecast();
            forecast.setDate(dayObj.get("date").getAsString());
            forecast.setLocationName(locationName);
            forecast.setLocationId(locationId);
            forecast.setMaxTempC(dayData.get("maxtemp_c").getAsDouble());
            forecast.setMinTempC(dayData.get("mintemp_c").getAsDouble());
            forecast.setConditionText(dayData.getAsJsonObject("condition").get("text").getAsString());

            forecasts.add(forecast);
        }

        return forecasts;
    }

    public void clearForecasts() {
        if (adapter != null) {
            adapter.clearForecasts();
        }
    }
}
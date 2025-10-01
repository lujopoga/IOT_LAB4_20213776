package pe.pucp.lab4iotluisjoaquin.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

import pe.pucp.lab4iotluisjoaquin.R;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import pe.pucp.lab4iotluisjoaquin.adapters.LocationAdapter;
import pe.pucp.lab4iotluisjoaquin.api.RetrofitClient;
import pe.pucp.lab4iotluisjoaquin.databinding.FragmentLocationBinding;
import pe.pucp.lab4iotluisjoaquin.models.Location;

public class LocationFragment extends Fragment {

    private FragmentLocationBinding binding;
    private LocationAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLocationBinding.inflate(inflater, container, false);

        setupRecyclerView();

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String query = binding.etSearch.getText().toString().trim();
                if (!query.isEmpty()) {
                    searchLocations(query);
                } else {
                    Toast.makeText(getContext(), "Ingrese una búsqueda", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return binding.getRoot();
    }

    private void setupRecyclerView() {
        adapter = new LocationAdapter(new LocationAdapter.OnLocationClickListener() {
            @Override
            public void onLocationClick(Location location) {

                Bundle bundle = new Bundle();
                bundle.putInt("locationId", location.getId());

                NavController navController = Navigation.findNavController(requireView());
                navController.navigate(R.id.pronosticoFragment, bundle);
            }
        });

        binding.recyclerViewLocations.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewLocations.setAdapter(adapter);
    }

    private void searchLocations(String query) {
        Call<JsonArray> call = RetrofitClient.getApiService().searchLocations(
                RetrofitClient.API_KEY,
                query
        );

        call.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call, Response<JsonArray> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Location> locations = parseLocations(response.body());
                    adapter.setLocations(locations);
                } else {
                    Toast.makeText(getContext(), "Error al buscar", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                Toast.makeText(getContext(), "Error de conexión: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private List<Location> parseLocations(JsonArray jsonArray) {
        List<Location> locations = new ArrayList<>();

        for (int i = 0; i < jsonArray.size(); i++) {
            JsonObject obj = jsonArray.get(i).getAsJsonObject();

            Location location = new Location();
            location.setId(obj.get("id").getAsInt());
            location.setName(obj.get("name").getAsString());
            location.setRegion(obj.get("region").getAsString());
            location.setCountry(obj.get("country").getAsString());
            location.setLat(obj.get("lat").getAsDouble());
            location.setLon(obj.get("lon").getAsDouble());
            location.setUrl(obj.get("url").getAsString());

            locations.add(location);
        }

        return locations;
    }
}
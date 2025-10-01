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
import pe.pucp.lab4iotluisjoaquin.adapters.FootballAdapter;
import pe.pucp.lab4iotluisjoaquin.api.RetrofitClient;
import pe.pucp.lab4iotluisjoaquin.databinding.FragmentDeportesBinding;
import pe.pucp.lab4iotluisjoaquin.models.FootballMatch;

public class DeportesFragment extends Fragment {

    private FragmentDeportesBinding binding;
    private FootballAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDeportesBinding.inflate(inflater, container, false);

        setupRecyclerView();

        binding.btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String location = binding.etLocation.getText().toString().trim();
                if (!location.isEmpty()) {
                    getSports(location);
                } else {
                    Toast.makeText(getContext(), "Ingrese una ubicación", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return binding.getRoot();
    }

    private void setupRecyclerView() {
        adapter = new FootballAdapter();
        binding.recyclerViewDeportes.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewDeportes.setAdapter(adapter);
    }

    private void getSports(String location) {
        Call<JsonObject> call = RetrofitClient.getApiService().getSports(
                RetrofitClient.API_KEY,
                location
        );

        call.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<FootballMatch> matches = parseFootball(response.body());
                    if (matches.isEmpty()) {
                        Toast.makeText(getContext(), "No hay partidos de fútbol disponibles",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        adapter.setMatches(matches);
                    }
                } else {
                    Toast.makeText(getContext(), "Error al obtener deportes",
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

    private List<FootballMatch> parseFootball(JsonObject jsonObject) {
        List<FootballMatch> matches = new ArrayList<>();

        if (jsonObject.has("football")) {
            JsonArray footballArray = jsonObject.getAsJsonArray("football");

            for (int i = 0; i < footballArray.size(); i++) {
                JsonObject matchObj = footballArray.get(i).getAsJsonObject();

                FootballMatch match = new FootballMatch();
                match.setStadium(matchObj.get("stadium").getAsString());
                match.setCountry(matchObj.get("country").getAsString());
                match.setTournament(matchObj.get("tournament").getAsString());
                match.setStart(matchObj.get("start").getAsString());
                match.setMatch(matchObj.get("match").getAsString());

                matches.add(match);
            }
        }

        return matches;
    }
}
package pe.pucp.lab4iotluisjoaquin;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import pe.pucp.lab4iotluisjoaquin.databinding.ActivityAppBinding;

public class AppActivity extends AppCompatActivity {

    private ActivityAppBinding binding;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAppBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        navController = navHostFragment.getNavController();

        binding.btnLocations.setOnClickListener(v ->
                navController.navigate(R.id.locationFragment)
        );

        binding.btnPronostico.setOnClickListener(v ->
                navController.navigate(R.id.pronosticoFragment)
        );

        binding.btnFuturo.setOnClickListener(v ->
                navController.navigate(R.id.deportesFragment)
        );
    }
}
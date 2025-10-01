package pe.pucp.lab4iotluisjoaquin.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import pe.pucp.lab4iotluisjoaquin.databinding.ItemForecastBinding;
import pe.pucp.lab4iotluisjoaquin.models.Forecast;

public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder> {

    private List<Forecast> forecasts = new ArrayList<>();

    public void setForecasts(List<Forecast> forecasts) {
        this.forecasts = forecasts;
        notifyDataSetChanged();
    }

    public void clearForecasts() {
        this.forecasts.clear();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemForecastBinding binding = ItemForecastBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ForecastViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
        Forecast forecast = forecasts.get(position);
        holder.bind(forecast);
    }

    @Override
    public int getItemCount() {
        return forecasts.size();
    }

    static class ForecastViewHolder extends RecyclerView.ViewHolder {
        private ItemForecastBinding binding;

        public ForecastViewHolder(ItemForecastBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Forecast forecast) {
            binding.tvForecastDate.setText("Fecha: " + forecast.getDate());
            binding.tvForecastLocation.setText(forecast.getLocationName() + " (ID: " + forecast.getLocationId() + ")");
            binding.tvForecastTemp.setText("Max: " + forecast.getMaxTempC() + "°C / Min: " + forecast.getMinTempC() + "°C");
            binding.tvForecastCondition.setText("Condición: " + forecast.getConditionText());
        }
    }
}
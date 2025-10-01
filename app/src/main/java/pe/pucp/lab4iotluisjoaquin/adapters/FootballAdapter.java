package pe.pucp.lab4iotluisjoaquin.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import pe.pucp.lab4iotluisjoaquin.databinding.ItemFootballBinding;
import pe.pucp.lab4iotluisjoaquin.models.FootballMatch;

public class FootballAdapter extends RecyclerView.Adapter<FootballAdapter.FootballViewHolder> {

    private List<FootballMatch> matches = new ArrayList<>();

    public void setMatches(List<FootballMatch> matches) {
        this.matches = matches;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FootballViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFootballBinding binding = ItemFootballBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new FootballViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FootballViewHolder holder, int position) {
        FootballMatch match = matches.get(position);
        holder.bind(match);
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    static class FootballViewHolder extends RecyclerView.ViewHolder {
        private ItemFootballBinding binding;

        public FootballViewHolder(ItemFootballBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(FootballMatch match) {
            binding.tvFootballMatch.setText(match.getMatch());
            binding.tvFootballTournament.setText("Torneo: " + match.getTournament());
            binding.tvFootballStadium.setText("Estadio: " + match.getStadium());
            binding.tvFootballCountry.setText("País: " + match.getCountry());
            binding.tvFootballStart.setText("Inicio: " + match.getStart());
        }
    }
}
package ss.mobc.habithero;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.HabitViewHolder> {

    private Context context;
    private ArrayList<Habit> habitList;

    public HabitAdapter(Context context, ArrayList<Habit> habitList) {
        this.context = context;
        this.habitList = habitList;
    }

    @Override
    public HabitViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.habit_item, parent, false);
        return new HabitViewHolder(view);
    }

    @Override
    public void onBindViewHolder(HabitViewHolder holder, int position) {
        Habit habit = habitList.get(position);
        holder.title.setText(habit.getTitle());
        holder.description.setText(habit.getDescription());
        holder.category.setText("Catégorie : " + habit.getCategory());
        holder.frequency.setText("Fréquence : " + habit.getFrequency());
        holder.dateTime.setText("Date : " + habit.getDateTime());
        holder.difficulty.setText("Difficulté : " + habit.getDifficulty());
    }

    @Override
    public int getItemCount() {
        return habitList.size();
    }

    public static class HabitViewHolder extends RecyclerView.ViewHolder {
        TextView title, description, category, frequency, dateTime, difficulty;

        public HabitViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.habitTitle);
            description = itemView.findViewById(R.id.habitDescription);
            category = itemView.findViewById(R.id.habitCategory);
            frequency = itemView.findViewById(R.id.habitFrequency);
            dateTime = itemView.findViewById(R.id.habitDateTime);
            difficulty = itemView.findViewById(R.id.habitDifficulty);
        }
    }
}

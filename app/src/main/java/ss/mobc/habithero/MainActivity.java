package ss.mobc.habithero;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private RecyclerView habitRecyclerView;
    private HabitAdapter habitAdapter;
    private ArrayList<Habit> habitList;

    private static final String PREFS_NAME = "HabitsData";
    private static final String HABITS_KEY = "HabitsList";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button startButton = findViewById(R.id.startButton);
        habitRecyclerView = findViewById(R.id.habitRecyclerView);
        habitRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        habitList = new ArrayList<>();
        habitAdapter = new HabitAdapter(this, habitList);
        habitRecyclerView.setAdapter(habitAdapter);

        startButton.setOnClickListener(v ->
                startActivity(new Intent(this, AddHabitActivity.class))
        );

        loadHabits();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHabits();
    }

    private void loadHabits() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> habits = prefs.getStringSet(HABITS_KEY, new HashSet<>());

        habitList.clear();
        for (String h : habits) {
            Habit habit = parseHabit(h);
            if (habit != null) {
                habitList.add(habit);
            }
        }

        habitAdapter.notifyDataSetChanged();
    }

    private Habit parseHabit(String data) {
        String[] parts = data.split("\\|");
        if (parts.length == 6) {
            return new Habit(
                    parts[0],  // title
                    parts[1],  // description
                    parts[2],  // category
                    parts[3],  // frequency
                    parts[4],  // dateTime
                    parts[5]   // difficulty
            );
        }
        return null; // mauvais format
    }
}

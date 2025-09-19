package ss.mobc.habithero;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View; // It's good practice to also import View if you are using it
import android.widget.LinearLayout; // Import for LinearLayout
import android.widget.TextView; // <<<< Add this line

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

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

        // RecyclerView
        habitRecyclerView = findViewById(R.id.habitRecyclerView);
        habitRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        habitList = new ArrayList<>();
        habitAdapter = new HabitAdapter(this, habitList);
        habitRecyclerView.setAdapter(habitAdapter);

        // FloatingActionButton
        FloatingActionButton addHabitFab = findViewById(R.id.addHabitFab);
        addHabitFab.setOnClickListener(v ->
                startActivity(new Intent(this, AddHabitActivity.class))
        );

        // Charger les habitudes enregistrées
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


        TextView pageTitle = findViewById(R.id.pageTitle);
        LinearLayout emptyStateLayout = findViewById(R.id.emptyStateLayout);

        if (habitList.isEmpty()) {
            pageTitle.setVisibility(View.GONE);
            emptyStateLayout.setVisibility(View.VISIBLE);
        } else {
            pageTitle.setVisibility(View.VISIBLE);
            emptyStateLayout.setVisibility(View.GONE);
        }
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



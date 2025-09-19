package ss.mobc.habithero;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HabitDetailActivity extends AppCompatActivity {

    private TextView titleTextView, descriptionTextView, frequencyTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit_detail);

        titleTextView = findViewById(R.id.detailTitle);
        descriptionTextView = findViewById(R.id.detailDescription);
        frequencyTextView = findViewById(R.id.detailFrequency);

        // Récupération des données passées via l'intent
        String title = getIntent().getStringExtra("title");
        String description = getIntent().getStringExtra("description");
        String frequency = getIntent().getStringExtra("frequency");

        // Affichage
        titleTextView.setText(title);
        descriptionTextView.setText(description);
        frequencyTextView.setText("Fréquence : " + frequency);
    }
}

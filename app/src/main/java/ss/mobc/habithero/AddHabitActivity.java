package ss.mobc.habithero;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

public class AddHabitActivity extends AppCompatActivity {

    private EditText titleInput, descriptionInput, frequencyInput;
    private Spinner categorySpinner;
    private TextView dateTimeText;
    private Button selectDateTimeButton, saveButton;
    private RadioGroup difficultyGroup;

    private String selectedDateTime = "";

    private static final String PREFS_NAME = "HabitsData";
    private static final String HABITS_KEY = "HabitsList";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_habit);

        // Initialisation des vues
        titleInput = findViewById(R.id.titleInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        frequencyInput = findViewById(R.id.frequencyInput);
        categorySpinner = findViewById(R.id.categorySpinner);
        dateTimeText = findViewById(R.id.dateTimeText);
        selectDateTimeButton = findViewById(R.id.selectDateTimeButton);
        difficultyGroup = findViewById(R.id.difficultyGroup);
        saveButton = findViewById(R.id.saveButton);

        // Valeur par défaut pour l'heure
        dateTimeText.setText("Pas encore sélectionnée");

        // Chargement des catégories dans le Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.categories_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        // Listeners
        selectDateTimeButton.setOnClickListener(v -> showDateTimePicker());
        saveButton.setOnClickListener(v -> saveHabit());
    }

    private void showDateTimePicker() {
        Calendar calendar = Calendar.getInstance();

        // Sélecteur de date
        new DatePickerDialog(this, (view, year, month, day) -> {
            // Une fois la date sélectionnée, on affiche l'heure
            new TimePickerDialog(this, (timeView, hour, minute) -> {
                selectedDateTime = String.format("%02d/%02d/%04d %02d:%02d", day, month + 1, year, hour, minute);
                dateTimeText.setText(selectedDateTime);
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void saveHabit() {
        String title = titleInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        String frequency = frequencyInput.getText().toString().trim();
        String category = categorySpinner.getSelectedItem().toString().trim();
        String dateTime = selectedDateTime;

        // Vérifie que tous les champs sont remplis
        int selectedDifficultyId = difficultyGroup.getCheckedRadioButtonId();
        if (title.isEmpty() || description.isEmpty() || frequency.isEmpty() || dateTime.isEmpty() || selectedDifficultyId == -1) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        // Récupération de la difficulté
        RadioButton selectedRadio = findViewById(selectedDifficultyId);
        String difficulty = selectedRadio.getText().toString();

        // Format de sauvegarde : titre|description|catégorie|fréquence|dateHeure|difficulté
        String habitString = title + "|" + description + "|" + category + "|" + frequency + "|" + dateTime + "|" + difficulty;

        // Accès au SharedPreferences
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> existingHabits = prefs.getStringSet(HABITS_KEY, new HashSet<>());

        // Vérifie si l’habitude existe déjà
        if (existingHabits.contains(habitString)) {
            Toast.makeText(this, "Cette habitude existe déjà", Toast.LENGTH_SHORT).show();
            return;
        }

        // Ajoute la nouvelle habitude
        Set<String> updatedHabits = new HashSet<>(existingHabits);
        updatedHabits.add(habitString);

        prefs.edit().putStringSet(HABITS_KEY, updatedHabits).apply();

        Toast.makeText(this, "Habitude enregistrée !", Toast.LENGTH_SHORT).show();
        finish(); // Ferme l’activité
    }
}

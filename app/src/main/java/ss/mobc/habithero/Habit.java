package ss.mobc.habithero;

public class Habit {
    private String title;
    private String description;
    private String category;
    private String frequency;
    private String dateTime;
    private String difficulty;

    public Habit(String title, String description, String category, String frequency, String dateTime, String difficulty) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.frequency = frequency;
        this.dateTime = dateTime;
        this.difficulty = difficulty;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getFrequency() {
        return frequency;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getDifficulty() {
        return difficulty;
    }

    @Override
    public String toString() {
        return title + "|" + description + "|" + category + "|" + frequency + "|" + dateTime + "|" + difficulty;
    }
}

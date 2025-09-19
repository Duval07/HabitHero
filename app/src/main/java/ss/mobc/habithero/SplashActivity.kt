package ss.mobc.habithero

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val yesButton: Button = findViewById(R.id.yesButton)

        yesButton.setOnClickListener {
            // Wechsel zur MainActivity
            startActivity(Intent(this, MainActivity::class.java))
            finish() // SplashActivity schließen
        }
    }
}

package vasquez.lucia.miniweather_vasqueze

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvDetailTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val ciudad = intent.getStringExtra("CIUDAD_KEY") ?: "Desconocida"
        tvDetailTitle.text = "Clima en $ciudad"

        btnBack.setOnClickListener {
            finish()
        }
    }
}
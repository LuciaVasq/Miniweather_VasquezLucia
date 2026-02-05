package vasquez.lucia.miniweather_vasqueze

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvGreeting: TextView = findViewById<TextView>(R.id.tvGreeting)
        val tvCity: TextView = findViewById<TextView>(R.id.tvCity)
        val tvTemperature: TextView = findViewById<TextView>(R.id.tvTemperature)
        val tvWeather: TextView = findViewById<TextView>(R.id.tvWeather)
        val ivWeather: ImageView = findViewById<ImageView>(R.id.ivWeather)

        tvGreeting.text = "¡Buen día!"
        tvGreeting.setTextColor(Color.WHITE)

        tvCity.text = "CD. Obregon"
        tvCity.setTextColor(resources.getColor(R.color.mustard, null))
        tvTemperature.text = "30°C"
        tvWeather.text = "Soleado"
        ivWeather.setImageResource(R.drawable.ic_sunny)
        ivWeather.setOnClickListener {
            tvWeather.text = "Lluvioso"
            tvTemperature.text = "24°C"
            ivWeather.setImageResource(R.drawable.ic_rainy)
        }

        tvCity.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }


    }
}
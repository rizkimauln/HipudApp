package lat.pam.hipudapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // =========================
        // BOTTOM NAVIGATION
        // =========================
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        bottomNav.selectedItemId = R.id.nav_profile

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    true
                }
                R.id.nav_order -> {
                    startActivity(Intent(this, OrderActivity::class.java))
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }

        // =========================
        // DATA USER
        // =========================
        val tvUsername = findViewById<TextView>(R.id.tv_username)
        val tvPassword = findViewById<TextView>(R.id.tv_password)

        val prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE)

        val username = prefs.getString("USERNAME", "User")
        val password = prefs.getString("PASSWORD", "-")

        tvUsername.text = username
        tvPassword.text = password
    }
}

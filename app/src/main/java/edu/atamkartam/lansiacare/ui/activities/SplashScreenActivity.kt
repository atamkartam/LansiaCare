// ui/activities/SplashScreenActivity.kt
package edu.atamkartam.lansiacare.ui.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.util.PrefsManager

class SplashScreenActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)

        auth = FirebaseAuth.getInstance()

        Handler(Looper.getMainLooper()).postDelayed({
            val intent: Intent
            // Logika alur aplikasi:
            // 1. Jika ini peluncuran pertama, tampilkan Walkthrough.
            // 2. Jika bukan peluncuran pertama, langsung ke MainActivity.
            //    MainActivity akan secara otomatis menampilkan LoginFragment
            //    atau DashboardFragment, sesuai dengan status login pengguna.
            if (PrefsManager.isFirstLaunch(this)) {
                intent = Intent(this, WalkthroughActivity::class.java)
            } else {
                intent = Intent(this, MainActivity::class.java)
            }

            startActivity(intent)
            finish()
        }, 3000) // Tampil selama 3 detik
    }
}
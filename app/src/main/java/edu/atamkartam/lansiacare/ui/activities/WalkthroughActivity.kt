// ui/activities/WalkthroughActivity.kt
package edu.atamkartam.lansiacare.ui.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.databinding.ActivityWalkthroughBinding
import edu.atamkartam.lansiacare.ui.walkthrough.WalkthroughPagerAdapter
import edu.atamkartam.lansiacare.util.PrefsManager

class WalkthroughActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWalkthroughBinding
    private val pageCount = 3 // Jumlah halaman walkthrough
    private lateinit var dots: Array<ImageView?>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWalkthroughBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val walkthroughAdapter = WalkthroughPagerAdapter(this)
        binding.viewPager.adapter = walkthroughAdapter

        setupDotsIndicator()

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateDots(position)
                if (position == pageCount - 1) {
                    binding.btnNext.text = "Selesai"
                } else {
                    binding.btnNext.text = "Berikutnya"
                }
            }
        })

        binding.btnNext.setOnClickListener {
            val currentItem = binding.viewPager.currentItem
            if (currentItem < walkthroughAdapter.itemCount - 1) {
                binding.viewPager.currentItem = currentItem + 1
            } else {
                PrefsManager.setFirstLaunch(this, false)
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }

    private fun setupDotsIndicator() {
        dots = arrayOfNulls(pageCount)
        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(8, 0, 8, 0)
        }

        for (i in 0 until pageCount) {
            dots[i] = ImageView(this)
            dots[i]?.setImageDrawable(
                ContextCompat.getDrawable(this, R.drawable.dot_inactive)
            )
            binding.linearLayoutDots.addView(dots[i], params)
        }
        updateDots(0)
    }

    private fun updateDots(position: Int) {
        for (i in 0 until pageCount) {
            dots[i]?.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    if (i == position) R.drawable.dot_active else R.drawable.dot_inactive
                )
            )
        }
    }
}
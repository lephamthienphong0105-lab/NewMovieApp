package com.example.movieapp.ui.view.activity

import android.graphics.Paint
import android.graphics.Typeface
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.TextPaint
import android.text.style.TypefaceSpan
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.movieapp.ui.view.fragment.HomeFragment
import com.example.movieapp.R
import com.example.movieapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        val view = binding.root
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(binding.fragmentContainer) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left,0, systemBars.right, systemBars.bottom)
            insets
        }
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, HomeFragment())
                .commit()
        }
        setupDualFontText()

    }

    private fun setupDualFontText() {
        val part1 = getString(R.string.welcome_text)
        val part2 = getString(R.string.arpan_text)
        val fullText = "$part1, $part2"

        val spannableString = SpannableString(fullText)
        val fontPlayball = ResourcesCompat.getFont(this, R.font.playball_regular)
        val fontReggae = ResourcesCompat.getFont(this, R.font.reggae_one_regular)

        if (fontPlayball != null) {
            val start = 0
            val end = part1.length
            spannableString.setSpan(
                CustomTypefaceSpan(fontPlayball),
                start, end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        if (fontReggae != null) {
            val start = fullText.indexOf(part2)
            val end = start + part2.length

            spannableString.setSpan(
                CustomTypefaceSpan(fontReggae),
                start, end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
    }
}

class CustomTypefaceSpan(private val newTypeface: Typeface?) : TypefaceSpan("") {

    override fun updateDrawState(ds: TextPaint) {
        applyCustomTypeface(ds, newTypeface)
    }

    override fun updateMeasureState(paint: TextPaint) {
        applyCustomTypeface(paint, newTypeface)
    }

    private fun applyCustomTypeface(paint: Paint, tf: Typeface?) {
        if (tf == null) return
        val oldStyle = paint.typeface?.style ?: 0
        val fake = oldStyle and tf.style.inv()

        if (fake and Typeface.BOLD != 0) {
            paint.isFakeBoldText = true
        }

        if (fake and Typeface.ITALIC != 0) {
            paint.textSkewX = -0.25f
        }

        paint.typeface = tf
    }
}





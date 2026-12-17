package com.fauzan.mcggpredictor

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(64, 120, 64, 64)
            setBackgroundColor(android.graphics.Color.parseColor("#070B14"))
        }

        val title = TextView(this).apply {
            text = "MCGG PREDICTOR PRO"
            textSize = 24f
            setTextColor(android.graphics.Color.parseColor("#F59E0B"))
            setPadding(0, 0, 0, 24)
        }

        val subtitle = TextView(this).apply {
            text = "Overlay Melayang + Mesin Prediksi Rotasi 5 Game.\nTekan tombol di bawah untuk mengaktifkan jendela melayang di atas game MCGG."
            textSize = 14f
            setTextColor(android.graphics.Color.parseColor("#CBD5E1"))
            setPadding(0, 0, 0, 48)
        }

        val startBtn = Button(this).apply {
            text = "AKTIFKAN OVERLAY MELAYANG"
            setBackgroundColor(android.graphics.Color.parseColor("#F59E0B"))
            setTextColor(android.graphics.Color.parseColor("#070B14"))
            setOnClickListener {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                    Toast.makeText(this@MainActivity, "Izinkan 'Tampilkan di atas aplikasi lain'", Toast.LENGTH_LONG).show()
                } else {
                    startService(Intent(this@MainActivity, OverlayService::class.java))
                    Toast.makeText(this@MainActivity, "Overlay Aktif! Silakan buka MCGG.", Toast.LENGTH_SHORT).show()
                }
            }
        }

        val stopBtn = Button(this).apply {
            text = "MATIKAN OVERLAY"
            setBackgroundColor(android.graphics.Color.parseColor("#1E293B"))
            setTextColor(android.graphics.Color.parseColor("#F87171"))
            setOnClickListener {
                stopService(Intent(this@MainActivity, OverlayService::class.java))
                Toast.makeText(this@MainActivity, "Overlay dimatikan.", Toast.LENGTH_SHORT).show()
            }
        }

        val spacer = TextView(this).apply { setPadding(0, 24, 0, 0) }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(startBtn)
        layout.addView(spacer)
        layout.addView(stopBtn)
        setContentView(layout)
    }
}

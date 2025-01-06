package com.example.claro_tela

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.claro_tela.databinding.Tela1Binding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: Tela1Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Tela1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
        binding.btContinue.setOnClickListener {
            startActivity(Intent(this, Tela2Activity::class.java))
        }

    }

}


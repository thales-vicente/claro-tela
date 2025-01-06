package com.example.claro_tela

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.Menu
import androidx.appcompat.app.AppCompatActivity
import com.example.claro_tela.databinding.Tela2Binding

class Tela2Activity : AppCompatActivity() {
    private lateinit var binding: Tela2Binding
    private var isCardSelected = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Tela2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayShowTitleEnabled(false)
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
        binding.btAvancar.setOnClickListener {
            startActivity(Intent(this, Tela3Activity::class.java))
        }


        binding.cvCard1.background = resources.getDrawable(R.drawable.shape_greystroke)
        binding.btAvancar.isEnabled = isCardSelected
        binding.cvCard1.setOnClickListener {
            isCardSelected = !isCardSelected
            binding.btAvancar.isEnabled = isCardSelected
            if (isCardSelected) {
                binding.cvCard1.background = resources.getDrawable(R.drawable.shape_redstroke)
                binding.tvPayment.setTextColor(resources.getColor(R.color.red))
                binding.ivPayment.imageTintList =
                    ColorStateList.valueOf(resources.getColor(R.color.red))//= resources.getColorStateList(R.color.red)
            } else {
                binding.tvPayment.setTextColor(resources.getColor(R.color.grey))
                binding.cvCard1.background = resources.getDrawable(R.drawable.shape_greystroke)
                binding.ivPayment.imageTintList =
                    ColorStateList.valueOf(resources.getColor(R.color.grey))
            }
        }

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }


}

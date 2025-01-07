package com.example.claro_tela

import android.os.Bundle
import android.text.TextWatcher
import android.view.Menu
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.example.claro_tela.databinding.Tela3Binding

class Tela3Activity: AppCompatActivity() {
    private lateinit var binding: Tela3Binding
    private var name = ""
    private var number = ""
    private var validade = ""
    private var cvv = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = Tela3Binding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayShowTitleEnabled(false)
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
        binding.btAvancarTela3.isEnabled = false
        binding.tiNumeroCartao.addTextChangedListener { text ->
            number = text.toString()
            enableButton()
        }

        binding.tiNameEditText.addTextChangedListener {text ->
            name = text.toString()
            enableButton()
        }

        binding.tiValidadeCartao.addTextChangedListener { text ->
            validade = text.toString()
            enableButton()
        }

        binding.tiCvvCartao.addTextChangedListener { text ->
            cvv = text.toString()
            enableButton()
        }

    }

    private fun enableButton(){
        binding.btAvancarTela3.isEnabled = if(name.isNotBlank() && number.isNotBlank() && validade.isNotBlank() && cvv.isNotBlank()) true else false
    }


    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }

}
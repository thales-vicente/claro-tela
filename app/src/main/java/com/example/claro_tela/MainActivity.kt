package com.example.claro_tela

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.claro_tela.databinding.Tela1Binding
import com.example.claro_tela.databinding.Tela2Binding
import com.example.claro_tela.ui.theme.ClarotelaTheme

class MainActivity : AppCompatActivity() {
    private lateinit var binding: Tela1Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        binding = Tela1Binding.inflate(layoutInflater)
        setContentView(binding.root)
        //setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
           setDisplayHomeAsUpEnabled(true)
           setDisplayShowHomeEnabled(true)
        }
        binding.btContinue.setOnClickListener{
            startActivity(Intent(this, Tela2Activity::class.java))
        }







//        setContent {
//            ClarotelaTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
    }

}


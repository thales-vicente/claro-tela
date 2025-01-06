package com.example.claro_tela

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.Menu
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.claro_tela.databinding.Tela2Binding
import com.example.claro_tela.ui.theme.ClarotelaTheme

class Tela2Activity : AppCompatActivity() {
    private lateinit var binding: Tela2Binding
    private var isCardSelected = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        binding = Tela2Binding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            setDisplayShowTitleEnabled(false)
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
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
        binding.cvCard1.background = resources.getDrawable(R.drawable.shape_greystroke)
        binding.cvCard1.setOnClickListener {
            isCardSelected = !isCardSelected
            if (isCardSelected){
                binding.cvCard1.background = resources.getDrawable(R.drawable.shape_redstroke)
                binding.tvPayment.setTextColor(resources.getColor(R.color.red))
                binding.ivPayment.imageTintList = ColorStateList.valueOf(resources.getColor(R.color.red) )//= resources.getColorStateList(R.color.red)
            }else {
                binding.tvPayment.setTextColor(resources.getColor(R.color.grey))
                binding.cvCard1.background = resources.getDrawable(R.drawable.shape_greystroke)
                binding.ivPayment.imageTintList = ColorStateList.valueOf(resources.getColor(R.color.grey) )
            }
        }

    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }


}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ClarotelaTheme {
        Greeting("Android")
    }
}
package com.example.sherlock

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sherlock.databinding.ActivityResultBinding

lateinit var bin: ActivityResultBinding

class Result : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bin = ActivityResultBinding.inflate(layoutInflater)
        setContentView(bin.root)

        val bundle = intent.extras
        val selectedItem = bundle?.getInt(GameMain.ANIMAL)
        val images = listOf<Int>(R.drawable.lisa, R.drawable.pes, R.drawable.kot)
        val animals = resources.getStringArray(R.array.animals)
        if(selectedItem!=null){
            bin.animalName.text = animals[selectedItem]
            bin.animalImage.setImageResource(images[selectedItem])

        }

        bin.buttonYes.setOnClickListener {
            returnAnswer(1)
        }
        bin.buttonNo.setOnClickListener {
            returnAnswer(2)
        }
    }

    companion object{
        const val CHOOSE="choose"
    }

    private fun returnAnswer(selectedBtn:Int){
        val intent = Intent()
        intent.putExtra(CHOOSE, selectedBtn)
        setResult(RESULT_OK, intent)
        finish()
    }
}
package com.example.sherlock

import android.content.Intent
import com.example.sherlock.R
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sherlock.databinding.ActivityGameMainBinding
import com.example.sherlock.databinding.ActivityMainBinding

lateinit var b: ActivityGameMainBinding


var selectedItem = -1

var animals : Array<String> = arrayOf()
class GameMain : AppCompatActivity() {

    private var getResult=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            result ->
            val chooseBtn = result.data?.getIntExtra(Result.CHOOSE, -1)
            if (chooseBtn==1){
                if(selectedItem==2){
                    b.tvResult.setTextColor(resources.getColor(R.color.green))
                    b.tvResult.text=resources.getString(R.string.yesBtnY, animals[selectedItem])
                }
                else{
                    b.tvResult.setTextColor(resources.getColor(R.color.red))
                    b.tvResult.text=resources.getString(R.string.yesBtnN, animals[selectedItem])
                }
            }
        if (chooseBtn==2){
            if(selectedItem==2){
                b.tvResult.setTextColor(resources.getColor(R.color.red))
                b.tvResult.text=resources.getString(R.string.noBtnN, animals[selectedItem])
            }
            else{
                b.tvResult.setTextColor(resources.getColor(R.color.green))
                b.tvResult.text=resources.getString(R.string.noBtnY, animals[selectedItem])
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        b = ActivityGameMainBinding.inflate(layoutInflater)
        setContentView(b.root)



        animals = resources.getStringArray(R.array.animals)
        b.button1.text = animals[0]
        b.button2.text = animals[1]
        b.button3.text = animals[2]

        b.button1.setOnClickListener {
            selectedItem=0
            checkAnswer(selectedItem)
        }
        b.button2.setOnClickListener {
            selectedItem=1
            checkAnswer(selectedItem)
        }
        b.button3.setOnClickListener {
            selectedItem=2
            checkAnswer(selectedItem)
        }
    }

    companion object{
        const val ANIMAL= "animal"
        const val RESULT_VIEW = -1
    }

    private fun checkAnswer(selectedItem:Int){
        val intent = Intent(this, Result::class.java)
        intent.putExtra(ANIMAL, selectedItem)
        getResult.launch(intent)
    }

}
package com.example.a10_2

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result)

        val votes = intent.getIntArrayExtra("voteCount")!!
        val names = intent.getStringArrayExtra("imgNames")!!
        val topIndex = votes.indices.maxBy { votes[it] }

        findViewById<TextView>(R.id.tvTop).text = " 1등: ${names[topIndex]}  (${votes[topIndex]}표)"

        val imgs = arrayOf(R.drawable.pic1,R.drawable.pic2,R.drawable.pic3,R.drawable.pic4,R.drawable.pic5,R.drawable.pic6,R.drawable.pic7,R.drawable.pic8,R.drawable.pic9)
        findViewById<ImageView>(R.id.imgTop).setImageResource(imgs[topIndex])

        val bars = arrayOf(
            findViewById<RatingBar>(R.id.rbar1),findViewById(R.id.rbar2),findViewById(R.id.rbar3),
            findViewById(R.id.rbar4),findViewById(R.id.rba5),findViewById(R.id.rbar6),
            findViewById(R.id.rbar7),findViewById(R.id.rbar8),findViewById(R.id.rbar9)
        )

        for(i in votes.indices) bars[i].rating = votes[i].toFloat()
    }
}

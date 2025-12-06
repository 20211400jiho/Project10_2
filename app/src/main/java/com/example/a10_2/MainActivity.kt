package com.example.a10_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var voteCount = IntArray(9) { 0 }
    private val imgNames = arrayOf("독서하는 소녀","꽃장식 모자 소녀","부채를 든 소녀",
        "이레느깡 단 베르양","잠자는 소녀","테라스의 두 자매",
        "피아노 레슨","피아노 앞의 소녀들","해변에서")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val images = arrayOf(
            findViewById<ImageView>(R.id.imageView), findViewById(R.id.imageView2),
            findViewById(R.id.imageView3), findViewById(R.id.imageView4),
            findViewById(R.id.imageView5), findViewById(R.id.imageView6),
            findViewById(R.id.imageView8), findViewById(R.id.imageView9),
            findViewById(R.id.imageView10)
        )

        for(i in images.indices){
            images[i].setOnClickListener{
                voteCount[i]++
                Toast.makeText(this, "${imgNames[i]} +1표", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnResult).setOnClickListener{
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("voteCount", voteCount)
            intent.putExtra("imgNames", imgNames)
            startActivity(intent)
        }
    }
}

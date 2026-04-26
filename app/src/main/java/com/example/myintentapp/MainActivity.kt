package com.example.myintentapp
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var tvResult: TextView
    private lateinit var imgResult: ImageView
    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == MoveForResultActivity.RESULT_CODE && result.data != null) {
            val selectedValue =
                result.data?.getStringExtra(MoveForResultActivity.EXTRA_SELECTED_VALUE)
                    ?: "Pilih Tim Kesukaan"
            tvResult.text = "Tim Kesukaanmu : $selectedValue"
            imgResult.visibility = View.VISIBLE
            when (selectedValue) {
                "Barcelona" -> imgResult.setImageResource(R.drawable.rb_barcelona)
                "Arsenal" -> imgResult.setImageResource(R.drawable.rb_arsenal)
                "AC Milan" -> imgResult.setImageResource(R.drawable.rb_ac_milan)
                "Napoli" -> imgResult.setImageResource(R.drawable.rb_nopoli)
                else -> imgResult.visibility = View.GONE
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMoveActivity: Button = findViewById(R.id.btn_move_activity)
        val btnMoveForResult: Button = findViewById(R.id.btn_move_for_result)
        tvResult = findViewById(R.id.tv_result)
        imgResult = findViewById(R.id.img_result)

        btnMoveActivity.setOnClickListener(this)
        btnMoveForResult.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {

            // pindah activity biasa
            R.id.btn_move_activity -> {
                val moveIntent = Intent(this@MainActivity, MoveActivity::class.java)
                startActivity(moveIntent)
            }

            // pindah activity + hasil
            R.id.btn_move_for_result -> {
                val intent = Intent(this@MainActivity, MoveForResultActivity::class.java)
                resultLauncher.launch(intent)
            }
        }
    }
}
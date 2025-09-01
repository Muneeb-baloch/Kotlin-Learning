package com.example.aboutme

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import androidx.databinding.DataBindingUtil
import com.example.aboutme.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

   private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //  setContentView(R.layout.activity_main)

        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)


        // findViewById<Button>(R.id.done_button).setOnClickListener {
        //      addNickName(it)
        //}

        binding.doneButton.setOnClickListener {
            addNickName(it)
        }

    }

    private fun addNickName(view: View) {

        val editText = findViewById<EditText>(R.id.nick_name)
        val nickNameTextView = findViewById<TextView>(R.id.nickName_textView)


binding.apply {
        nickNameTextView.text = binding.nickNameTextView.text
invalidateAll()

      nickNameTextView.text = editText.text
//        nickNameTextView.visibility = View.VISIBLE

        //  binding.nickNameTextView.visibility = View.VISIBLE


    nickNameTextView.visibility = View.VISIBLE

}

        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)


    }


}


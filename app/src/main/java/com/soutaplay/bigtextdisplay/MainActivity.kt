package com.soutaplay.bigtextdisplay

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.soutaplay.bigtextdisplay.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val speechLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val results = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (!results.isNullOrEmpty()) {
                val text = results[0]
                showBigText(text)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // フルスクリーン設定
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        supportActionBar?.hide()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 入力確定ボタン
        binding.btnConfirm.setOnClickListener {
            val text = binding.editInput.text.toString().trim()
            if (text.isNotEmpty()) {
                showBigText(text)
            } else {
                Toast.makeText(this, "テキストを入力してください", Toast.LENGTH_SHORT).show()
            }
        }

        // 音声入力ボタン
        binding.btnVoice.setOnClickListener {
            if (SpeechRecognizer.isRecognitionAvailable(this)) {
                startVoiceInput()
            } else {
                Toast.makeText(this, "音声認識が利用できません", Toast.LENGTH_SHORT).show()
            }
        }

        // 戻るボタン（表示中のテキストをタップで入力画面に戻る）
        binding.tvBigText.setOnClickListener {
            showInputScreen()
        }

        binding.btnBack.setOnClickListener {
            showInputScreen()
        }
    }

    private fun startVoiceInput() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.JAPANESE)
            putExtra(RecognizerIntent.EXTRA_PROMPT, "話してください...")
        }
        speechLauncher.launch(intent)
    }

    private fun showBigText(text: String) {
        binding.layoutInput.visibility = View.GONE
        binding.layoutDisplay.visibility = View.VISIBLE
        binding.tvBigText.text = text
        // 文字数に応じてフォントサイズ自動調整はXMLのautoSizeTextTypeで対応
    }

    private fun showInputScreen() {
        binding.layoutDisplay.visibility = View.GONE
        binding.layoutInput.visibility = View.VISIBLE
        binding.editInput.text?.clear()
    }
}

package com.example.quizapp

import android.app.AlertDialog
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.quizapp.data.QuizData
import com.example.quizapp.data.Topic

class MainActivity : AppCompatActivity() {

    private var topic: Topic = QuizData.topics.first()
    private var index = 0
    private var correct = 0

    private val radioButtons get() = listOf(
        findViewById<RadioButton>(R.id.rb0),
        findViewById<RadioButton>(R.id.rb1),
        findViewById<RadioButton>(R.id.rb2),
        findViewById<RadioButton>(R.id.rb3)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        buildTopicList()

        findViewById<RadioGroup>(R.id.radioGroup).setOnCheckedChangeListener { _, id ->
            findViewById<Button>(R.id.btnNext).isEnabled = id != -1
        }
        findViewById<Button>(R.id.btnExit).setOnClickListener { showExitDialog() }
        findViewById<Button>(R.id.btnNext).setOnClickListener { onNext() }
        findViewById<Button>(R.id.btnRetake).setOnClickListener { startQuiz(topic) }
        findViewById<Button>(R.id.btnBackMain).setOnClickListener { showSection(R.id.section_main) }

        showSection(R.id.section_main)
    }





    private fun buildTopicList() {
        val container = findViewById<LinearLayout>(R.id.topicsContainer)

        QuizData.topics.forEach { t ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(0, 0, 0, dp(18))
            }
            row.addView(TextView(this).apply {
                text = t.title
                textSize = 18f
                setTypeface(null, Typeface.BOLD)
            })
            row.addView(TextView(this).apply {
                text = t.description
                textSize = 13f
                setTextColor(0xFF555555.toInt())
                setPadding(0, dp(4), 0, dp(8))
            })
            row.addView(Button(this).apply {
                text = getString(R.string.btn_start) + " · " + getString(R.string.questions_count, t.questions.size)
                setOnClickListener { startQuiz(t) }
            })
            container.addView(row)
        }
    }


    private fun startQuiz(t: Topic) {
        topic = t
        index = 0
        correct = 0
        showSection(R.id.section_quiz)
        showQuestion()
    }

    private fun showQuestion() {
        val q = topic.questions[index]
        findViewById<TextView>(R.id.tvTopicLabel).text = topic.title
        findViewById<TextView>(R.id.tvQuestionCounter).text =
            getString(R.string.question_counter, index + 1, topic.questions.size)
        findViewById<TextView>(R.id.tvCorrectCount).text = getString(R.string.correct_counter, correct)
        findViewById<TextView>(R.id.tvQuestionText).text = q.text
        radioButtons.forEachIndexed { i, rb -> rb.text = q.options[i] }
        findViewById<RadioGroup>(R.id.radioGroup).clearCheck()

        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.isEnabled = false
        btnNext.text = if (index == topic.questions.size - 1) getString(R.string.btn_finish) else getString(R.string.btn_next)
    }

    private fun onNext() {
        val selectedId = findViewById<RadioGroup>(R.id.radioGroup).checkedRadioButtonId
        if (selectedId == -1) return

        val i = radioButtons.indexOfFirst { it.id == selectedId }
        if (i == topic.questions[index].correctIndex) correct++
        findViewById<TextView>(R.id.tvCorrectCount).text = getString(R.string.correct_counter, correct)

        if (index == topic.questions.size - 1) showResult()
        else {
            index++
            showQuestion()
        }
    }

    private fun showExitDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.exit_title)
            .setMessage(R.string.exit_message)
            .setPositiveButton(R.string.btn_exit_confirm) { _, _ -> showSection(R.id.section_main) }
            .setNegativeButton(R.string.btn_exit_cancel, null)
            .show()
    }

    // ---------- результаты ----------
    private fun showResult() {
        val total = topic.questions.size
        val percent = correct * 100 / total
        findViewById<TextView>(R.id.tvTopicName).text = topic.title
        findViewById<TextView>(R.id.tvPercent).text = "$percent%"
        findViewById<TextView>(R.id.tvCorrectResult).text = getString(R.string.result_correct_count, correct)
        findViewById<TextView>(R.id.tvWrongResult).text = getString(R.string.result_wrong_count, total - correct)
        findViewById<TextView>(R.id.tvGradeResult).text = getString(R.string.result_grade_line, gradeFor(percent))
        showSection(R.id.section_result)
    }

    private fun gradeFor(percent: Int): String = when {
        percent >= 85 -> getString(R.string.grade_excellent)
        percent >= 65 -> getString(R.string.grade_good)
        percent >= 45 -> getString(R.string.grade_average)
        else -> getString(R.string.grade_poor)
    }

    // ---------- утилиты ----------
    private fun showSection(which: Int) {
        listOf(R.id.section_main, R.id.section_quiz, R.id.section_result).forEach { id ->
            findViewById<View>(id).visibility = if (id == which) View.VISIBLE else View.GONE
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}

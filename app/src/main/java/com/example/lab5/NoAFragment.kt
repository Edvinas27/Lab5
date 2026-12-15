package com.example.lab5

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class NoAFragment : Fragment(R.layout.fragment_no_a) {

    companion object {
        private const val ARG_TEXT = "arg_text"
        private const val VOWELS = "eęėiįyouųūEĘĖIĮYOUŲŪ"

        fun newInstance(text: String): NoAFragment {
            return NoAFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TEXT, text)
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val selectedText = arguments?.getString(ARG_TEXT).orEmpty()
        displayStats(view, selectedText)
    }

    private fun countVowels(text: String): Int {
        return text.count { it in VOWELS }
    }

    private fun countUpperCase(text: String): Int {
        return text.count { it.isUpperCase() }
    }

    private fun countLowerCase(text: String): Int {
        return text.count { it.isLowerCase() }
    }

    private fun formatStats(text: String): String {
        return """
            Teksto ilgis: ${text.length}
            Balsių skaičius: ${countVowels(text)}
            Didžiųjų raidžių: ${countUpperCase(text)}
            Mažųjų raidžių: ${countLowerCase(text)}
        """.trimIndent()
    }

    private fun displayStats(view: View, text: String) {
        val tvSelectedTextNoA = view.findViewById<TextView>(R.id.tvSelectedTextNoA)
        val tvStats = view.findViewById<TextView>(R.id.tvStats)

        tvSelectedTextNoA.text = "Pasirinktas tekstas: $text"
        tvStats.text = formatStats(text)
    }
}
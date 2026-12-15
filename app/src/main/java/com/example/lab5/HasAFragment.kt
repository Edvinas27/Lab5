package com.example.lab5

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class HasAFragment : Fragment(R.layout.fragment_has_a) {

    companion object {
        private const val ARG_TEXT = "arg_text"

        fun newInstance(text: String): HasAFragment {
            return HasAFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TEXT, text)
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val selectedText = arguments?.getString(ARG_TEXT).orEmpty()
        val countA = selectedText.count { it.equals('a', ignoreCase = true) }
        displayResult(view, selectedText, countA)
    }

    private fun displayResult(view: View, text: String, countA: Int) {
        val tvSelectedText = view.findViewById<TextView>(R.id.tvSelectedText)
        val tvACount = view.findViewById<TextView>(R.id.tvACount)

        tvSelectedText.text = "Pasirinktas tekstas: $text"
        tvACount.text = "Raidžių 'A' (arba 'a') kiekis: $countA"
    }
}
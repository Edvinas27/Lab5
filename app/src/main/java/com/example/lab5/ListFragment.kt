package com.example.lab5

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

class ListFragment : Fragment(R.layout.fragment_list) {

    interface OnItemSelectedListener {
        fun onItemSelected(selectedText: String)
    }

    private var listener: OnItemSelectedListener? = null

    private val items = arrayOf(
        "Programavimas",
        "Vilnius",
        "Kaunas",
        "Telefonas",
        "Kompiuteris",
        "Lietuva",
        "Studentas",
        "Knyga"
    )

    override fun onAttach(context: Context) {
        super.onAttach(context)
        listener = context as? OnItemSelectedListener
            ?: throw RuntimeException("$context must implement OnItemSelectedListener")
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listView = view.findViewById<ListView>(R.id.listView)
        setupListView(listView)
        setupClickListener(listView)
    }

    private fun setupListView(listView: ListView) {
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, items)
        listView.adapter = adapter
    }

    private fun setupClickListener(listView: ListView) {
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedWord = items[position]
            listener?.onItemSelected(selectedWord)
        }
    }
}
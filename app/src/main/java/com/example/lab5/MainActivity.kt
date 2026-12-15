package com.example.lab5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity(), ListFragment.OnItemSelectedListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            showInitialListFragment()
        }
    }

    override fun onItemSelected(selectedText: String) {
        val targetFragment = createFragmentForText(selectedText)
        navigateToFragment(targetFragment)
    }

    private fun showInitialListFragment() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ListFragment())
            .commit()
    }

    private fun createFragmentForText(text: String): Fragment {
        return if (text.contains('a', ignoreCase = true)) {
            HasAFragment.newInstance(text)
        } else {
            NoAFragment.newInstance(text)
        }
    }

    private fun navigateToFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
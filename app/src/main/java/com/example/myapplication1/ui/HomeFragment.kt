package com.example.myapplication1.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication1.R
import com.example.myapplication1.viewmodel.GroceryViewModel

/**
 * The landing screen of the app.
 * Displays the total count of items and provides main navigation paths.
 */
class HomeFragment : Fragment() {
    
    // Shared ViewModel scoped to the Activity to share data across fragments
    private val viewModel: GroceryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // UI references
        val totalCountText: TextView = view.findViewById(R.id.totalItemCount)
        val btnAdd: Button = view.findViewById(R.id.btnAddItem)
        val btnView: Button = view.findViewById(R.id.btnViewItems)

        // Observe the total count (calculated via loop in ViewModel)
        viewModel.totalCount.observe(viewLifecycleOwner) { count ->
            totalCountText.text = count.toString()
        }

        // Navigation to Add Item screen
        btnAdd.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addItemFragment)
        }

        // Navigation to Item List screen
        btnView.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_itemListFragment)
        }
    }
}

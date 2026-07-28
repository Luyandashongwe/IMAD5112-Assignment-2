package com.example.myapplication1.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication1.R
import com.example.myapplication1.adapter.GroceryAdapter
import com.example.myapplication1.viewmodel.GroceryViewModel

class ItemListFragment : Fragment() {
    private val viewModel: GroceryViewModel by activityViewModels()
    private lateinit var adapter: GroceryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_item_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        val btnHome: Button = view.findViewById(R.id.btnBackHome)
        
        adapter = GroceryAdapter(emptyList()) { item ->
            val bundle = Bundle().apply {
                putInt("itemId", item.id)
            }
            findNavController().navigate(R.id.action_itemListFragment_to_itemDetailFragment, bundle)
        }
        recyclerView.adapter = adapter

        viewModel.items.observe(viewLifecycleOwner) { items ->
            adapter.updateItems(items)
        }

        btnHome.setOnClickListener {
            findNavController().popBackStack(R.id.homeFragment, false)
        }
    }
}

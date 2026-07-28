package com.example.myapplication1.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication1.R
import com.example.myapplication1.viewmodel.GroceryViewModel

class ItemDetailFragment : Fragment() {
    private val viewModel: GroceryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_item_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val detailName: TextView = view.findViewById(R.id.detailName)
        val detailQuantity: TextView = view.findViewById(R.id.detailQuantity)
        val detailCategory: TextView = view.findViewById(R.id.detailCategory)
        val detailComments: TextView = view.findViewById(R.id.detailComments)
        val btnBack: Button = view.findViewById(R.id.btnBackToList)

        val itemId = arguments?.getInt("itemId") ?: -1
        val item = viewModel.getItemById(itemId)

        if (item != null) {
            detailName.text = item.name
            detailQuantity.text = getString(R.string.qty_label, item.quantity)
            detailCategory.text = item.category
            detailComments.text = if (item.comments.isEmpty()) {
                getString(R.string.no_tips_message)
            } else {
                item.comments
            }
        } else {
            Toast.makeText(requireContext(), getString(R.string.item_not_found_error), Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }

        btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}

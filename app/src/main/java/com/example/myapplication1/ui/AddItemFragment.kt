package com.example.myapplication1.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication1.R
import com.example.myapplication1.viewmodel.GroceryViewModel
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class AddItemFragment : Fragment() {
    private val viewModel: GroceryViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_item, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nameLayout: TextInputLayout = view.findViewById(R.id.nameInputLayout)
        val quantityLayout: TextInputLayout = view.findViewById(R.id.quantityInputLayout)
        
        val etName: TextInputEditText = view.findViewById(R.id.intItemName)
        val etQuantity: TextInputEditText = view.findViewById(R.id.etQuantity)
        val etCategory: TextInputEditText = view.findViewById(R.id.etCategory)
        val etComments: TextInputEditText = view.findViewById(R.id.etComments)
        val btnSave: Button = view.findViewById(R.id.btnSave)

        // Clear errors when typing
        val clearErrorWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                nameLayout.error = null
                quantityLayout.error = null
            }
            override fun afterTextChanged(s: Editable?) {}
        }
        etName.addTextChangedListener(clearErrorWatcher)
        etQuantity.addTextChangedListener(clearErrorWatcher)

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val quantity = etQuantity.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val comments = etComments.text.toString().trim()

            var isValid = true

            if (name.isEmpty()) {
                nameLayout.error = getString(R.string.error_name_required)
                isValid = false
            }

            if (quantity.isEmpty()) {
                quantityLayout.error = getString(R.string.error_quantity_required)
                isValid = false
            }

            if (isValid) {
                viewModel.addItem(name, quantity, category, comments)
                Toast.makeText(requireContext(), getString(R.string.item_added_success), Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            } else {
                Toast.makeText(requireContext(), getString(R.string.fix_errors_message), Toast.LENGTH_SHORT).show()
            }
        }
    }
}

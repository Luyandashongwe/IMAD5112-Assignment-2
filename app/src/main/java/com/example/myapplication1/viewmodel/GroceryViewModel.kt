package com.example.myapplication1.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication1.model.GroceryItem

/**
 * ViewModel for managing grocery data and business logic.
 * Uses LiveData to provide observable data to the UI.
 */
class GroceryViewModel : ViewModel() {
    
    // Internal mutable list of grocery items
    private val _items = MutableLiveData<MutableList<GroceryItem>>(mutableListOf())
    // Exposed read-only LiveData for the UI to observe
    val items: LiveData<MutableList<GroceryItem>> = _items

    // LiveData for the total count of items, updated via a loop
    private val _totalCount = MutableLiveData<Int>(0)
    val totalCount: LiveData<Int> = _totalCount

    init {
        // Pre-populating with festive default items for a "finished" feel
        addItem("Pink Balloons", "20", "Decoration", "Get the heart-shaped ones for the party.")
        addItem("White Roses", "12", "Flowers", "Check for freshness, avoid bruised petals.")
        addItem("Strawberry Cake", "1", "Bakery", "Pre-order with 'Happy Celebration' writing.")
        addItem("Sparkling Juice", "3", "Beverages", "Looking for the pink grape flavor.")
        addItem("Pink Napkins", "2 packs", "Party Supplies", "Match the pink primary color of the theme.")
    }

    /**
     * Adds a new item to the list and triggers a recalculation of the total.
     */
    fun addItem(name: String, quantity: String, category: String, comments: String) {
        val currentList = _items.value ?: mutableListOf()
        val newItem = GroceryItem(
            id = currentList.size,
            name = name,
            quantity = quantity,
            category = category,
            comments = comments
        )
        currentList.add(newItem)
        _items.value = currentList
        calculateTotal()
    }

    /**
     * Requirement: Use a loop to calculate the total number of items.
     * Iterates through the collection to determine the count.
     */
    private fun calculateTotal() {
        val list = _items.value ?: return
        var count = 0
        // Explicitly using a for-loop for the count calculation
        for (item in list) {
            count++
        }
        _totalCount.value = count
    }

    /**
     * Retrieves a specific item by its ID for the Detail view.
     */
    fun getItemById(id: Int): GroceryItem? {
        return _items.value?.find { it.id == id }
    }
}

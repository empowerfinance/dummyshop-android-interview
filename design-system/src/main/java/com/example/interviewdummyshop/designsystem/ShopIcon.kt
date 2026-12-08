package com.example.interviewdummyshop.designsystem

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

/** The icons available to screens. Add an entry here rather than importing Material icons in a feature. */
enum class ShopIcon(internal val imageVector: ImageVector) {
    Back(Icons.AutoMirrored.Filled.ArrowBack),
    Refresh(Icons.Filled.Refresh),
    Cart(Icons.Filled.ShoppingCart),
    Add(Icons.Filled.Add),
    Delete(Icons.Filled.Delete),
}

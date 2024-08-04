package com.example.pos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pos.Casher.Beans.Db_productinfo

class ProductAdapter(private val productList: List<Db_productinfo>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productCodeTextView: TextView = itemView.findViewById(R.id.productCodeTextView)
        val productNameTextView: TextView = itemView.findViewById(R.id.productNameTextView)
        val productPriceTextView: TextView = itemView.findViewById(R.id.productPriceTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item, parent, false)
        return ProductViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val currentItem = productList[position]
        holder.productCodeTextView.text = currentItem.Product_Code
        holder.productNameTextView.text = currentItem.Product_Name
        holder.productPriceTextView.text = currentItem.Product_NormalPrice.toString()
    }

    override fun getItemCount() = productList.size
} 
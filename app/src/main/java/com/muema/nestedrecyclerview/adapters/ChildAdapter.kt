package com.muema.nestedrecyclerview.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.muema.nestedrecyclerview.R
import com.muema.nestedrecyclerview.models.ChildDataClass

class ChildAdapter(val childList: List<ChildDataClass>) : RecyclerView.Adapter<ChildAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.child_item, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val currentItem = childList[position]

        holder.imgChild.setImageResource(currentItem.image)
    }

    override fun getItemCount(): Int {

        return childList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imgChild: ImageView = itemView.findViewById(R.id.imageViewChild)
    }
}
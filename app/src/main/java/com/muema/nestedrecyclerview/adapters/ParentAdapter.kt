package com.muema.nestedrecyclerview.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.muema.nestedrecyclerview.R
import com.muema.nestedrecyclerview.models.ParentDataClass

class ParentAdapter(var parentList: List<ParentDataClass>) : RecyclerView.Adapter<ParentAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.parent_item, parent, false)
        return ParentAdapter.ViewHolder(itemView)
    }

// SearchView function used in MainActivity
    fun onApplySearch(parentList: List<ParentDataClass>){

        this.parentList = parentList
        notifyDataSetChanged()
    }


    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val currentItem = parentList[position]

        holder.txtTitle.text = currentItem.title

        holder.rvChild.setHasFixedSize(true)
        holder.rvChild.layoutManager = GridLayoutManager(holder.itemView.context, 1, RecyclerView.HORIZONTAL, false)

        val adapter = ChildAdapter(currentItem.childList)

        holder.rvChild.adapter = adapter
    }

    override fun getItemCount(): Int {

        return parentList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtTitle: TextView = itemView.findViewById(R.id.tv_title)
        val rvChild: RecyclerView = itemView.findViewById(R.id.rvChild)
    }
}
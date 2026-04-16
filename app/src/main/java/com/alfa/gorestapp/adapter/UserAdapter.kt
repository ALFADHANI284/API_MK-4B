package com.alfa.gorestapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.alfa.gorestapp.R
import com.alfa.gorestapp.model.User
class UserAdapter(private val users: List<User>) :
    RecyclerView.Adapter<UserAdapter.UserViewHolder>() {
    // ViewHolder menyimpan referensi View agar tidak di-inflate berulang
    inner class UserViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    }
    // onCreateViewHolder → inflate layout item_user.xml
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }
    // onBindViewHolder → isi data ke tiap item
    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.tvName.text = user.name
        holder.tvEmail.text = user.email
// Warnai status: active = hijau, inactive = merah
        if (user.status == "active") {
            holder.tvStatus.text = "✅ ${user.status}"
            holder.tvStatus.setTextColor(0xFF2E7D32.toInt())
        } else {
            holder.tvStatus.text = "❌ ${user.status}"
            holder.tvStatus.setTextColor(0xFFC62828.toInt())
        }
    }
    override fun getItemCount(): Int = users.size
}
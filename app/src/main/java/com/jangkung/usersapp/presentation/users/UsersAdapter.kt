package com.jangkung.usersapp.presentation.users

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jangkung.usersapp.databinding.ItemUserBinding
import com.jangkung.usersapp.domain.model.User

class UsersAdapter : ListAdapter<User, UsersAdapter.UserViewHolder>(DIFF_CALLBACK) {

    companion object {
        private val DIFF_CALLBACK =
            object : DiffUtil.ItemCallback<User>() {

                override fun areItemsTheSame(
                    oldItem: User,
                    newItem: User
                ): Boolean = oldItem.id == newItem.id

                override fun areContentsTheSame(
                    oldItem: User,
                    newItem: User
                ): Boolean = oldItem == newItem
            }
    }

    inner class UserViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User) {
            binding.tvName.text = user.name
            binding.tvEmail.text = user.email
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
            : UserViewHolder {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
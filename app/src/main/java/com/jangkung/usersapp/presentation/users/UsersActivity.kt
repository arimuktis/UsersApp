package com.jangkung.usersapp.presentation.users

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.jangkung.usersapp.databinding.ActivityUsersBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class UsersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUsersBinding
    private val viewModel: UsersViewModel by viewModels()
    private val adapter by lazy {
        UsersAdapter()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUsersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            view.setPadding(
                0,
                systemBars.top,
                0,
                0
            )

            insets
        }

        setupRecycler()
        observeState()
    }

    private fun setupRecycler() = with(binding) {
        rvUsers.adapter = adapter
    }

    private fun observeState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {

                        is UsersUiState.Loading -> {
                            binding.progressBar.visibility = View.VISIBLE
                            binding.rvUsers.visibility = View.GONE
                        }

                        is UsersUiState.Success -> {
                            binding.progressBar.visibility = View.GONE
                            binding.rvUsers.visibility = View.VISIBLE
                            adapter.submitList(state.users)
                        }

                        is UsersUiState.Error -> {
                            binding.progressBar.visibility = View.GONE
                            binding.rvUsers.visibility = View.VISIBLE
                            Toast.makeText(
                                this@UsersActivity,
                                state.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }
}
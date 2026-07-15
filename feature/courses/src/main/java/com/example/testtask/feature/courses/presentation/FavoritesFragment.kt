package com.example.testtask.feature.courses.presentation

import android.annotation.SuppressLint
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.example.testtask.core.base.BaseFragment
import com.example.testtask.feature.courses.R
import com.example.testtask.feature.courses.databinding.FragmentFavoritesBinding
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesFragment : BaseFragment<FragmentFavoritesBinding>(R.layout.fragment_favorites) {

    private val viewModel: FavoritesViewModel by viewModel()

    private val adapter = ListDelegationAdapter(
        courseAdapterDelegate(
            onFavoriteClick = { 
                viewModel.toggleFavorite(it)
                val msg = if (!it.hasLike) getString(R.string.added_to_favorites) else getString(R.string.removed_from_favorites)
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            },
            onCourseClick = { Toast.makeText(context, getString(R.string.course_selected, it.title), Toast.LENGTH_SHORT).show() }
        )
    )

    override fun createBinding(view: View): FragmentFavoritesBinding {
        return FragmentFavoritesBinding.bind(view)
    }

    override fun onInitViews() {
        binding.rvFavorites.adapter = adapter
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onInitObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.favorites.collect {
                adapter.items = it
                adapter.notifyDataSetChanged()
                binding.tvEmpty.isVisible = it.isEmpty()
            }
        }
    }
}

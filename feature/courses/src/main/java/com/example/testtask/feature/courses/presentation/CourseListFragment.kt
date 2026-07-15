package com.example.testtask.feature.courses.presentation

import android.annotation.SuppressLint
import android.view.View
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.lifecycleScope
import com.example.testtask.core.base.BaseFragment
import com.example.testtask.feature.courses.R
import com.example.testtask.feature.courses.databinding.FragmentCoursesBinding
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class CourseListFragment : BaseFragment<FragmentCoursesBinding>(R.layout.fragment_courses) {

    private val viewModel: CourseListViewModel by viewModel()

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

    override fun createBinding(view: View): FragmentCoursesBinding {
        return FragmentCoursesBinding.bind(view)
    }

    override fun onInitViews() {
        binding.rvCourses.adapter = adapter
        binding.tvSort.setOnClickListener {
            viewModel.toggleSort()
        }
        binding.btnFilter.setOnClickListener {
            Toast.makeText(context, getString(R.string.filter_not_available), Toast.LENGTH_SHORT).show()
        }
        binding.etSearch.doAfterTextChanged { text ->
            viewModel.onSearchQueryChanged(text?.toString() ?: "")
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onInitObservers() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.courses.collect {
                adapter.items = it
                adapter.notifyDataSetChanged()
            }
        }
    }
}

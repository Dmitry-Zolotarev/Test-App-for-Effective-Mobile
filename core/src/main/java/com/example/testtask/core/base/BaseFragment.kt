package com.example.testtask.core.base

import android.os.Bundle
import android.view.View
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding

abstract class BaseFragment<VB : ViewBinding>(
    @LayoutRes layoutId: Int
) : Fragment(layoutId) {

    private var _binding: VB? = null
    protected val binding get() = _binding!!

    abstract fun createBinding(view: View): VB

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = createBinding(view)
        onInitViews()
        onInitObservers()
    }

    protected open fun onInitViews() {}
    protected open fun onInitObservers() {}

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

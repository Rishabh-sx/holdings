package com.example.holdings.feature.holdings.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.holdings.feature.holdings.R
import com.example.holdings.feature.holdings.databinding.FragmentHoldingsBinding
import com.example.holdings.feature.holdings.mvi.HoldingsEffect
import com.example.holdings.feature.holdings.mvi.HoldingsIntent
import com.example.holdings.feature.holdings.mvi.HoldingsState
import com.example.holdings.feature.holdings.mvi.HoldingsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HoldingsFragment : Fragment(R.layout.fragment_holdings) {

    private var _binding: FragmentHoldingsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HoldingsViewModel by viewModels()
    private val adapter by lazy { HoldingsAdapter() }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentHoldingsBinding.bind(view)
        binding.rvHoldings.adapter = adapter
        binding.rvHoldings.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHoldings.setHasFixedSize(true)

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.dispatch(HoldingsIntent.Refresh)
        }
        binding.summaryCard.setOnClickListener {
            viewModel.dispatch(HoldingsIntent.ToggleSummary)
        }
        binding.btnRetry.setOnClickListener {
            viewModel.dispatch(HoldingsIntent.Retry())
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.state.collect { render(it) } }
                launch { viewModel.effect.collect { handleEffect(it) } }
            }
        }
        viewModel.dispatch(HoldingsIntent.Load)
    }

    private fun render(state: HoldingsState) = with(binding) {
        progress.visibility = if (state.isLoading && state.portfolio == null) View.VISIBLE else View.GONE
        swipeRefresh.isRefreshing = state.isRefreshing

        errorView.visibility = if (state.error != null) View.VISIBLE else View.GONE
        tvError.text = state.error ?: ""

        val portfolio = state.portfolio
        val hasData = portfolio != null
        summaryCard.visibility = if (hasData) View.VISIBLE else View.GONE

        if (hasData) {
            tvToggle.text = if (state.isSummaryExpanded) "Hide" else "Show"
            summaryContent.visibility = if (state.isSummaryExpanded) View.VISIBLE else View.GONE

            fun setLine(idx: Int, label: String, value: Double) {
                val row = summaryContent.getChildAt(idx)
                val tvLabel = row.findViewById<TextView>(R.id.tvLabel)
                val tvValue = row.findViewById<TextView>(R.id.tvValue)
                tvLabel.text = label
                tvValue.text = "₹%,.2f".format(value)
            }
            setLine(0, "Current Value", portfolio!!.currentValue)
            setLine(1, "Total Investment", portfolio.totalInvestment)
            setLine(2, "Total P&L", portfolio.totalPnl)
            setLine(3, "Today’s P&L", portfolio.todaysPnl)
        }

        adapter.submitList(portfolio?.holdings.orEmpty())
    }

    private fun handleEffect(effect: HoldingsEffect) {
        when (effect) {
            is HoldingsEffect.Toast -> Toast.makeText(requireContext(), effect.message, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

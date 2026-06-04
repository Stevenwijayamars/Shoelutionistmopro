package com.example.shoelutionist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shoelutionist.databinding.FragmentTrackingBinding

class TrackingFragment : Fragment() {

    private var _binding: FragmentTrackingBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()
    private lateinit var adapter: TrackingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = TrackingAdapter(emptyList())
        binding.rvTracking.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTracking.adapter = adapter

        viewModel.orders.observe(viewLifecycleOwner) { orders ->
            val active = orders.filter { it.status != "Selesai" && it.status != "Diantar" }
            adapter.updateList(active)
        }

        viewModel.loadOrders()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.example.shoelutionist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shoelutionist.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()
    private lateinit var adapter: OrderAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupServiceClicks(view)
        observeOrders()

        viewModel.loadOrders()
    }

    private fun setupRecyclerView() {
        adapter = OrderAdapter(emptyList())
        binding.rvOrders.layoutManager = LinearLayoutManager(requireContext())
        binding.rvOrders.adapter = adapter
    }

    private fun observeOrders() {
        viewModel.orders.observe(viewLifecycleOwner) { orders ->
            adapter.updateList(orders)

            val active = orders.count { it.status != "Selesai" && it.status != "Diantar" }
            val done   = orders.count { it.status == "Selesai" || it.status == "Diantar" }
            val total  = orders.sumOf { it.price }

            // Safe: hanya update kalau ID ada di XML
            view?.findViewById<android.widget.TextView>(R.id.tvActiveCount)?.text = active.toString()
            view?.findViewById<android.widget.TextView>(R.id.tvDoneCount)?.text   = done.toString()
            view?.findViewById<android.widget.TextView>(R.id.tvTotalSpend)?.text  =
                "Rp ${"%,d".format(total).replace(",", ".")}"
        }
    }

    private fun setupServiceClicks(view: View) {
        // Map ID resource → nama layanan
        // Tambahkan ID card yang sudah ada di fragment_home.xml kamu
        val serviceMap = mapOf(
            R.id.cardDeepClean       to "Deep Clean",
            R.id.cardFastClean       to "Fast Clean",
            R.id.cardRepaint         to "Repaint",
            R.id.cardUnyellowing     to "Unyellowing",
            R.id.cardExpress         to "Express Service",
            R.id.cardPickup          to "Pickup & Delivery",
            R.id.cardWaterRepellent  to "Water Repellent",
            R.id.cardReglue          to "Reglue",
            R.id.cardLeather         to "Leather Treatment",
            R.id.cardWhitening       to "Whitening"
        )

        serviceMap.forEach { (resId, serviceName) ->
            view.findViewById<View>(resId)?.setOnClickListener {
                val bundle = bundleOf("serviceName" to serviceName)
                findNavController().navigate(R.id.action_home_to_order, bundle)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
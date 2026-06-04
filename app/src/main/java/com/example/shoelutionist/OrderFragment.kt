package com.example.shoelutionist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.shoelutionist.databinding.FragmentOrderBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OrderFragment : Fragment() {

    private var _binding: FragmentOrderBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrderViewModel by activityViewModels()

    private val priceMap = mapOf(
        "Deep Clean"        to 50000,
        "Fast Clean"        to 35000,
        "Repaint"           to 150000,
        "Unyellowing"       to 45000,
        "Express Service"   to 75000,
        "Pickup & Delivery" to 20000,
        "Water Repellent"   to 40000,
        "Reglue"            to 30000,
        "Leather Treatment" to 80000,
        "Whitening"         to 55000
    )

    private var serviceName = "Deep Clean"
    private var price = 50000

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        serviceName = arguments?.getString("serviceName") ?: "Deep Clean"
        price = priceMap[serviceName] ?: 50000

        binding.tvSelectedService.text = serviceName
        binding.tvEstPrice.text = "Rp ${"%,d".format(price).replace(",", ".")}"

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading: Boolean ->
            binding.btnSubmitOrder.isEnabled = !loading
            binding.btnSubmitOrder.text =
                if (loading) "Menyimpan..." else "Pesan Sekarang"
        }

        viewModel.errorMsg.observe(viewLifecycleOwner) { msg: String ->
            if (msg.isNotEmpty()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnSubmitOrder.setOnClickListener {
            val shoeName = binding.etShoeName.text.toString().trim()
            val notes    = binding.etNotes.text.toString().trim()

            if (shoeName.isEmpty()) {
                binding.etShoeName.error = "Nama sepatu wajib diisi"
                return@setOnClickListener
            }

            val orderId = "SH${System.currentTimeMillis().toString().takeLast(4)}"
            val date    = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

            val newOrder = Order(
                id       = orderId,
                shoeName = shoeName,
                service  = serviceName,
                status   = "Order Masuk",
                price    = price,
                date     = date,
                notes    = notes
            )

            viewModel.addOrder(newOrder)

            Toast.makeText(requireContext(), "Pesanan berhasil dibuat!", Toast.LENGTH_SHORT).show()
            findNavController().popBackStack(R.id.homeFragment, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
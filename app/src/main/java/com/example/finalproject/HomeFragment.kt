package com.example.finalproject

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.finalproject.data.AccountBook
import com.example.finalproject.data.AccountBookDatabase
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var accountBookAdapter: AccountBookAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        recyclerView = view.findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        lifecycleScope.launch {
            val accountBooks = AccountBookDatabase.getDatabase(requireContext()).itemDao().getAllSorted()
            accountBookAdapter = AccountBookAdapter(accountBooks)
            recyclerView.adapter = accountBookAdapter

            // 수입과 지출 합계
            var totalIncome = 0
            for (accountBook in accountBooks) {
                totalIncome += accountBook.amount
            }

            // 합계
            val totalAmountTextView: TextView = view.findViewById(R.id.total_amount)
            totalAmountTextView.text = "${totalIncome}원"

            // 흑자 or 적자 or 수지평형
            val totalTextView: TextView = view.findViewById(R.id.total)
            if (totalIncome > 0) {
                totalTextView.text = "흑자"
                totalTextView.setTextColor(Color.BLUE)
                totalAmountTextView.setTextColor(Color.BLUE)
            } else if (totalIncome < 0) {
                totalTextView.text = "적자"
                totalTextView.setTextColor(Color.RED)
                totalAmountTextView.setTextColor(Color.RED)
            } else {
                totalTextView.text = "수지평형"
                totalTextView.setTextColor(Color.BLACK)
                totalAmountTextView.setTextColor(Color.BLACK)
            }
        }

        // 수입 입력 창으로 이동
        val incomeButton = view.findViewById<Button>(R.id.income_button)
        incomeButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_incomeFragment)
        }

        // 지출 입력 창으로 이동
        val expenditureButton = view.findViewById<Button>(R.id.expenditure_button)
        expenditureButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_expenditureFragment)
        }

        return view
    }
}

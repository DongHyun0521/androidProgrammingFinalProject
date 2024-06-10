package com.example.finalproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.finalproject.data.AccountBook
import com.example.finalproject.data.AccountBookDatabase
import kotlinx.coroutines.launch

class ExpenditureFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_expenditure, container, false)

        val yearInput = view.findViewById<EditText>(R.id.year_input)
        val monthInput = view.findViewById<EditText>(R.id.month_input)
        val dayInput = view.findViewById<EditText>(R.id.date_input)
        val hourInput = view.findViewById<EditText>(R.id.hour_input)
        val minuteInput = view.findViewById<EditText>(R.id.minute_input)
        val amountInput = view.findViewById<EditText>(R.id.amount_input)
        val detailInput = view.findViewById<EditText>(R.id.detail_input)

        val saveButton = view.findViewById<Button>(R.id.save_button)

        saveButton.setOnClickListener { // 저장 버튼
            val year = yearInput.text.toString().toInt()
            val month = monthInput.text.toString().toInt()
            val day = dayInput.text.toString().toInt()
            val hour = hourInput.text.toString().toInt()
            val minute = minuteInput.text.toString().toInt()
            val amount = -amountInput.text.toString().toInt()
            val detail = detailInput.text.toString()

            val accountBook = AccountBook(
                year = year,
                month = month,
                day = day,
                hour = hour,
                minute = minute,
                amount = amount,
                detail = detail
            )

            lifecycleScope.launch {
                // 입력된 정보들 데이터베이스에 저장
                AccountBookDatabase.getDatabase(requireContext()).itemDao().inserting(accountBook)
                // 다시 홈으로 이동
                findNavController().navigate(R.id.action_expenditureFragment_to_homeFragment)
            }
        }

        return view
    }
}

package com.example.finalproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.finalproject.data.AccountBook
import com.example.finalproject.data.AccountBookDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ExpenditureModifyFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_expenditure_modify, container, false)

        val yearInputModify = view.findViewById<EditText>(R.id.year_input_modify)
        val monthInputModify = view.findViewById<EditText>(R.id.month_input_modify)
        val dayInputModify = view.findViewById<EditText>(R.id.date_input_modify)
        val hourInputModify = view.findViewById<EditText>(R.id.hour_input_modify)
        val minuteInputModify = view.findViewById<EditText>(R.id.minute_input_modify)
        val amountInputModify = view.findViewById<EditText>(R.id.amount_input_modify)
        val detailInputModify = view.findViewById<EditText>(R.id.detail_input_modify)

        val modifyButton = view.findViewById<Button>(R.id.expenditure_modify_button)

        modifyButton.setOnClickListener {
            val year = yearInputModify.text.toString().toInt()
            val month = monthInputModify.text.toString().toInt()
            val day = dayInputModify.text.toString().toInt()
            val hour = hourInputModify.text.toString().toInt()
            val minute = minuteInputModify.text.toString().toInt()
            val amount = -amountInputModify.text.toString().toInt()
            val detail = detailInputModify.text.toString()

            val modifiedAccountBook = AccountBook(
                year = year,
                month = month,
                day = day,
                hour = hour,
                minute = minute,
                amount = amount,
                detail = detail
            )

            lifecycleScope.launch {
                // 입력된 정보들 데이터베이스에 업데이트
                AccountBookDatabase.getDatabase(requireContext()).itemDao().updating(modifiedAccountBook)
                // 다시 홈으로 이동
                findNavController().navigate(R.id.action_expenditureModifyFragment_to_homeFragment)
            }
        }

        return view
    }
}

package com.example.finalproject

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.finalproject.data.AccountBook

class AccountBookAdapter(private val accountBooks: List<AccountBook>) :
    RecyclerView.Adapter<AccountBookAdapter.AccountBookViewHolder>() {

    class AccountBookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dateTextView: TextView = itemView.findViewById(R.id.date)
        val timeTextView: TextView = itemView.findViewById(R.id.time)
        val amountTextView: TextView = itemView.findViewById(R.id.amount)
        val detailTextView: TextView = itemView.findViewById(R.id.detail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountBookViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_account_book, parent, false)
        return AccountBookViewHolder(view)
    }

    override fun onBindViewHolder(holder: AccountBookViewHolder, position: Int) {
        // 리사이클러 뷰에 날짜, 시간, 금액, 내용 적기
        val accountBook = accountBooks[position]
        holder.dateTextView.text = "%04d-%02d-%02d".format(accountBook.year, accountBook.month, accountBook.day)
        holder.timeTextView.text = "%02d:%02d".format(accountBook.hour, accountBook.minute)
        holder.amountTextView.text = "${accountBook.amount}원"
        holder.detailTextView.text = accountBook.detail

        // '금액' 글씨 색 정하기
        if (accountBook.amount > 0) {
            holder.amountTextView.setTextColor(Color.BLUE)
        } else if (accountBook.amount < 0) {
            holder.amountTextView.setTextColor(Color.RED)
        } else {
            holder.amountTextView.setTextColor(Color.BLACK)
        }

    }

    override fun getItemCount(): Int = accountBooks.size
}

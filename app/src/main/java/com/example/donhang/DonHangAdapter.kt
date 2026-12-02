package com.example.donhang

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.donhang.databinding.ItemDonHangBinding
import java.text.NumberFormat
import java.util.Locale

class DonHangAdapter(
    private val danhSach: List<DonHang>,
    private val onChon: (String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.ViewHolder>() {

    private val dinhDangTien =
        NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN"))

    class ViewHolder(val binding: ItemDonHangBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDonHangBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = danhSach.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val don = danhSach[position]
        val tien = dinhDangTien.format(don.soLuong_2346 * 10_000L)

        with(holder.binding) {
            txtThongTin.text =
                "${don.maDon_2346} - ${don.tenKhach_2346}\n" +
                        "${don.soLuong_2346} ly - ${tien}đ"

            txtPhanLoai.text =
                "${don.tenVietTat_2346} - ${don.nhomBanDau_2346}"

            root.setOnClickListener { onChon(don.maDon_2346) }
        }
    }
}
package com.example.donhang

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.donhang.databinding.ActivityMainBinding
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val danhSach_2346 = mutableListOf<DonHang>()
    private val adapter_2346 = DonHangAdapter(danhSach_2346, ::chonDon_2346)
    private var maDangChon_2346: String? = null
    private var soThuTu_2346 = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.rvDon.layoutManager = LinearLayoutManager(this)
        binding.rvDon.adapter = adapter_2346
        binding.btnThem.setOnClickListener { themDon_2346() }
    }

    fun themDon_2346() {
        val ten = binding.edtTenKhach.text.toString().chuanHoaTen_2346()
        val soLuong = binding.edtSoLuong.text.toString().trim().toIntOrNull()
        val tenHopLe = ten.length in 2..40

        binding.edtTenKhach.error =
            if (tenHopLe) null else "Tên phải dài 2–40 ký tự"
        binding.edtSoLuong.error =
            if (soLuong != null && soLuong in 1..9) null
            else "Nhập số nguyên từ 1 đến 9"

        if (!tenHopLe || soLuong == null || soLuong !in 1..9) return

        soThuTu_2346++
        val don = DonHang(
            maDon_2346 = QuyTacDon_2346.taoMaDon_2346(soThuTu_2346),
            tenKhach_2346 = ten,
            soLuong_2346 = soLuong,
            tenVietTat_2346 = ten.vietTatTen_2346(),
            nhomBanDau_2346 = QuyTacDon_2346.phanLoai_2346(soLuong)
        )

        danhSach_2346.add(don)
        adapter_2346.notifyItemInserted(danhSach_2346.lastIndex)
        binding.edtTenKhach.text.clear()
        binding.edtSoLuong.text.clear()
        binding.edtTenKhach.error = null
        binding.edtSoLuong.error = null
    }

    private fun chonDon_2346(maDon: String) {
        val don = danhSach_2346.find { it.maDon_2346 == maDon } ?: return
        maDangChon_2346 = don.maDon_2346
        binding.txtDangChon.text =
            "Đang chọn: ${don.maDon_2346} - ${don.tenKhach_2346}"

        val tien = NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN"))
            .format(don.soLuong_2346 * 10_000L)

        AlertDialog.Builder(this)
            .setTitle("Chi tiết ${don.maDon_2346}")
            .setMessage(
                "Tên khách: ${don.tenKhach_2346}\n" +
                        "Số lượng ban đầu: ${don.soLuong_2346}\n" +
                        "Tên viết tắt: ${don.tenVietTat_2346}\n" +
                        "Phân loại: ${don.nhomBanDau_2346}\n" +
                        "Tiền gốc: ${tien}đ"
            )
            .setPositiveButton("Đóng", null)
            .show()
    }
}
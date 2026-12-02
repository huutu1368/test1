package com.example.donhang

object QuyTacDon_2346{
    fun taoMaDon_2346(soThuTu: Int): String = "D$soThuTu"
    fun phanLoai_2346(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Đơn nhỏ"
        in 4..6 -> "Đơn vừa"
        in 7..9 -> "Đơn lớn"
        else -> "Không hợp lệ"
    }
}
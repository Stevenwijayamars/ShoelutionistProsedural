package com.dandi.dandicoffee

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etNamaPemesan: EditText
    private lateinit var etNoMeja: EditText
    private lateinit var spinnerKopi: Spinner
    private lateinit var cbSusu: CheckBox
    private lateinit var cbCaramel: CheckBox
    private lateinit var cbChoco: CheckBox
    private lateinit var cbWhip: CheckBox
    private lateinit var btnPesan: Button

    private lateinit var layoutHasil: android.widget.LinearLayout
    private lateinit var tvTopping: TextView
    private lateinit var tvJumlah: TextView
    private lateinit var tvHargaSatuan: TextView
    private lateinit var tvTotalHarga: TextView

    // Daftar varian kopi dan harganya
    private val namaKopi = arrayOf("Americano", "Latte", "Cappuccino", "Mocha", "Espresso")
    private val hargaKopi = intArrayOf(18000, 22000, 23000, 25000, 17000)

    private val formatRupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi semua view
        etNamaPemesan = findViewById(R.id.etNamaPemesan)
        etNoMeja = findViewById(R.id.etNoMeja)
        spinnerKopi = findViewById(R.id.spinnerKopi)
        cbSusu = findViewById(R.id.cbSusu)
        cbCaramel = findViewById(R.id.cbCaramel)
        cbChoco = findViewById(R.id.cbChoco)
        cbWhip = findViewById(R.id.cbWhip)
        btnPesan = findViewById(R.id.btnPesan)

        layoutHasil = findViewById(R.id.layoutHasil)
        tvTopping = findViewById(R.id.tvTopping)
        tvJumlah = findViewById(R.id.tvJumlah)
        tvHargaSatuan = findViewById(R.id.tvHargaSatuan)
        tvTotalHarga = findViewById(R.id.tvTotalHarga)

        // Setup Spinner Varian Kopi
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, namaKopi)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerKopi.adapter = adapter

        // Tombol Pesan Sekarang
        btnPesan.setOnClickListener {
            prosesPesanan()
        }
    }

    private fun prosesPesanan() {
        val nama = etNamaPemesan.text.toString().trim()
        val noMeja = etNoMeja.text.toString().trim()

        // Validasi input
        if (nama.isEmpty()) {
            Toast.makeText(this, "Nama pemesan wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }
        if (noMeja.isEmpty()) {
            Toast.makeText(this, "No. Meja wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        // Ambil harga kopi sesuai spinner yang dipilih
        val posisiKopi = spinnerKopi.selectedItemPosition
        val hargaSatuanKopi = hargaKopi[posisiKopi]
        val namaKopiPilihan = namaKopi[posisiKopi]

        // Cek topping yang dicentang
        val toppingTerpilih = mutableListOf<String>()
        var totalHargaTopping = 0

        if (cbSusu.isChecked) {
            toppingTerpilih.add("Susu Kental")
            totalHargaTopping += 3000
        }
        if (cbCaramel.isChecked) {
            toppingTerpilih.add("Caramel")
            totalHargaTopping += 4000
        }
        if (cbChoco.isChecked) {
            toppingTerpilih.add("Choco Chips")
            totalHargaTopping += 5000
        }
        if (cbWhip.isChecked) {
            toppingTerpilih.add("Whipped Cream")
            totalHargaTopping += 4500
        }

        val jumlahTopping = toppingTerpilih.size
        val totalHargaAkhir = hargaSatuanKopi + totalHargaTopping

        // Tampilkan teks topping (kalau kosong tulis "Tidak ada")
        val teksTopping = if (toppingTerpilih.isEmpty()) "Tidak ada" else toppingTerpilih.joinToString(", ")

        // Update UI hasil
        tvTopping.text = "Topping: $teksTopping"
        tvJumlah.text = "Jumlah Topping: $jumlahTopping"
        tvHargaSatuan.text = "Harga Satuan Kopi ($namaKopiPilihan): ${formatRupiah.format(hargaSatuanKopi)}"
        tvTotalHarga.text = "Total Harga: ${formatRupiah.format(totalHargaAkhir)}"

        layoutHasil.visibility = android.view.View.VISIBLE

        Toast.makeText(
            this,
            "Pesanan atas nama $nama (Meja $noMeja) berhasil diproses!",
            Toast.LENGTH_LONG
        ).show()
    }
}
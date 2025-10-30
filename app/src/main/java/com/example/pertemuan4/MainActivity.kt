package com.example.pertemuan4

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.pertemuan4.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding
    private val daftarWarga = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        // Isi Spinner
        val statusList = arrayOf("Belum Menikah", "Menikah", "Cerai")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)
        b.spStatus.adapter = adapter

        // Tombol Simpan
        b.btnSimpan.setOnClickListener {
            simpanData()
        }

        // Tombol Reset
        b.btnReset.setOnClickListener {
            resetData()
        }
    }

    private fun simpanData() {
        val nama = b.etNama.text.toString().trim()
        val nik = b.etNIK.text.toString().trim()
        val kab = b.etKabupaten.text.toString().trim()
        val kec = b.etKecamatan.text.toString().trim()
        val desa = b.etDesa.text.toString().trim()
        val rt = b.etRT.text.toString().trim()
        val rw = b.etRW.text.toString().trim()

        val genderId = b.rgGender.checkedRadioButtonId
        val gender = if (genderId != -1) findViewById<RadioButton>(genderId).text.toString() else ""

        val status = b.spStatus.selectedItem.toString()

        // Validasi input
        if (nama.isEmpty() || nik.isEmpty() || kab.isEmpty() || kec.isEmpty() || desa.isEmpty()
            || rt.isEmpty() || rw.isEmpty() || gender.isEmpty()
        ) {
            Snackbar.make(b.root, "Semua data harus diisi!", Snackbar.LENGTH_SHORT).show()
            return
        }

        if (nik.length != 16 || !nik.all { it.isDigit() }) {
            Snackbar.make(b.root, "NIK harus berupa 16 angka!", Snackbar.LENGTH_SHORT).show()
            return
        }

        val data =
            "${daftarWarga.size + 1}. $nama ($gender) - $status\nNIK: $nik\nAlamat: RT $rt/RW $rw, $desa, $kec, $kab"
        daftarWarga.add(data)
        updateOutput()
        Snackbar.make(b.root, "Data berhasil disimpan!", Snackbar.LENGTH_SHORT).show()
        clearForm()
    }

    private fun resetData() {
        if (daftarWarga.isEmpty()) {
            Snackbar.make(b.root, "Data tidak ada untuk dihapus!", Snackbar.LENGTH_SHORT).show()
        } else {
            daftarWarga.clear()
            updateOutput()
            Snackbar.make(b.root, "Semua data berhasil dihapus!", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun clearForm() {
        b.etNama.text.clear()
        b.etNIK.text.clear()
        b.etKabupaten.text.clear()
        b.etKecamatan.text.clear()
        b.etDesa.text.clear()
        b.etRT.text.clear()
        b.etRW.text.clear()
        b.rgGender.clearCheck()
        b.spStatus.setSelection(0)
    }

    private fun updateOutput() {
        if (daftarWarga.isEmpty()) {
            b.tvOutput.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."
        } else {
            b.tvOutput.text = "Daftar Warga Negara:\n" + daftarWarga.joinToString("\n\n")
        }
    }
}
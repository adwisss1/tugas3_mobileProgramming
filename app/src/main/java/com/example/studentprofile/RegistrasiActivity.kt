package com.example.studentprofile

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegistrasiActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var spinnerProdi: Spinner
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbOlahraga: CheckBox
    private lateinit var cbMusik: CheckBox
    private lateinit var cbMemasak: CheckBox
    private lateinit var cbGaming: CheckBox
    private lateinit var btnTampilkan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrasi)

        initViews()
        setupSpinner()
        setupButton()
    }

    private fun initViews() {
        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        spinnerProdi = findViewById(R.id.spinnerProdi)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        cbMembaca = findViewById(R.id.cbMembaca)
        cbOlahraga = findViewById(R.id.cbOlahraga)
        cbMusik = findViewById(R.id.cbMusik)
        cbMemasak = findViewById(R.id.cbMemasak)
        cbGaming = findViewById(R.id.cbGaming)
        btnTampilkan = findViewById(R.id.btnTampilkan)
    }

    private fun setupSpinner() {
        val prodiList = listOf(
            "-- Pilih Program Studi --",
            "Teknik Informatika",
            "Sistem Informasi",
            "Teknik Elektro",
            "Teknik Sipil",
            "Manajemen",
            "Akuntansi",
            "Ilmu Komunikasi",
            "Psikologi"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, prodiList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapter
    }

    private fun setupButton() {
        btnTampilkan.setOnClickListener {
            if (validasiInput()) {
                kirimData()
            }
        }
    }

    private fun validasiInput(): Boolean {
        val nama = etNama.text.toString().trim()
        val nim = etNim.text.toString().trim()

        if (nama.isEmpty()) {
            etNama.error = "Nama lengkap tidak boleh kosong!"
            etNama.requestFocus()
            return false
        }

        if (nim.isEmpty()) {
            etNim.error = "NIM tidak boleh kosong!"
            etNim.requestFocus()
            return false
        }

        if (spinnerProdi.selectedItemPosition == 0) {
            Toast.makeText(this, "Silakan pilih Program Studi!", Toast.LENGTH_SHORT).show()
            return false
        }

        if (rgJenisKelamin.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Silakan pilih Jenis Kelamin!", Toast.LENGTH_SHORT).show()
            return false
        }

        val hobiDipilih = getHobiDipilih()
        if (hobiDipilih.isEmpty()) {
            Toast.makeText(this, "Pilih minimal satu hobi!", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    private fun getHobiDipilih(): ArrayList<String> {
        val hobiList = ArrayList<String>()
        if (cbMembaca.isChecked) hobiList.add(cbMembaca.text.toString())
        if (cbOlahraga.isChecked) hobiList.add(cbOlahraga.text.toString())
        if (cbMusik.isChecked) hobiList.add(cbMusik.text.toString())
        if (cbMemasak.isChecked) hobiList.add(cbMemasak.text.toString())
        if (cbGaming.isChecked) hobiList.add(cbGaming.text.toString())
        return hobiList
    }

    private fun kirimData() {
        val namaRb = findViewById<RadioButton>(rgJenisKelamin.checkedRadioButtonId)
        val jenisKelamin = namaRb.text.toString()

        val dataMahasiswa = DataMahasiswa(
            namaLengkap = etNama.text.toString().trim(),
            nim = etNim.text.toString().trim(),
            programStudi = spinnerProdi.selectedItem.toString(),
            jenisKelamin = jenisKelamin,
            hobiList = getHobiDipilih()
        )

        val intent = Intent(this, ProfilActivity::class.java)
        intent.putExtra(ProfilActivity.EXTRA_DATA_MAHASISWA, dataMahasiswa)
        startActivity(intent)
    }
}
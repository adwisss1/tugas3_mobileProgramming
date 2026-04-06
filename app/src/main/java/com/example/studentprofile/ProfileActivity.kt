package com.example.studentprofile

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_DATA_MAHASISWA = "extra_data_mahasiswa"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val dataMahasiswa = intent.getParcelableExtra<DataMahasiswa>(EXTRA_DATA_MAHASISWA)

        dataMahasiswa?.let { data ->
            findViewById<TextView>(R.id.tvNama).text = data.namaLengkap
            findViewById<TextView>(R.id.tvNim).text = data.nim
            findViewById<TextView>(R.id.tvProdi).text = data.programStudi
            findViewById<TextView>(R.id.tvJenisKelamin).text = data.jenisKelamin
            findViewById<TextView>(R.id.tvHobi).text = data.hobiList.joinToString(", ")

            val inisial = data.namaLengkap
                .split(" ")
                .take(2)
                .joinToString("") { it.first().uppercase() }
            findViewById<TextView>(R.id.tvInisial).text = inisial
        }

        findViewById<Button>(R.id.btnKembali).setOnClickListener {
            finish()
        }
    }
}

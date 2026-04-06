package com.example.studentprofile

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DataMahasiswa(
    val namaLengkap: String,
    val nim: String,
    val programStudi: String,
    val jenisKelamin: String,
    val hobiList: ArrayList<String>
) : Parcelable
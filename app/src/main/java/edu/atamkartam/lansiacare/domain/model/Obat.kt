package edu.atamkartam.lansiacare.domain.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Obat(
    val id: String = "",
    val name: String = "",
    val dosage: String = "",
    val time: String = "",
    var enabled: Boolean = true // <-- Ubah menjadi var
)
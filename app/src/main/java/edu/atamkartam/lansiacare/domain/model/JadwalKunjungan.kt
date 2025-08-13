package edu.atamkartam.lansiacare.domain.model

data class JadwalKunjungan(
    var id: String = "",
    var idLansia: String = "",
    var idRelawan: String = "",
    var tanggal: String = "",
    var waktu: String = "",
    var agenda: String = "",
    // Properti ini tidak ada di database, akan diisi di Repository
    var lansiaName: String = "",
    var relawanName: String = ""
)
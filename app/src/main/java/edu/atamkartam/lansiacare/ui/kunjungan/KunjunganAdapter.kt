package edu.atamkartam.lansiacare.ui.kunjungan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.domain.model.JadwalKunjungan


class KunjunganAdapter(
    private val jadwalList: MutableList<JadwalKunjungan>
) : RecyclerView.Adapter<KunjunganAdapter.KunjunganViewHolder>() {

    class KunjunganViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvLansiaName: TextView = itemView.findViewById(R.id.tvLansiaName)
        val tvRelawanName: TextView = itemView.findViewById(R.id.tvRelawanName)
        val tvTanggalWaktu: TextView = itemView.findViewById(R.id.tvTanggalWaktu)
        val tvAgenda: TextView = itemView.findViewById(R.id.tvAgenda)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KunjunganViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kunjungan, parent, false)
        return KunjunganViewHolder(view)
    }

    override fun onBindViewHolder(holder: KunjunganViewHolder, position: Int) {
        val jadwal = jadwalList[position]
        holder.tvLansiaName.text = jadwal.lansiaName
        holder.tvRelawanName.text = jadwal.relawanName
        holder.tvTanggalWaktu.text = "${jadwal.tanggal}, ${jadwal.waktu}"
        holder.tvAgenda.text = jadwal.agenda
    }

    override fun getItemCount(): Int = jadwalList.size

    fun updateData(newJadwalList: List<JadwalKunjungan>) {
        jadwalList.clear()
        jadwalList.addAll(newJadwalList)
        notifyDataSetChanged()
    }
}
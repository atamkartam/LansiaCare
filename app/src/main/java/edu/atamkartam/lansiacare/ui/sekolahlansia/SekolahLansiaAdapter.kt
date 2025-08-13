package edu.atamkartam.lansiacare.ui.sekolahlansia

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.domain.model.SekolahLansia

class SekolahLansiaAdapter(
    private val sekolahList: MutableList<SekolahLansia>,
    private val onItemClick: (SekolahLansia) -> Unit
) : RecyclerView.Adapter<SekolahLansiaAdapter.SekolahLansiaViewHolder>() {

    class SekolahLansiaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudul)
        val tvTanggalPublikasi: TextView = itemView.findViewById(R.id.tvTanggalPublikasi)
        // PERBAIKAN: Mendeklarasikan TextView untuk isi artikel
        val tvIsiArtikel: TextView = itemView.findViewById(R.id.tvIsiArtikel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SekolahLansiaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sekolah_lansia, parent, false)
        return SekolahLansiaViewHolder(view)
    }

    override fun onBindViewHolder(holder: SekolahLansiaViewHolder, position: Int) {
        val sekolah = sekolahList[position]
        holder.tvJudul.text = sekolah.judul
        holder.tvTanggalPublikasi.text = sekolah.tanggalPublikasi
        // PERBAIKAN: Mengatur teks dari isiArtikel ke TextView
        holder.tvIsiArtikel.text = sekolah.isiArtikel

        holder.itemView.setOnClickListener {
            onItemClick(sekolah)
        }
    }

    override fun getItemCount(): Int = sekolahList.size

    fun updateData(newSekolahList: List<SekolahLansia>) {
        sekolahList.clear()
        sekolahList.addAll(newSekolahList)
        notifyDataSetChanged()
    }
}

package id.ac.pnm.daftarhadirtrpl3a

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MahasiswaAdapter(val data: List<Mahasiswa>): RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MahasiswaViewHolder {
        val layout: View = LayoutInflater.from((parent.context)).inflate(R.layout.item_mahasiswa, parent, false)
        return MahasiswaViewHolder(layout)
    }

    override fun onBindViewHolder(
        holder: MahasiswaViewHolder,
        position: Int
    ) {
        val mahasiswa: Mahasiswa = data[position]
        holder.textViewNIM.text = mahasiswa.nim
        holder.textViewNama.text = mahasiswa.name
        holder.textViewStatus.text = mahasiswa.status.toString()
    }

    override fun getItemCount(): Int = data.size

    class MahasiswaViewHolder(val row: View): RecyclerView.ViewHolder(row){

        val textViewNama: TextView = row.findViewById<TextView>(R.id.textViewNama)
        val textViewNIM: TextView = row.findViewById<TextView>(R.id.textViewNIM)
        val textViewStatus: TextView = row.findViewById<TextView>(R.id.textViewStatus)
    }
}
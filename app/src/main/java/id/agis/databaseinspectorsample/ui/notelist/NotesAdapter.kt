package id.agis.databaseinspectorsample.ui.notelist

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import id.agis.databaseinspectorsample.databinding.ItemNoteBinding
import id.agis.databaseinspectorsample.model.Note
import id.agis.databaseinspectorsample.ui.detailnote.DetailNoteActivity
import id.agis.databaseinspectorsample.util.formatDate

class NotesAdapter(private val noteList: List<Note>) :
    RecyclerView.Adapter<NotesAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = noteList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val note = noteList[position]
        with(holder.binding) {
            tvTitle.text = note.title
            tvNote.text = note.note
            tvDate.text = formatDate(note.date)
            root.setOnClickListener {
                val intent = Intent(it.context, DetailNoteActivity::class.java)
                intent.putExtra("noteId", note.id)
                it.context.startActivity(intent)
            }
        }
    }

    inner class ViewHolder(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root)
}

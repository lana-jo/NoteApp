package id.agis.databaseinspectorsample.ui.insertnote

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import id.agis.databaseinspectorsample.databinding.ActivityInsertNoteBinding
import id.agis.databaseinspectorsample.model.Note
import id.agis.databaseinspectorsample.util.toast
import id.agis.databaseinspectorsample.viewmodel.NotesViewModel
import java.text.SimpleDateFormat
import java.util.*

class InsertNoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInsertNoteBinding
    private val viewModel: NotesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInsertNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sdf = SimpleDateFormat("dd/M/yyyy hh:mm:ss", Locale.getDefault())
        val currentDate = sdf.format(Date())

        binding.btnInsert.setOnClickListener {
            val note = Note(null, binding.edTitle.text.toString(), binding.edNote.text.toString(), currentDate)
            viewModel.insertNote(note)
            toast("Note Berhasil Disimpan")
            finish()
        }
    }
}

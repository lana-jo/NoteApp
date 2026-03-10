package id.agis.databaseinspectorsample.ui.updatenote

import android.os.Build
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import id.agis.databaseinspectorsample.databinding.ActivityUpdateNoteBinding
import id.agis.databaseinspectorsample.model.Note
import id.agis.databaseinspectorsample.util.toast
import id.agis.databaseinspectorsample.viewmodel.NotesViewModel
import java.text.SimpleDateFormat
import java.util.*

class UpdateNoteActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUpdateNoteBinding
    private val viewModel: NotesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var note = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("note", Note::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("note")
        }
        note?.let {
            binding.edTitle.setText(it.title)
            binding.edNote.setText(it.note)
        }

        val sdf = SimpleDateFormat("dd/M/yyyy hh:mm:ss", Locale.getDefault())
        val currentDate = sdf.format(Date())

        binding.btnUpdate.setOnClickListener {
            note = Note(note?.id, binding.edTitle.text.toString(), binding.edNote.text.toString(), currentDate)
            note?.let {
                viewModel.updateNote(it)
            }
            toast("Note Berhasil Diupdate")
            finish()
        }
    }
}

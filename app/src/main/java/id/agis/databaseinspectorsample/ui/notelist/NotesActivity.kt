package id.agis.databaseinspectorsample.ui.notelist

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import id.agis.databaseinspectorsample.R
import id.agis.databaseinspectorsample.databinding.ActivityMainBinding
import id.agis.databaseinspectorsample.model.Note
import id.agis.databaseinspectorsample.ui.insertnote.InsertNoteActivity
import id.agis.databaseinspectorsample.viewmodel.NotesViewModel

class NotesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val listNote = mutableListOf<Note>()
    private val adapter = NotesAdapter(listNote)
    private val viewModel: NotesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.adapter = adapter

        viewModel.getNotes()
        viewModel.noteList.observe(this) {
            listNote.clear()
            listNote.addAll(it)
            adapter.notifyDataSetChanged()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_add) {
            val intent = Intent(this, InsertNoteActivity::class.java)
            startActivity(intent)
        }
        return true
    }
}

package com.c14240128.room

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.c14240128.room.database.Note
import com.c14240128.room.database.NoteRoomDatabase
import com.c14240128.room.databinding.ActivityTambahDataBinding
import com.c14240128.room.helper.DateHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext

class TambahData : AppCompatActivity() {

    private lateinit var binding: ActivityTambahDataBinding
    private lateinit var DB: NoteRoomDatabase
    private var tanggal: String = DateHelper.getCurrentDate()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        DB = NoteRoomDatabase.getDatabase(this)

        binding.btnTambah.setOnClickListener {
            CoroutineScope(Dispatchers.IO).async {
                DB.noteDao().insert(
                    Note(
                        id = 0,
                        judul = binding.etJudul.text.toString(),
                        deskripsi = binding.etDeskripsi.text.toString(),
                        tanggal = tanggal
                    )
                )
                withContext(Dispatchers.Main) {
                    finish()
                }
            }
        }
    }
}
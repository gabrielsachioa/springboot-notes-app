package org.myproject.notesapp.controller;

import org.myproject.notesapp.model.Note;
import org.myproject.notesapp.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController         // return value otomatis jadi JSON (ubah data/obj jd JSON itu namanya serialisasi)
@RequestMapping("/api/notes")   // memetakan permintaan HTTP
// atribut value = mendefinisikan jalur URL atau pola yang akan ditanggapi oleh metode tersebut
// atribut method = menentukan metode HTTP (defaultnya akan menggunakan smua method HTTP)
public class NoteController {

    private final NoteRepository noteRepository;

    // Constructor Injection
    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping         // Menangani request HTTP GET
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @GetMapping("/{id}")
    // anotasi @PathVariable -> mengambil nilai dari path URL dan memasukkannya ke parameter method.
    public Note getNoteById(@PathVariable int id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
    }

    @PostMapping        // Menangani request HTTP POST
    // anotasi @RequestBody -> Menandai bahwa argumen Note note akan diambil dari body permintaan HTTP, biasanya berupa JSON.
    public Note createNote(@RequestBody Note note) {
        System.out.println("Menyimpan catatan: " + note.getTitle());
        return noteRepository.save(note);
    }

    @DeleteMapping("/{id}")         // Menangani request HTTP DELETE dengan parameter path id
    public void deleteNote(@PathVariable Integer id) {
        noteRepository.deleteById(id);
    }
}

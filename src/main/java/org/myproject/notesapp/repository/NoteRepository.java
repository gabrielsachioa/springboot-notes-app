package org.myproject.notesapp.repository;

import org.myproject.notesapp.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

// Abstraksi untuk akses database
// -> Menghubungkan aplikasi dengan database
// -> Menyediakan cara standar untuk menyimpan, mengambil, dan menghapus data
public interface NoteRepository extends JpaRepository<Note, Integer> {
}

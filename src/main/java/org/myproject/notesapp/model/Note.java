package org.myproject.notesapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity         // menandai class sbg representasi dari sebuah tabel di database
// Tanpa ini, Spring Data JPA tidak akan tahu bahwa class ini harus disimpan ke dalam database
public class Note {
    @Id     // menentukan field mana yang menjadi primary key di tabel database
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // Digunakan bersama @Id untuk menunjukkan bahwa nilai ID akan dibuat otomatis oleh database saat baris baru ditambahkan
    private int id;
    private String title;
    private String content;

    public Note() {}

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

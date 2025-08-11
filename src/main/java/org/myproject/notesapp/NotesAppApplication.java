package org.myproject.notesapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Arrays;

// FITUR:
// 1. Tambah Catatan (judul & isi)
// 2. Simpan Catatan
// 3. Lihat Semua Catatan
// 4. Pencarian berdasarkan judul

// KONSEP:
// -> Relationship antar entitas (Note ↔ Tag: Many-to-Many)
// -> CRUD lengkap (Create, Read, Update, Delete)
// -> REST API dengan Query Param
// -> @PathVariable & @RequestParam
// -> Spring Data JPA
// -> Validasi input sederhana (@NotBlank)

@SpringBootApplication      // Configuration Class
public class NotesAppApplication {

    public static void main(String[] args) {
        // Ini application context -> Mendaftarkan semua bean yg dikenali, mengatur DI, konfigurasi, env, event, dll
        SpringApplication.run(NotesAppApplication.class, args);

        // cetak semua bean yg terdaftar
//        ApplicationContext context = SpringApplication.run(NotesAppApplication.class, args);
//
//        String[] beanNames = context.getBeanDefinitionNames();
//        Arrays.sort(beanNames);
//        for (String name : beanNames) {
//            System.out.println(name);
//        }


    }

}

package org.myproject.notesapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/notes/{id}")
    public String showNotePage() {
        return "note-detail.html"; // menuju file templates/note-detail.html
    }

}

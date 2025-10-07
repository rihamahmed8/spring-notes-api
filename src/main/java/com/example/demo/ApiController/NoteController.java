package com.example.demo.ApiController;

import com.example.demo.dao.NoteService;
import com.example.demo.entity.Note;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class NoteController {
    @Autowired
    private NoteService noteService;

    //  Get all notes for a user by email
    @GetMapping("/user/{email}")
    public ResponseEntity<?> getNotesByUserEmail(@PathVariable String email) {
        List<Note> notes = noteService.getNotesByUserEmail(email);
        if (notes == null || notes.isEmpty()) {
            return ResponseEntity.ok("No notes found for user: " + email);
        }
        return ResponseEntity.ok(notes);
    }

    //  Create a new note for a specific user
    @PostMapping("/{email}")
    public ResponseEntity<?> addNote(@PathVariable String email, @RequestBody Note note) {
        noteService.saveNote(email, note);
        return ResponseEntity.ok("Note added successfully for " + email);
    }

    //  Get a note by its ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getNoteById(@PathVariable Long id) {
        try {
            Note note = noteService.getNoteById(id);
            return ResponseEntity.ok(note);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
    // Update a note (title + description)
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNote(@PathVariable Long id, @RequestBody Note updatedNote) {
        try {
            Note existingNote = noteService.getNoteById(id);
            existingNote.setTitle(updatedNote.getTitle());
            existingNote.setDescription(updatedNote.getDescription());
            noteService.updateNote(existingNote);
            return ResponseEntity.ok("Note updated successfully!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // Delete a note by its ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNoteById(@PathVariable Long id) {
        noteService.deleteNoteById(id);
        return ResponseEntity.ok("Note deleted successfully");
    }
}

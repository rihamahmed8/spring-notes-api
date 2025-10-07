package com.example.demo.dao;

import com.example.demo.entity.Note;
import com.example.demo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    @Autowired
    private NoteRepository noteRepository;
    @Autowired
    private UserRepository userRepository;

    //Get notes for a user by email
    public List<Note> getNotesByUserEmail(String email) {
       User user = userRepository.findByEmail(email).orElse(null);
       return (user != null) ? noteRepository.findByUser(user) : null;
    }
    //save a note for a user
    public void saveNote(String email,Note note) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            note.setUser(user);
            note.setCreatedAt(LocalDateTime.now());
            noteRepository.save(note);
        }
    }
    //update note
    public Note getNoteById(Long id) {
        Optional<Note> note = noteRepository.findById(id);
        Note thenote = null;
        if (note.isPresent()) {
            thenote = note.get();
        }
        else
            //we didn't find the note
        {
            throw new RuntimeException("Didn't find note with id " + id);
        }
        return thenote;
    }
    public void deleteNoteById(Long id) {
        noteRepository.deleteById(id);
    }

    public void updateNote(Note existingNote) {
        noteRepository.save(existingNote);
    }
}

package com.example.demo.dao;

import com.example.demo.entity.Note;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    //find all notes that belong to a specific user
    List<Note> findByUser(User user);
}

package com.noteplan.services;

import com.noteplan.config.exceptions.domain.BusinessException;
import com.noteplan.domain.Notes;
import com.noteplan.repositories.NotesRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class NotesService {

    //TODO: NOTES É CLASSE COM MENOS REGRA DE NEGOCIO DEFINIDAS, AINDA PRECISA SER ANALISADA COERENTEMENTE E REFACTORIZADA SE NECESSÁRIO
    
    @Inject
    NotesRepository notesRepository;
    
    public Notes createNote(Notes note) {

        if (note.title() == null || note.title().trim().isEmpty()) {
            throw new BusinessException("Título da nota é obrigatório");
        }
        
        Notes noteToSave = new Notes(
            note.id() != null ? note.id() : UUID.randomUUID(),
            note.title(),
            note.text(),
            note.images(),
            note.userId()
        );
        
        return notesRepository.save(noteToSave);
    }
    
    public Notes getNoteById(UUID id) {
        Notes note = notesRepository.findById(id);
        if (note == null) {
            throw new IllegalArgumentException("Nota não encontrada com ID: " + id);
        }
        return note;
    }
    
    public List<Notes> getNotesByUserId(UUID userId) {
        return notesRepository.findByUserId(userId);
    }
    
    public List<Notes> getAllNotes() {
        return notesRepository.findAll();
    }
    
    public Notes updateNote(UUID id, Notes note) {
        Notes existingNote = getNoteById(id);
        
        Notes updatedNote = new Notes(
            id,
            note.title() != null ? note.title() : existingNote.title(),
            note.text() != null ? note.text() : existingNote.text(),
            note.images() != null ? note.images() : existingNote.images(),
            existingNote.userId() // userId não pode ser alterado
        );
        
        return notesRepository.update(updatedNote);
    }
    
    public void deleteNote(UUID id) {
        if (!notesRepository.existsById(id)) {
            throw new IllegalArgumentException("Nota não encontrada com ID: " + id);
        }
        notesRepository.deleteById(id);
    }
    
    public List<Notes> searchNotesByTitle(String title) {
        return notesRepository.findByTitleContaining(title);
    }
    
    public List<Notes> searchNotesByUserIdAndTitle(UUID userId, String title) {
        return notesRepository.findByUserIdAndTitleContaining(userId, title);
    }
}

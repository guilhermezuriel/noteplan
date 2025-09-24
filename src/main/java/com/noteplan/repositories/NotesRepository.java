package com.noteplan.repositories;

import com.noteplan.domain.Notes;
import java.util.List;
import java.util.UUID;

public interface NotesRepository {
    
    Notes save(Notes note);
    
    Notes findById(UUID id);
    
    List<Notes> findByUserId(UUID userId);
    
    List<Notes> findAll();
    
    Notes update(Notes note);
    
    void deleteById(UUID id);
    
    boolean existsById(UUID id);
    
    List<Notes> findByTitleContaining(String title);
    
    List<Notes> findByUserIdAndTitleContaining(UUID userId, String title);
}

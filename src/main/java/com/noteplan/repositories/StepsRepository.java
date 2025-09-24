package com.noteplan.repositories;

import com.noteplan.domain.Steps;
import java.util.List;
import java.util.UUID;

public interface StepsRepository {
    
    Steps save(Steps step);
    
    Steps findById(UUID id);
    
    List<Steps> findByActionsId(UUID actionsId);
    
    List<Steps> findAll();
    
    Steps update(Steps step);
    
    void deleteById(UUID id);
    
    boolean existsById(UUID id);
    
    List<Steps> findByCompleted(boolean completed);
    
    List<Steps> findByActionsIdAndCompleted(UUID actionsId, boolean completed);
}

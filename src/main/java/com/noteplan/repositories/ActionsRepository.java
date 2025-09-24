package com.noteplan.repositories;

import com.noteplan.domain.Actions;
import java.util.List;
import java.util.UUID;

public interface ActionsRepository {
    
    Actions save(Actions action);
    
    Actions findById(UUID id);
    
    List<Actions> findByAchievementId(UUID achievementId);
    
    List<Actions> findAll();
    
    Actions update(Actions action);
    
    void deleteById(UUID id);
    
    boolean existsById(UUID id);
    
    List<Actions> findByCompleted(boolean completed);
    
    List<Actions> findByAchievementIdAndCompleted(UUID achievementId, boolean completed);
}
